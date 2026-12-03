package sinarmart;
public abstract class Pembayaran {
    public abstract String metode();
    public abstract long nominal();
    public abstract void validasi(long total);
    public long kembalian(long total) { return 0; }
}
