package sinarmart;
import java.time.format.DateTimeFormatter;
import java.text.NumberFormat;
import java.util.Locale;

public final class Struk {
    private static String angka(long n) { return NumberFormat.getNumberInstance(new Locale("id", "ID")).format(n); }
    public String buat(Transaksi t) {
        StringBuilder s = new StringBuilder();
        s.append("              TOKO SINAR MART\n");
        s.append("       Jl. Mawar No. 12, Kota Contoh\n");
        s.append("-------------------------------------------\n");
        s.append("No    : ").append(t.getNomor()).append("\n");
        s.append("Tgl   : ").append(t.getWaktu().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))).append("\n");
        s.append("Kasir : ").append(t.getKasir()).append("\n");
        s.append("-------------------------------------------\n");
        for (DetailTransaksi d : t.getDetail()) {
            s.append(d.getNamaBarang()).append("\n");
            s.append(String.format("  %d x %s%21s\n", d.getJumlah(), angka(d.getHargaSatuan()), angka(d.getSubtotal())));
        }
        s.append("-------------------------------------------\n");
        s.append(String.format("%-29s%12s\n", "Subtotal", angka(t.getSubtotal())));
        s.append(String.format("%-29s%12s\n", "Diskon 5%", "-" + angka(t.getDiskon())));
        s.append(String.format("%-29s%12s\n", "TOTAL", angka(t.getTotal())));
        s.append(String.format("%-29s%12s\n", t.getMetode(), angka(t.getNominalBayar())));
        if("Tunai".equals(t.getMetode())) s.append(String.format("%-29s%12s\n", "Kembali", angka(t.getKembalian())));
        s.append("-------------------------------------------\n");
        s.append("         Terima kasih, selamat belanja\n");
        return s.toString();
    }
}
