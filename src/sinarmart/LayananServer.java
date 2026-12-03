package sinarmart;

import Koneksi.SqlBackend;
import Koneksi.Koneksi;
public final class LayananServer {
    private boolean simulatedOnline=true;
    public void setOnline(boolean value){simulatedOnline=value;}
    public boolean isOnline(){return simulatedOnline&&Koneksi.ping();}
    public int jumlahTercatat(){return simulatedOnline?SqlBackend.countServer():0;}
    public boolean terima(Transaksi t){
        if(!isOnline())throw new IllegalStateException("Koneksi server sedang offline");
        return SqlBackend.send(t);
    }
}
