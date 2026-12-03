package Koneksi;

import sinarmart.Shift;
import sinarmart.Transaksi;
import sinarmart.DetailTransaksi;
import sinarmart.Barang;
import java.sql.*;
import java.time.*;
import java.util.*;
import sinarmart.DemoStore;

public final class SqlBackend {
    private SqlBackend() {}
    
    public static final class BusinessFailure extends RuntimeException {
        public BusinessFailure(String message){super(message);}
    }
    public record Snapshot(List<Barang> barang,List<Transaksi> transaksi,
         List<DemoStore.Penerimaan> penerimaan,List<DemoStore.Retur> retur,
         List<DemoStore.Pesanan> pesanan,Shift shift,int counter) {}
    private static long rupiah(ResultSet r,String col) throws SQLException{return r.getBigDecimal(col).longValueExact();}
    private static java.time.LocalDateTime time(Timestamp stamp){return stamp==null?null:stamp.toLocalDateTime();}
    private static String status(String status){return switch(status){case "menunggu"->"MENUNGGU PERSETUJUAN";case "disetujui"->"DISETUJUI";case "ditolak"->"DITOLAK";default->status;};}
    private static void setLong(PreparedStatement p,int i,long n)throws SQLException{p.setBigDecimal(i,java.math.BigDecimal.valueOf(n));}
    private static void update(Connection c,String sql,Object... vals)throws SQLException{
        try(PreparedStatement p=c.prepareStatement(sql)){for(int i=0;i<vals.length;i++)p.setObject(i+1,vals[i]);p.executeUpdate();}
    }
    private static int insertId(Connection c,String sql,Object... vals)throws SQLException {
        try(PreparedStatement p=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            for(int i=0;i<vals.length;i++)p.setObject(i+1,vals[i]);p.executeUpdate();
            try(ResultSet r=p.getGeneratedKeys()){if(r.next())return r.getInt(1);}
            throw new SQLException("Tidak menerima ID insert");
        }
    }
    private static void audit(Connection c,int user,String table,String action,String before,String after,String reason)throws SQLException{
        update(c,"INSERT INTO jejak_perubahan (pengguna_id,tabel,aksi,nilai_lama,nilai_baru,alasan) VALUES (?,?,?,?,?,?)",user,table,action,before,after,reason);
    }
    public static Snapshot load(int userId, boolean owner) {
        try(Connection c=Koneksi.connect()) {
            List<Barang> barang=new ArrayList<>();List<Transaksi> transaksi=new ArrayList<>();
            List<DemoStore.Penerimaan> penerimaan=new ArrayList<>();List<DemoStore.Retur> retur=new ArrayList<>();
            List<DemoStore.Pesanan> pesanan=new ArrayList<>();
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM barang ORDER BY kode")){
                while(r.next()) {
                    Barang b=new Barang(r.getString("kode"),r.getString("nama"),r.getString("kategori"),r.getString("satuan"),
                            rupiah(r,"harga_beli"),rupiah(r,"harga_jual"),r.getInt("stok"),r.getInt("stok_minimum"));
                    b.setAktif(r.getBoolean("aktif"));barang.add(b);
                }
            }
            Map<Integer,List<DetailTransaksi>> items=new HashMap<>();
            String details="SELECT d.transaksi_id,d.kode_barang,d.jumlah,d.harga_satuan,d.harga_beli,b.nama FROM detail_transaksi d JOIN barang b ON b.kode=d.kode_barang ORDER BY d.id";
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery(details)) {
                while(r.next())items.computeIfAbsent(r.getInt("transaksi_id"),id->new ArrayList<>()).add(
                    new DetailTransaksi(r.getString("kode_barang"),r.getString("nama"),rupiah(r,"harga_satuan"),rupiah(r,"harga_beli"),r.getInt("jumlah")));
            }
            String q="SELECT t.*,u.nama AS kasir FROM transaksi t JOIN shift sh ON sh.id=t.shift_id JOIN pengguna u ON u.id=sh.kasir_id ORDER BY t.waktu DESC,t.id DESC";
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery(q)){
                while(r.next()){
                    String uuid=r.getString("kunci_idempoten");
                    Transaksi t=Transaksi.pulihkan(r.getString("no_transaksi"),uuid==null?"":uuid,r.getString("kasir"),time(r.getTimestamp("waktu")),
                         items.getOrDefault(r.getInt("id"),new ArrayList<>()),rupiah(r,"subtotal"),rupiah(r,"diskon"),rupiah(r,"total"),
                         switch(r.getString("metode_bayar")){case "tunai"->"Tunai";case "qris"->"QRIS";default->"Transfer";},
                         rupiah(r,"nominal_bayar"),rupiah(r,"kembalian"),"TERKIRIM",r.getInt("shift_id"));
                    transaksi.add(t);
                }
            }
            String psql="SELECT p.id,p.no_faktur,p.status_verifikasi,d.kode_barang,d.jumlah_faktur,d.jumlah_baik,d.jumlah_rusak,b.nama,pm.nama AS pemasok "+
                    "FROM penerimaan p JOIN detail_penerimaan d ON d.penerimaan_id=p.id JOIN barang b ON b.kode=d.kode_barang JOIN pemasok pm ON pm.id=p.pemasok_id ORDER BY p.id DESC";
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery(psql)){
                while(r.next())penerimaan.add(new DemoStore.Penerimaan(String.valueOf(r.getInt("id")),r.getString("kode_barang"),
                    r.getString("nama"),r.getString("pemasok"),r.getInt("jumlah_faktur"),r.getInt("jumlah_baik"),r.getInt("jumlah_rusak"),status(r.getString("status_verifikasi"))));
            }
            String ret="SELECT ret.*,b.nama,t.no_transaksi,t.waktu,d.harga_satuan FROM retur ret JOIN barang b ON b.kode=ret.kode_barang " +
                 "JOIN transaksi t ON t.id=ret.transaksi_id JOIN detail_transaksi d ON d.transaksi_id=t.id AND d.kode_barang=ret.kode_barang ORDER BY ret.id DESC";
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery(ret)){
                while(r.next())retur.add(new DemoStore.Retur(String.valueOf(r.getInt("id")),r.getString("no_transaksi"),r.getString("nama"),
                    r.getInt("jumlah"),rupiah(r,"harga_satuan")*r.getInt("jumlah"),r.getString("alasan"),r.getBoolean("layak_jual"),
                    time(r.getTimestamp("waktu")),status(r.getString("status"))));
            }
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT ps.id,pm.nama AS pemasok,b.nama AS nama_barang,ps.jumlah,ps.status FROM pesanan_pemasok ps JOIN pemasok pm ON pm.id=ps.pemasok_id JOIN barang b ON b.kode=ps.kode_barang ORDER BY ps.id DESC")){
                while(r.next())pesanan.add(new DemoStore.Pesanan(String.valueOf(r.getInt("id")),r.getString("pemasok"),r.getString("nama_barang"),r.getInt("jumlah"),r.getString("status").toUpperCase(Locale.ROOT)));
            }catch(SQLException missing){if(!"42S02".equals(missing.getSQLState()))throw missing; /* migrasi opsional belum dijalankan */ }
            Shift shift=null;
            String shiftSql="SELECT sh.*,u.nama AS kasir,(SELECT COALESCE(SUM(t.total),0) FROM transaksi t WHERE t.shift_id=sh.id AND t.metode_bayar='tunai' AND t.status='lunas') AS tunai FROM shift sh JOIN pengguna u ON u.id=sh.kasir_id WHERE (?=1 OR sh.kasir_id=?) ORDER BY sh.id DESC LIMIT 1";
            try(PreparedStatement p=c.prepareStatement(shiftSql)){
                p.setInt(1,owner?1:0);p.setInt(2,userId);try(ResultSet r=p.executeQuery()){
                    if(r.next())shift=Shift.pulihkan(r.getInt("id"),r.getString("kasir"),rupiah(r,"modal_awal"),time(r.getTimestamp("waktu_buka")),
                            time(r.getTimestamp("waktu_tutup")),rupiah(r,"tunai"),r.getBigDecimal("uang_fisik")==null?0:rupiah(r,"uang_fisik"),
                            r.getBigDecimal("selisih")==null?0:rupiah(r,"selisih"));
                }
            }
            int counter=0;String today=java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
            try(PreparedStatement p=c.prepareStatement("SELECT COALESCE(MAX(CAST(SUBSTRING_INDEX(no_transaksi,'-',-1) AS UNSIGNED)),0) FROM transaksi WHERE no_transaksi LIKE ?")){
                p.setString(1,"TRX-"+today+"-%");try(ResultSet r=p.executeQuery()){if(r.next())counter=r.getInt(1);}
            }
            return new Snapshot(barang,transaksi,penerimaan,retur,pesanan,shift,counter);
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    
   
    public static void addBarang(int user, String kode, String nama,
            String cat, String satuan, long beli, int stok) {
        if (kode == null || kode.isBlank() || nama == null || nama.isBlank()
                || cat == null || cat.isBlank() || satuan == null || satuan.isBlank()) {
            throw new IllegalArgumentException("Lengkapi kode, nama, kategori, dan satuan barang.");
        }
        if (beli <= 0 || stok < 0) {
            throw new IllegalArgumentException(
                    "Harga beli harus lebih dari 0 dan stok tidak boleh negatif.");
        }

        try (Connection c = Koneksi.connect()) {
            c.setAutoCommit(false);
            try {
                update(c,
                    "INSERT INTO barang " +
                    "(kode,nama,kategori,satuan,harga_beli,harga_jual,stok,stok_minimum,aktif) " +
                    "VALUES (?,?,?,?,?,?,?,0,0)",
                    kode.trim(), nama.trim(), cat.trim(), satuan.trim(),
                    beli, beli, stok);

                audit(c, user, "barang", "TAMBAH", null, kode.trim(),
                    "Barang baru nonaktif; menunggu harga jual dari Pemilik");
                c.commit();
            } catch (SQLException | RuntimeException ex) {
                c.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw Koneksi.problem(ex);
        }
    }

    
    public static void price(int user, String kode, long price, int minimum) {
        if (kode == null || kode.isBlank()) {
            throw new IllegalArgumentException("Kode barang wajib diisi.");
        }
        if (price <= 0 || minimum < 0) {
            throw new IllegalArgumentException(
                    "Harga jual harus lebih dari 0 dan stok minimum tidak boleh negatif.");
        }

        try (Connection c = Koneksi.connect()) {
            c.setAutoCommit(false);
            try {
                long hargaBeli;
                try (PreparedStatement p = c.prepareStatement(
                        "SELECT harga_beli FROM barang WHERE kode=? FOR UPDATE")) {
                    p.setString(1, kode.trim());
                    try (ResultSet r = p.executeQuery()) {
                        if (!r.next()) {
                            throw new IllegalArgumentException("Kode barang tidak ditemukan.");
                        }
                        hargaBeli = r.getBigDecimal("harga_beli").longValueExact();
                    }
                }
                if (price < hargaBeli) {
                    throw new IllegalArgumentException(
                        "Harga jual tidak boleh di bawah harga beli (aturan database).");
                }

                update(c,
                    "UPDATE barang SET harga_jual=?, stok_minimum=?, aktif=1 WHERE kode=?",
                    price, minimum, kode.trim());

                audit(c, user, "barang", "ATUR_HARGA", null,
                    kode.trim() + " harga=" + price + " min=" + minimum,
                    "Harga dan stok minimum ditetapkan Pemilik; barang aktif");
                c.commit();
            } catch (SQLException | RuntimeException ex) {
                c.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw Koneksi.problem(ex);
        }
    }

    public static void active(int user,String kode,boolean enabled) {
        try(Connection c=Koneksi.connect()){
            update(c,"UPDATE barang SET aktif=? WHERE kode=?",enabled?1:0,kode);
            audit(c,user,"barang","STATUS",null,kode+" aktif="+enabled,"Nonaktif bukan hapus");
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    private static int pemasok(Connection c,String name)throws SQLException{
        try(PreparedStatement p=c.prepareStatement("SELECT id FROM pemasok WHERE nama=? LIMIT 1")){
            p.setString(1,name);try(ResultSet r=p.executeQuery()){if(r.next())return r.getInt(1);}
        }
        return insertId(c,"INSERT INTO pemasok(nama,kontak) VALUES(?,?)",name,"-");
    }
    public static void receipt(int user,String kode,String namaPemasok,int faktur,int baik,int rusak,String payment,java.time.LocalDate due){
        try(Connection c=Koneksi.connect()){
            c.setAutoCommit(false);
            try{
                int supplier=pemasok(c,namaPemasok);
                int id=insertId(c,"INSERT INTO penerimaan(no_faktur,pemasok_id,tanggal,status_verifikasi,status_bayar,jatuh_tempo,dibuat_oleh) VALUES(?,?,CURDATE(),'menunggu',?,?,?)",
                    "FKT-"+System.currentTimeMillis(),supplier,payment,due==null?null:java.sql.Date.valueOf(due),user);
                update(c,"INSERT INTO detail_penerimaan(penerimaan_id,kode_barang,jumlah_faktur,jumlah_baik,jumlah_rusak) VALUES(?,?,?,?,?)",id,kode,faktur,baik,rusak);
                audit(c,user,"penerimaan","TAMBAH",null,String.valueOf(id),"Menunggu verifikasi pemilik; stok belum bertambah");
                c.commit();
            }catch(SQLException ex){c.rollback();throw ex;}
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    public static void reviewReceipt(int user,int id,boolean approve){
        try(Connection c=Koneksi.connect()){
            c.setAutoCommit(false);
            try{
                int changed;
                try(PreparedStatement p=c.prepareStatement("UPDATE penerimaan SET status_verifikasi=?,diverifikasi_oleh=? WHERE id=? AND status_verifikasi='menunggu'")){
                    p.setString(1,approve?"disetujui":"ditolak");p.setInt(2,user);p.setInt(3,id);changed=p.executeUpdate();
                }
                if(changed!=1)throw new SQLException("Penerimaan sudah diputuskan / tidak ditemukan");
                if(approve) update(c,"UPDATE barang b JOIN detail_penerimaan d ON d.kode_barang=b.kode SET b.stok=b.stok+d.jumlah_baik WHERE d.penerimaan_id=?",id);
                audit(c,user,"penerimaan",approve?"SETUJUI":"TOLAK","menunggu",approve?"disetujui":"ditolak","Jumlah rusak tidak menambah stok");
                c.commit();
            }catch(SQLException ex){c.rollback();throw ex;}
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    public static void order(int user,String supplier,String kode,int qty) {
        try(Connection c=Koneksi.connect()){
            int id=pemasok(c,supplier);
            update(c,"INSERT INTO pesanan_pemasok(pemasok_id,kode_barang,jumlah,dibuat_oleh) VALUES(?,?,?,?)",id,kode,qty,user);
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    public static void returnRequest(int user,String no,String kode,int qty,String reason,boolean resell,String action){
        try(Connection c=Koneksi.connect()){
            c.setAutoCommit(false);
            try{
                String sql="SELECT t.id, t.waktu, d.jumlah FROM transaksi t JOIN detail_transaksi d ON d.transaksi_id=t.id WHERE t.no_transaksi=? AND t.status='lunas' AND d.kode_barang=? FOR UPDATE";
                int trx;int limit;LocalDateTime time;
                try(PreparedStatement p=c.prepareStatement(sql)){
                    p.setString(1,no);p.setString(2,kode);
                    try(ResultSet r=p.executeQuery()){
                        if(!r.next())throw new SQLException("Transaksi/barang pada struk tidak ditemukan");
                        trx=r.getInt("id");time=time(r.getTimestamp("waktu"));limit=r.getInt("jumlah");
                    }
                }
                if(time.isAfter(LocalDateTime.now()))throw new SQLException("Tanggal transaksi berada di masa depan");
                if(time.isBefore(LocalDateTime.now().minusDays(2)))throw new SQLException("Melewati batas retur 2 hari");
                int returned=0;
                try(PreparedStatement p=c.prepareStatement("SELECT COALESCE(SUM(jumlah),0) FROM retur WHERE transaksi_id=? AND kode_barang=? AND status<>'ditolak'")){
                    p.setInt(1,trx);p.setString(2,kode);try(ResultSet r=p.executeQuery()){if(r.next())returned=r.getInt(1);}
                }
                if(qty<1||qty+returned>limit)throw new SQLException("Jumlah retur melampaui barang pada struk");
                insertId(c,"INSERT INTO retur(no_retur,transaksi_id,kode_barang,jumlah,alasan,tindakan,layak_jual,status) VALUES(?,?,?,?,?,?,?,'menunggu')",
                   "RTR-"+System.currentTimeMillis(),trx,kode,qty,reason,action,resell?1:0);
                audit(c,user,"retur","AJUKAN",null,no+" "+kode,"Menunggu persetujuan pemilik");
                c.commit();
            }catch(SQLException ex){c.rollback();throw ex;}
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    public static void reviewReturn(int user,int id,boolean approve){
        try(Connection c=Koneksi.connect()){
            c.setAutoCommit(false);
            try{
                String code=null;int qty=0;boolean resell=false;
                try(PreparedStatement p=c.prepareStatement("SELECT kode_barang,jumlah,layak_jual FROM retur WHERE id=? AND status='menunggu' FOR UPDATE")){
                    p.setInt(1,id);try(ResultSet r=p.executeQuery()){
                        if(!r.next())throw new SQLException("Retur sudah diputuskan");
                        code=r.getString("kode_barang");qty=r.getInt("jumlah");resell=r.getBoolean("layak_jual");
                    }
                }
                update(c,"UPDATE retur SET status=?,disetujui_oleh=? WHERE id=?",approve?"disetujui":"ditolak",user,id);
                if(approve&&resell)update(c,"UPDATE barang SET stok=stok+? WHERE kode=?",qty,code);
                audit(c,user,"retur",approve?"SETUJUI":"TOLAK","menunggu",approve?"disetujui":"ditolak",resell?"Layak jual dikembalikan ke stok":"Barang rusak tidak masuk stok");
                c.commit();
            }catch(SQLException ex){c.rollback();throw ex;}
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    public static int openShift(int user,long modal) {
        try(Connection c=Koneksi.connect()) {
            return insertId(c,"INSERT INTO shift (kasir_id,waktu_buka,modal_awal) VALUES (?,NOW(),?)",user,modal);
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }
    public static void closeShift(int user,int id,long uang,long selisih,String note){
        try(Connection c=Koneksi.connect()){
            try(PreparedStatement p=c.prepareStatement("UPDATE shift SET waktu_tutup=NOW(),uang_fisik=?,selisih=?,terkunci=1,catatan_klarifikasi=? WHERE id=? AND kasir_id=? AND waktu_tutup IS NULL")){
                setLong(p,1,uang);setLong(p,2,selisih);p.setString(3,note);p.setInt(4,id);p.setInt(5,user);
                if(p.executeUpdate()!=1)throw new SQLException("Shift tidak aktif atau sudah ditutup");
            }
        }catch(SQLException ex){throw Koneksi.problem(ex);}
    }

   
    public static boolean send(Transaksi t) {
        if (t == null || t.getKunciUnik() == null || t.getKunciUnik().isBlank()) {
            throw new IllegalArgumentException("Kunci unik transaksi wajib ada.");
        }
        if (t.getDetail() == null || t.getDetail().isEmpty()) {
            throw new BusinessFailure("Detail transaksi tidak boleh kosong.");
        }

        try (Connection c = Koneksi.connect()) {
            c.setAutoCommit(false);
            try {
                // Jika UUID sudah pernah diterima, jangan mengurangi stok lagi.
                try (PreparedStatement p = c.prepareStatement(
                        "SELECT id FROM transaksi WHERE kunci_idempoten=?")) {
                    p.setString(1, t.getKunciUnik());
                    try (ResultSet r = p.executeQuery()) {
                        if (r.next()) {
                            c.commit();
                            return false;
                        }
                    }
                }

                // Setiap transaksi baru harus terikat pada shift yang masih aktif.
                try (PreparedStatement p = c.prepareStatement(
                        "SELECT waktu_tutup, terkunci FROM shift WHERE id=? FOR UPDATE")) {
                    p.setInt(1, t.getShiftId());
                    try (ResultSet r = p.executeQuery()) {
                        if (!r.next() || r.getTimestamp("waktu_tutup") != null
                                || r.getBoolean("terkunci")) {
                            throw new SQLException("Shift sudah ditutup atau tidak ditemukan", "PBTG0");
                        }
                    }
                }

               
                Map<String, Integer> kebutuhan = new LinkedHashMap<>();
                for (DetailTransaksi d : t.getDetail()) {
                    if (d.getJumlah() <= 0) {
                        throw new SQLException("Jumlah barang harus lebih dari nol", "PBTG0");
                    }
                    kebutuhan.merge(d.getKodeBarang(), d.getJumlah(), Math::addExact);
                }
                for (Map.Entry<String, Integer> item : kebutuhan.entrySet()) {
                    try (PreparedStatement p = c.prepareStatement(
                            "SELECT stok, aktif FROM barang WHERE kode=? FOR UPDATE")) {
                        p.setString(1, item.getKey());
                        try (ResultSet r = p.executeQuery()) {
                            if (!r.next() || !r.getBoolean("aktif")
                                    || r.getInt("stok") < item.getValue()) {
                                throw new SQLException(
                                    "Stok barang " + item.getKey() + " tidak mencukupi atau nonaktif", "PBTG0");
                            }
                        }
                    }
                }

                int id = insertId(c,
                    "INSERT INTO transaksi " +
                    "(no_transaksi,kunci_idempoten,shift_id,waktu,subtotal,diskon,total," +
                    "metode_bayar,nominal_bayar,kembalian,status) " +
                    "VALUES (?,?,?,?,?,?,?,?,?,?,'lunas')",
                    t.getNomor(), t.getKunciUnik(), t.getShiftId(),
                    Timestamp.valueOf(t.getWaktu()), t.getSubtotal(), t.getDiskon(),
                    t.getTotal(),
                    switch (t.getMetode()) {
                        case "Tunai" -> "tunai";
                        case "QRIS" -> "qris";
                        default -> "transfer";
                    },
                    t.getNominalBayar(), t.getKembalian());
                
                for (DetailTransaksi d : t.getDetail()) {
                    update(c,
                        "INSERT INTO detail_transaksi " +
                        "(transaksi_id,kode_barang,jumlah,harga_satuan,harga_beli) " +
                        "VALUES (?,?,?,?,?)",
                        id, d.getKodeBarang(), d.getJumlah(),
                        d.getHargaSatuan(), d.getHargaBeli());
                }

                c.commit();
                return true;
            } catch (SQLException ex) {
                c.rollback();
                // Dua kiriman bersamaan dengan UUID sama: hanya satu yang disimpan.
                // Jika pada saat INSERT telah disimpan oleh koneksi lain,
                // balas sebagai duplikat alih-alih mengirim ulang stok.
                if ("23000".equals(ex.getSQLState())) {
                    try (PreparedStatement p = c.prepareStatement(
                            "SELECT id FROM transaksi WHERE kunci_idempoten=?")) {
                        p.setString(1, t.getKunciUnik());
                        try (ResultSet r = p.executeQuery()) {
                            if (r.next()) {
                                c.commit();
                                return false;
                            }
                        }
                    }
                }
                throw ex;
            }
        } catch (SQLException ex) {
            if ("PBTG0".equals(ex.getSQLState())
                    || "23000".equals(ex.getSQLState())) {
                throw new BusinessFailure("Transaksi ditolak server: " + ex.getMessage());
            }
            throw Koneksi.problem(ex);
        }
    }

    public static int countServer(){
        try(Connection c=Koneksi.connect();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT COUNT(*) FROM transaksi")){
            return r.next()?r.getInt(1):0;
        }catch(SQLException ex){return 0;}
    }
}
