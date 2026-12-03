package sinarmart;

import Koneksi.SqlBackend;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public final class DemoStore {
    public static final DemoStore INSTANCE = new DemoStore();
    public static final String KASIR = "Rina"; 
    private final List<Barang> barang = new ArrayList<>();
    private final List<Transaksi> transaksi = new ArrayList<>();
    private final List<Transaksi> pending = new ArrayList<>();
    private final List<Penerimaan> penerimaan = new ArrayList<>();
    private final List<Retur> retur = new ArrayList<>();
    private final List<Pesanan> pesanan = new ArrayList<>();
    private Shift shift;
    private int counter;
    private final LayananServer server = new LayananServer();
    private final AntreanKirim antrean = new AntreanKirim();
    private LoginService.User session;
    private DemoStore() {}
    public synchronized void loadFromDatabase(LoginService.User user) {
        session=user;
        reload();
    }
    public synchronized void clearSession() {
        session=null;barang.clear();transaksi.clear();pending.clear();penerimaan.clear();retur.clear();pesanan.clear();shift=null;counter=0;
    }
    private void ensureSession() {if(session==null)throw new IllegalStateException("Silakan login terlebih dahulu");}
    private void need(LoginService.Role... allowed) {
        ensureSession();for(LoginService.Role role:allowed)if(session.role()==role)return;
        throw new SecurityException("Akses ditolak untuk peran "+session.role());
    }
    private void needOnline(){if(!isOnline())throw new IllegalStateException("Fitur ini memerlukan koneksi database. Mode offline khusus transaksi kasir.");}
    private void reload() {
        ensureSession();
        SqlBackend.Snapshot data=SqlBackend.load(session.id(),session.role()==LoginService.Role.PEMILIK);
        barang.clear();barang.addAll(data.barang());
        transaksi.clear();transaksi.addAll(data.transaksi());
        penerimaan.clear();penerimaan.addAll(data.penerimaan());
        retur.clear();retur.addAll(data.retur());
        pesanan.clear();pesanan.addAll(data.pesanan());
        shift=data.shift();counter=data.counter();
        pending.clear();pending.addAll(LocalQueue.load(session.id()));
        
        Set<String> received=new HashSet<>();for(Transaksi t:transaksi)received.add(t.getKunciUnik());
        pending.removeIf(t->received.contains(t.getKunciUnik()));
        LocalQueue.save(session.id(),pending);
        for(Transaksi t:pending){
            transaksi.add(0,t);
            for(DetailTransaksi d:t.getDetail()){
                Barang b=cariBarang(d.getKodeBarang());if(b!=null)b.setStok(Math.max(0,b.getStok()-d.getJumlah()));
            }
            if(t.getNomor().startsWith("TRX-"+LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)))
                counter=Math.max(counter,Integer.parseInt(t.getNomor().substring(t.getNomor().lastIndexOf('-')+1)));
            if(shift!=null&&shift.isTerbuka()&&shift.getId()==t.getShiftId()&&"Tunai".equals(t.getMetode()))
                shift.tambahPenjualanTunai(t.getTotal());
        }
    }
    public synchronized List<Barang> daftarBarang() {return new ArrayList<>(barang);}
    public synchronized List<Transaksi> daftarTransaksi() {return new ArrayList<>(transaksi);}
    public synchronized List<Penerimaan> daftarPenerimaan(){return new ArrayList<>(penerimaan);}
    public synchronized List<Retur> daftarRetur(){return new ArrayList<>(retur);}
    public synchronized List<Pesanan> daftarPesanan(){return new ArrayList<>(pesanan);}
    public synchronized Barang cariBarang(String code){for(Barang b:barang)if(b.getKode().equalsIgnoreCase(code))return b;return null;}
    public synchronized void tambahBarang(String kode,String nama,String kat,String satuan,long beli,int stok) {
        need(LoginService.Role.GUDANG,LoginService.Role.PEMILIK);needOnline();
        if(kode.isBlank()||nama.isBlank()||kat.isBlank()||satuan.isBlank()||beli<0||stok<0)throw new IllegalArgumentException("Data barang belum valid");
        if(cariBarang(kode)!=null)throw new IllegalArgumentException("Kode barang sudah ada");
        SqlBackend.addBarang(session.id(),kode,nama,kat,satuan,beli,stok);reload();
    }
    public synchronized void aturHarga(String kode,long jual,int minimum,boolean izinDiBawahModal){
        need(LoginService.Role.PEMILIK);needOnline();Barang b=cariBarang(kode);
        if(b==null)throw new IllegalArgumentException("Barang tidak ditemukan");
        if(jual<0||minimum<0)throw new IllegalArgumentException("Harga/stok minimum negatif");
        if(jual<b.getHargaBeli()&&!izinDiBawahModal)throw new IllegalArgumentException("Harga di bawah modal perlu persetujuan pemilik");
        SqlBackend.price(session.id(),kode,jual,minimum);reload();
    }
    public synchronized void setStatusBarang(String kode,boolean aktif){
        need(LoginService.Role.GUDANG,LoginService.Role.PEMILIK);needOnline();
        if(cariBarang(kode)==null)throw new IllegalArgumentException("Barang tidak ditemukan");
        SqlBackend.active(session.id(),kode,aktif);reload();
    }
    public synchronized Shift getShift(){return shift;}
    public synchronized Shift bukaShift(long modal){
        need(LoginService.Role.KASIR);needOnline();
        if(modal<0)throw new IllegalArgumentException("Modal awal negatif");
        if(shift!=null&&shift.isTerbuka())throw new IllegalArgumentException("Satu kasir hanya satu shift terbuka");
        SqlBackend.openShift(session.id(),modal);reload();return shift;
    }
    public synchronized void tutupShift(long fisik){
        need(LoginService.Role.KASIR);needOnline();
        if(!pending.isEmpty())throw new IllegalArgumentException("Sinkronkan transaksi yang menunggu sebelum menutup shift");
        if(shift==null||!shift.isTerbuka())throw new IllegalArgumentException("Tidak ada shift terbuka");
        if(fisik<0)throw new IllegalArgumentException("Uang fisik negatif");
        long beda=fisik-shift.seharusnya();
        // Selisih tidak ditutup-tutupi; catatan klarifikasi tersedia di DB.
        SqlBackend.closeShift(session.id(),shift.getId(),fisik,beda,beda==0?"Sesuai":"Ada selisih, memerlukan klarifikasi pemilik");reload();
    }
    public synchronized Transaksi bayar(Map<String,Integer> keranjang,Pembayaran pembayaran){
        need(LoginService.Role.KASIR);
        if(shift==null||!shift.isTerbuka())throw new IllegalArgumentException("Buka shift dahulu sebelum transaksi");
        if(keranjang==null||keranjang.isEmpty())throw new IllegalArgumentException("Keranjang masih kosong");
        List<DetailTransaksi> details=new ArrayList<>();
        for(Map.Entry<String,Integer> item:keranjang.entrySet()){
            Barang b=cariBarang(item.getKey());
            if(b==null||!b.isAktif()||b.getHargaJual()<=0)throw new IllegalArgumentException("Produk tidak aktif atau harga belum ditetapkan");
            if(item.getValue()==null||item.getValue()<1||item.getValue()>b.getStok())throw new IllegalArgumentException("Stok "+b.getNama()+" tidak cukup");
            details.add(new DetailTransaksi(b,item.getValue()));
        }
        String no="TRX-"+LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)+"-"+String.format("%04d",counter+1);
        Transaksi t=new Transaksi(no,session.nama(),details,pembayaran); 
        t.setShiftId(shift.getId());
        
        List<Transaksi> next=new ArrayList<>(pending);next.add(t);LocalQueue.save(session.id(),next);
        pending.add(t);
        if(isOnline()){
            try {server.terima(t);t.tandaiTerkirim();pending.remove(t);LocalQueue.save(session.id(),pending);}
            catch(SqlBackend.BusinessFailure invalid){
                pending.remove(t);LocalQueue.save(session.id(),pending);throw invalid;
            } catch(Exception uncertain){
               
            }
        }
        counter++;
        for(DetailTransaksi d:details)cariBarang(d.getKodeBarang()).kurangiStok(d.getJumlah());
        transaksi.add(0,t);
        if("Tunai".equals(t.getMetode()))shift.tambahPenjualanTunai(t.getTotal());
        return t;
    }
    public synchronized boolean isOnline(){return server.isOnline();}
    public synchronized void setOnline(boolean online){
        server.setOnline(online);
        if(server.isOnline())sinkronSekarang();
    }
    public synchronized int jumlahMenunggu(){return pending.size();}
    public synchronized int jumlahServer(){return server.jumlahTercatat();}
    public synchronized int sinkronSekarang(){
        need(LoginService.Role.KASIR);needOnline();int done=0;
        try {
            done=antrean.kirimSemua(server,pending,t->{
                pending.remove(t);LocalQueue.save(session.id(),pending);
            });
        } catch(Exception ex){throw new IllegalStateException("Sinkronisasi gagal; antrean masih tersimpan: "+ex.getMessage(),ex);}
        reload();return done;
    }
    public synchronized boolean kirimUlang(Transaksi t){
        need(LoginService.Role.KASIR);needOnline();
        boolean newSend=server.terima(t);
        t.tandaiTerkirim();pending.removeIf(p->p.getKunciUnik().equals(t.getKunciUnik()));
        LocalQueue.save(session.id(),pending);reload();return newSend;
    }
    public synchronized long omzet(){return transaksi.stream().mapToLong(Transaksi::getTotal).sum();}
    public synchronized long totalTunai(){return transaksi.stream().filter(t->"Tunai".equals(t.getMetode())).mapToLong(Transaksi::getTotal).sum();}
    public synchronized long totalNonTunai(){return omzet()-totalTunai();}
    public synchronized long labaKotorEstimasi(){
        long profit=0;for(Transaksi t:transaksi){long cost=0;for(DetailTransaksi d:t.getDetail())cost+=d.getHargaBeli()*d.getJumlah();profit+=t.getTotal()-cost;}
        return profit;
    }
    public synchronized int barangMenipis(){return (int)barang.stream().filter(b->b.isAktif()&&b.getStok()<b.getStokMinimum()).count();}
    public synchronized Penerimaan buatPenerimaan(String kode,String pemasok,int faktur,int baik,int rusak){
        return buatPenerimaan(kode,pemasok,faktur,baik,rusak,"tunai",null);
    }
    public synchronized Penerimaan buatPenerimaan(String kode,String pemasok,int faktur,int baik,int rusak,String metodeBayar,java.time.LocalDate due){
        need(LoginService.Role.GUDANG,LoginService.Role.PEMILIK);needOnline();
        if(!"tunai".equals(metodeBayar)&&!"utang".equals(metodeBayar))throw new IllegalArgumentException("Metode bayar pemasok tidak valid");
        if("utang".equals(metodeBayar)&&due==null)throw new IllegalArgumentException("Masukkan tanggal jatuh tempo utang");
        if(cariBarang(kode)==null)throw new IllegalArgumentException("Barang tidak ditemukan");
        if(pemasok.isBlank()||faktur<1||baik<0||rusak<0||baik+rusak!=faktur)throw new IllegalArgumentException("Jumlah baik + rusak harus sama dengan jumlah faktur");
        SqlBackend.receipt(session.id(),kode,pemasok,faktur,baik,rusak,metodeBayar,due);reload();return penerimaan.get(0);
    }
    public synchronized void setujuiPenerimaan(Penerimaan r){reviewReceipt(r,true);}
    public synchronized void tolakPenerimaan(Penerimaan r){reviewReceipt(r,false);}
    private void reviewReceipt(Penerimaan r,boolean approve){
        need(LoginService.Role.PEMILIK);needOnline();SqlBackend.reviewReceipt(session.id(),Integer.parseInt(r.id),approve);reload();
    }
    public synchronized void buatPesanan(String namaPemasok,String kode,int jumlah){
        need(LoginService.Role.GUDANG,LoginService.Role.PEMILIK);needOnline();
        if(namaPemasok.isBlank()||cariBarang(kode)==null||jumlah<1)throw new IllegalArgumentException("Pesanan tidak valid");
        SqlBackend.order(session.id(),namaPemasok,kode,jumlah);reload();
    }
    public synchronized void buatRetur(String nomor,String kode,int qty,String reason,boolean layak){
        buatRetur(nomor,kode,qty,reason,layak,"uang_kembali");
    }
    public synchronized void buatRetur(String nomor,String kode,int qty,String reason,boolean layak,String action){
        need(LoginService.Role.KASIR);needOnline();
        if(!"uang_kembali".equals(action)&&!"tukar_barang".equals(action))throw new IllegalArgumentException("Tindakan retur tidak valid");
        if(nomor.isBlank()||reason.isBlank()||qty<1)throw new IllegalArgumentException("Lengkapi nomor transaksi, jumlah, dan alasan retur");
        SqlBackend.returnRequest(session.id(),nomor,kode,qty,reason,layak,action);reload();
    }
    public synchronized void setujuiRetur(Retur r){reviewReturn(r,true);}
    public synchronized void tolakRetur(Retur r){reviewReturn(r,false);}
    private void reviewReturn(Retur r,boolean yes){
        need(LoginService.Role.PEMILIK);needOnline();SqlBackend.reviewReturn(session.id(),Integer.parseInt(r.id),yes);reload();
    }
    public static final class Penerimaan {
        public final String id,kodeBarang,namaBarang,pemasok;
        public final int jumlahFaktur,jumlahBaik,jumlahRusak;
        public String status;
        public Penerimaan(String id,String kode,String nama,String pemasok,int faktur,int baik,int rusak,String status){
            this.id=id;this.kodeBarang=kode;this.namaBarang=nama;this.pemasok=pemasok;
            jumlahFaktur=faktur;jumlahBaik=baik;jumlahRusak=rusak;this.status=status;
        }
    }
    public static final class Retur {
        public final String id,nomorTransaksi,namaBarang,alasan;
        public final int jumlah;public final long nominal;public final boolean layakJual;
        public final LocalDateTime tanggal;public String status;
        public Retur(String id,String no,String nama,int qty,long value,String reason,boolean layak,LocalDateTime date,String status){
            this.id=id;nomorTransaksi=no;namaBarang=nama;jumlah=qty;nominal=value;alasan=reason;layakJual=layak;tanggal=date;this.status=status;
        }
    }
    public static final class Pesanan {
        public final String id,pemasok,namaBarang,status;public final int jumlah;
        public Pesanan(String id,String pemasok,String name,int qty,String status){this.id=id;this.pemasok=pemasok;namaBarang=name;jumlah=qty;this.status=status;}
    }
}
