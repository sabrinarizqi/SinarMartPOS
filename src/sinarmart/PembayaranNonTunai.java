package sinarmart;

public final class PembayaranNonTunai extends Pembayaran {
    private final String jenis;
    private final boolean sudahDikonfirmasi;
    private final long uang;
    public PembayaranNonTunai(String jenis, long total, boolean sudahDikonfirmasi) {
        if (!"QRIS".equals(jenis) && !"Transfer".equals(jenis)) throw new IllegalArgumentException("Metode non-tunai tidak dikenal");
        this.jenis = jenis; this.uang = total; this.sudahDikonfirmasi = sudahDikonfirmasi;
    }
    @Override public String metode() { return jenis; }
    @Override public long nominal() { return uang; }
    @Override public void validasi(long total) { if(!sudahDikonfirmasi) throw new IllegalArgumentException("Konfirmasi bukti pembayaran " + jenis + " terlebih dahulu."); }
}
