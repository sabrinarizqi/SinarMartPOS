package sinarmart;

import Koneksi.Koneksi;

import java.sql.*;

/** Jalankan 'ant db-check' setelah driver JDBC dan database MySQL tersedia. Tidak mengubah data. */
public final class DatabaseConnectionCheck {
    public static void main(String[] args) throws Exception {
        try(Connection c=Koneksi.connect()) {
            System.out.println("Terhubung MariaDB/MySQL: "+c.getMetaData().getDatabaseProductVersion());
            String[] tables={"pengguna","barang","shift","transaksi","detail_transaksi","penerimaan","detail_penerimaan","retur","pemasok","jejak_perubahan"};
            for(String table:tables){
                try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT COUNT(*) FROM "+table)) {
                    if(r.next())System.out.printf("Tabel %-20s : %d baris%n",table,r.getInt(1));
                }
            }
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT username,peran,aktif FROM pengguna ORDER BY id")) {
                while(r.next())System.out.println("Akun: "+r.getString(1)+" / "+r.getString(2)+" / aktif="+r.getBoolean(3));
            }
            try(Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT COUNT(*) FROM information_schema.statistics WHERE TABLE_SCHEMA=DATABASE() AND TABLE_NAME='transaksi' AND INDEX_NAME='kunci_idempoten' AND NON_UNIQUE=0")) {
                if(!r.next()||r.getInt(1)!=1)throw new IllegalStateException("Indeks UNIQUE kunci_idempoten hilang");
            }
            System.out.println("DB CHECK LULUS: data tersedia, UNIQUE UUID transaksi ditemukan. Ini BELUM uji pembayaran end-to-end.");
        }
    }
}
