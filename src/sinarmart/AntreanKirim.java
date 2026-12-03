package sinarmart;
import java.util.*;
import java.util.function.Consumer;

public final class AntreanKirim {
    public int kirimSemua(LayananServer server,List<Transaksi> pending,Consumer<Transaksi> onConfirmed) {
        if(!server.isOnline())return 0;
        int count=0;
        for(Transaksi t:new ArrayList<>(pending)){
            server.terima(t);             // true=baru; false=UUID sudah diterima, keduanya aman
            t.tandaiTerkirim();
            onConfirmed.accept(t);        // callback menyimpan JSON setelah tiap konfirmasi
            count++;
        }
        return count;
    }
}
