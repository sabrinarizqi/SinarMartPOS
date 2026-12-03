package Koneksi;

import java.sql.Connection;
import java.sql.SQLException;

public class CekKoneksi {

    public static void main(String[] args) {

        try (Connection conn = Koneksi.connect()) {

            if (conn.isValid(3)) {
                System.out.println("Koneksi database berhasil!");
                System.out.println("Database: sinar_mart");
            } else {
                System.out.println("Koneksi database gagal!");
            }

        } catch (SQLException e) {
            System.out.println("Gagal terhubung ke database!");
            System.out.println("Penyebab: " + e.getMessage());
        }
    }
}
