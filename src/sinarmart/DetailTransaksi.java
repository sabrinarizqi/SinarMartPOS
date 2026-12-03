package sinarmart;

import sinarmart.Barang;
public final class DetailTransaksi {
    private final String kodeBarang, namaBarang;
    private final long hargaSatuan, hargaBeli;
    private final int jumlah;
    public DetailTransaksi(Barang barang, int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah minimal 1");
        kodeBarang = barang.getKode(); namaBarang = barang.getNama(); hargaSatuan = barang.getHargaJual(); hargaBeli = barang.getHargaBeli(); this.jumlah = jumlah;
    }
    public DetailTransaksi(String kode, String nama, long hargaSatuan, long hargaBeli, int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah minimal 1");
        this.kodeBarang=kode; this.namaBarang=nama; this.hargaSatuan=hargaSatuan;
        this.hargaBeli=hargaBeli; this.jumlah=jumlah;
    }
    public long getHargaBeli() { return hargaBeli; }
    public String getKodeBarang() { return kodeBarang; }
    public String getNamaBarang() { return namaBarang; }
    public long getHargaSatuan() { return hargaSatuan; }
    public int getJumlah() { return jumlah; }
    public long getSubtotal() { return hargaSatuan * jumlah; }
}
