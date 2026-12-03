package sinarmart;

public final class PembayaranTunai extends Pembayaran {
    private final long uang;
    public PembayaranTunai(long uang) { this.uang = uang; }
    @Override public String metode() { return "Tunai"; }
    @Override public long nominal() { return uang; }
    @Override public void validasi(long total) { if (uang < total) throw new IllegalArgumentException("Uang tunai kurang dari total pembayaran."); }
    @Override public long kembalian(long total) { return uang - total; }
}
