package sinarmart;
import java.time.LocalDateTime;
import java.util.*;

public final class Transaksi {
    private final String nomor, kunciUnik, kasir, metode;
    private final LocalDateTime waktu;
    private final List<DetailTransaksi> detail;
    private final long subtotal, diskon, total, nominalBayar, kembalian;
    private String statusKirim = "MENUNGGU KIRIM";
    private boolean strukPertamaDisimpan;
    private int shiftId;
    public Transaksi(String nomor, String kasir, List<DetailTransaksi> detail, Pembayaran pembayaran) {
        if (detail == null || detail.isEmpty()) throw new IllegalArgumentException("Keranjang kosong");
        this.nomor = nomor; this.kunciUnik = UUID.randomUUID().toString(); this.kasir = kasir;
        this.waktu = LocalDateTime.now(); this.detail = Collections.unmodifiableList(new ArrayList<>(detail));
        this.subtotal = detail.stream().mapToLong(DetailTransaksi::getSubtotal).sum();
        this.diskon = (subtotal > 100000) ? subtotal * 5 / 100 : 0;
        this.total = subtotal - diskon;
        pembayaran.validasi(total);
        this.metode = pembayaran.metode(); this.nominalBayar = pembayaran.nominal();
        this.kembalian = pembayaran.kembalian(total);
    }
    public static Transaksi pulihkan(String nomor,String uuid,String kasir,LocalDateTime waktu,
                    List<DetailTransaksi> detail,long subtotal,long diskon,long total,String metode,
                    long nominal,long kembalian,String status,int shiftId) {
        Transaksi t = new Transaksi(nomor,uuid,kasir,waktu,detail,subtotal,diskon,total,metode,nominal,kembalian);
        t.statusKirim=status; t.shiftId=shiftId; return t;
    }
    private Transaksi(String nomor,String uuid,String kasir,LocalDateTime waktu,
                    List<DetailTransaksi> detail,long subtotal,long diskon,long total,String metode,
                    long nominal,long kembalian) {
        this.nomor=nomor; this.kunciUnik=uuid; this.kasir=kasir; this.waktu=waktu;
        this.detail=Collections.unmodifiableList(new ArrayList<>(detail));
        this.subtotal=subtotal; this.diskon=diskon; this.total=total;
        this.metode=metode; this.nominalBayar=nominal; this.kembalian=kembalian;
    }
    public int getShiftId() {return shiftId;}
    public void setShiftId(int shiftId) {this.shiftId=shiftId;}
    public String getNomor() { return nomor; }
    public String getKunciUnik() { return kunciUnik; }
    public String getKasir() { return kasir; }
    public String getMetode() { return metode; }
    public LocalDateTime getWaktu() { return waktu; }
    public List<DetailTransaksi> getDetail() { return detail; }
    public long getSubtotal() { return subtotal; }
    public long getDiskon() { return diskon; }
    public long getTotal() { return total; }
    public long getNominalBayar() { return nominalBayar; }
    public long getKembalian() { return kembalian; }
    public String getStatusKirim() { return statusKirim; }
    public void tandaiTerkirim() { statusKirim = "TERKIRIM"; }
    public boolean isStrukPertamaDisimpan() { return strukPertamaDisimpan; }
    public void tandaiStrukDisimpan() { strukPertamaDisimpan = true; }
}
