package Koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Koneksi {

    private static final String URL =
            "jdbc:mysql://localhost:3306/sinar_mart";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Koneksi() {
    }

    public static Connection connect() throws SQLException {
        DriverManager.setLoginTimeout(5);
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static boolean ping() {
        try (Connection conn = connect()) {
            return conn.isValid(3);
        } catch (SQLException ex) {
            System.out.println("Koneksi gagal: " + ex.getMessage());
            return false;
        }
    }

    public static IllegalStateException problem(SQLException ex) {
        return new IllegalStateException(
            "Database tidak dapat diakses: " + ex.getMessage()
            + "\nPastikan MySQL XAMPP aktif,"
            + " database sinar_mart tersedia,"
            + " dan MySQL Connector/J terpasang.",
            ex
        );
    }
}
