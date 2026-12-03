package sinarmart;

public final class Barang {
    private final String kode;
    private String nama, kategori, satuan;
    private long hargaBeli, hargaJual;
    private int stok, stokMinimum;
    private boolean aktif;

    public Barang(String kode, String nama, String kategori, String satuan, long hargaBeli,
                  long hargaJual, int stok, int stokMinimum) {
        this.kode = kode; this.nama = nama; this.kategori = kategori; this.satuan = satuan;
        this.hargaBeli = hargaBeli; this.hargaJual = hargaJual;
        this.stok = stok; this.stokMinimum = stokMinimum; this.aktif = true;
    }
    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public String getSatuan() { return satuan; }
    public long getHargaBeli() { return hargaBeli; }
    public long getHargaJual() { return hargaJual; }
    public int getStok() { return stok; }
    public void setStok(int stok) {if(stok<0)throw new IllegalArgumentException("Stok negatif");this.stok=stok;}
    public int getStokMinimum() { return stokMinimum; }
    public boolean isAktif() { return aktif; }
    public void setNama(String v) { nama = v; }
    public void setKategori(String v) { kategori = v; }
    public void setSatuan(String v) { satuan = v; }
    public void setHargaBeli(long v) { if(v < 0) throw new IllegalArgumentException("Harga beli negatif"); hargaBeli = v; }
    public void setHargaJual(long v) { if(v < 0) throw new IllegalArgumentException("Harga jual negatif"); hargaJual = v; }
    public void setStokMinimum(int v) { if(v < 0) throw new IllegalArgumentException("Stok minimum negatif"); stokMinimum = v; }
    public void setAktif(boolean v) { aktif = v; }
    public void tambahStok(int jumlah) { if(jumlah <= 0) throw new IllegalArgumentException("Jumlah harus positif"); stok += jumlah; }
    public void kurangiStok(int jumlah) {
        if(jumlah <= 0 || jumlah > stok) throw new IllegalArgumentException("Stok " + nama + " tidak cukup. Tersedia " + stok + ".");
        stok -= jumlah;
    }
}
