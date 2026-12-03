package sinarmart;
import java.time.LocalDateTime;
public final class Shift {
    private final String kasir;
    private int id;
    private final long modalAwal;
    private final LocalDateTime mulai;
    private LocalDateTime selesai;
    private long penjualanTunai, uangFisik, selisih;
    public Shift(String kasir, long modalAwal) {
        if(modalAwal < 0) throw new IllegalArgumentException("Modal awal tidak boleh negatif");
        this.kasir = kasir; this.modalAwal = modalAwal; mulai = LocalDateTime.now();
    }
    public static Shift pulihkan(int id, String kasir, long modal,LocalDateTime buka,
                          LocalDateTime tutup,long tunai,long fisik,long selisih) {
        return new Shift(id,kasir,modal,buka,tutup,tunai,fisik,selisih);
    }
    private Shift(int id,String kasir,long modal,LocalDateTime buka,LocalDateTime tutup,
                     long tunai,long fisik,long selisih) {
        this.id=id;this.kasir=kasir;this.modalAwal=modal;this.mulai=buka;
        this.selesai=tutup;this.penjualanTunai=tunai;this.uangFisik=fisik;this.selisih=selisih;
    }
    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public boolean isTerbuka() { return selesai == null; }
    public void tambahPenjualanTunai(long n) { if(!isTerbuka()) throw new IllegalStateException("Shift sudah ditutup"); penjualanTunai += n; }
    public long seharusnya() { return modalAwal + penjualanTunai; }
    public void tutup(long fisik) { if(!isTerbuka()) throw new IllegalStateException("Shift sudah ditutup"); uangFisik = fisik; selisih = fisik - seharusnya(); selesai = LocalDateTime.now(); }
    public String getKasir() { return kasir; }
    public long getModalAwal() { return modalAwal; }
    public long getPenjualanTunai() { return penjualanTunai; }
    public long getUangFisik() { return uangFisik; }
    public long getSelisih() { return selisih; }
    public LocalDateTime getMulai() { return mulai; }
    public LocalDateTime getSelesai() { return selesai; }
}
