package sinarmart;

import java.nio.file.*;
import java.util.*;

/** Uji unit model dan antrean JSON tanpa database/driver (ant test). */
public final class ProyekSanityTest {
    private static int passed;
    private static void check(boolean ok,String name){if(!ok)throw new AssertionError(name);System.out.println("LULUS: "+name);passed++;}
    public static void main(String[] args) throws Exception {
        Barang beras=new Barang("B001","Beras 5 kg","Sembako","kantong",62000,68000,40,10);
        Barang minyak=new Barang("B002","Minyak 1 L","Sembako","botol",16000,18000,60,15);
        Barang teh=new Barang("B003","Teh Botol","Minuman","botol",3800,5000,120,24);
        List<DetailTransaksi> lines=List.of(new DetailTransaksi(beras,1),new DetailTransaksi(minyak,2),new DetailTransaksi(teh,3));
        Transaksi trx=new Transaksi("TRX-20261205-9999","Rina",lines,new PembayaranTunai(120000));trx.setShiftId(1);
        check(trx.getSubtotal()==119000,"Subtotal stimulus Rp119.000");
        check(trx.getDiskon()==5950,"Diskon 5% Rp5.950");
        check(trx.getTotal()==113050,"Total Rp113.050");
        check(trx.getKembalian()==6950,"Kembalian Rp6.950");
        check(trx.getKunciUnik()!=null&&!trx.getKunciUnik().isBlank(),"Kunci unik dibuat saat transaksi");
        Barang exact=new Barang("A","Tepat 100k","Uji","pcs",50000,100000,3,1);
        Transaksi hundred=new Transaksi("T-100","Rina",List.of(new DetailTransaksi(exact,1)),new PembayaranTunai(100000));
        check(hundred.getDiskon()==0,"Tepat Rp100.000 tanpa diskon");
        Barang below=new Barang("B","Di bawah 100k","Uji","pcs",1000,99999,3,1);
        check(new Transaksi("T-99","Rina",List.of(new DetailTransaksi(below,1)),new PembayaranTunai(100000)).getDiskon()==0,"Di bawah 100k tanpa diskon");
        boolean rejected=false;try{new Transaksi("T-CASH","Rina",lines,new PembayaranTunai(100000));}catch(IllegalArgumentException ex){rejected=true;}
        check(rejected,"Pembayaran tunai kurang ditolak");
        rejected=false;try{new Transaksi("T-QRIS","Rina",lines,new PembayaranNonTunai("QRIS",113050,false));}catch(IllegalArgumentException ex){rejected=true;}
        check(rejected,"QRIS belum dikonfirmasi ditolak");
        int initial=beras.getStok();rejected=false;try{beras.kurangiStok(initial+1);}catch(IllegalArgumentException ex){rejected=true;}
        check(rejected&&beras.getStok()==initial,"Stok kurang ditolak tanpa perubahan stok");
        beras.kurangiStok(1);check(beras.getStok()==initial-1,"Stok berkurang saat metode model dipanggil");
        Shift shift=new Shift("Rina",200000);shift.tambahPenjualanTunai(trx.getTotal());shift.tutup(313050);
        check(!shift.isTerbuka()&&shift.getSelisih()==0,"Perhitungan tutup shift uang sesuai");
        rejected=false;try{shift.tambahPenjualanTunai(100);}catch(IllegalStateException ex){rejected=true;}
        check(rejected,"Shift tertutup tidak menerima penjualan tunai");
        check(new Struk().buat(trx).contains("113.050")&&new Struk().buat(trx).contains("6.950"),"Format struk sesuai stimulus");
        int tempId=999999;
        try {
            LocalQueue.save(tempId,List.of(trx));
            Path p=Paths.get(System.getProperty("user.dir"),"localdata","pending_"+tempId+".json");
            check(Files.readString(p).contains("\"uuid\"")&&Files.readString(p).contains("\"items\""),"Berkas offline JSON memuat UUID dan rincian");
            List<Transaksi> loaded=LocalQueue.load(tempId);
            check(loaded.size()==1&&loaded.get(0).getKunciUnik().equals(trx.getKunciUnik()),"Antrean JSON memulihkan UUID yang sama");
            check(loaded.get(0).getDetail().size()==3&&loaded.get(0).getTotal()==113050,"Antrean JSON memulihkan nominal dan detail");
            LocalQueue.save(tempId,List.of());
            check(LocalQueue.load(tempId).isEmpty(),"Pengiriman terkonfirmasi bisa membersihkan antrean");
        } finally { Files.deleteIfExists(Paths.get(System.getProperty("user.dir"),"localdata","pending_"+tempId+".json")); }
        System.out.println("TOTAL "+passed+" UJI UNIT LULUS (tanpa koneksi database)");
    }
}
