package sinarmart;

import Koneksi.Koneksi;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.Arrays;
import java.util.Locale;
import sinarmart.DemoStore;

public final class LoginService {
    public enum Role { KASIR, GUDANG, PEMILIK }
    public record User(int id, String nama, String username, Role role) {}
    private static User loggedIn;
    private LoginService() {}
    public static synchronized User current() {
        if (loggedIn == null) throw new IllegalStateException("Silakan login terlebih dahulu.");
        return loggedIn;
    }
    public static synchronized void logout() { loggedIn = null; DemoStore.INSTANCE.clearSession(); }
    public static synchronized Role identifikasi(String username, char[] password) {
        loggedIn = null;
        if (username == null || password == null || username.isBlank()) return null;
        final String hash = sha256(password);
        String sql = "SELECT id,nama,username,password_hash,peran,aktif FROM pengguna WHERE username=?";
        try (Connection connection = Koneksi.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username.trim());
            try (ResultSet r = statement.executeQuery()) {
                if (!r.next() || !r.getBoolean("aktif")) return null;
                byte[] actual = hash.toLowerCase(Locale.ROOT).getBytes(StandardCharsets.US_ASCII);
                byte[] expected = r.getString("password_hash").toLowerCase(Locale.ROOT).getBytes(StandardCharsets.US_ASCII);
                if (!MessageDigest.isEqual(actual, expected)) return null;
                Role role = switch(r.getString("peran")) {
                    case "pemilik" -> Role.PEMILIK;
                    case "admin_gudang" -> Role.GUDANG;
                    case "kasir" -> Role.KASIR;
                    default -> throw new IllegalStateException("Peran pengguna tidak dikenal.");
                };
                User user = new User(r.getInt("id"), r.getString("nama"),r.getString("username"),role);
                DemoStore.INSTANCE.loadFromDatabase(user);
                loggedIn = user;
                return role;
            }
        } catch (SQLException ex) { throw Koneksi.problem(ex); }
    }
    private static String sha256(char[] input) {
        try {
            java.nio.ByteBuffer data = StandardCharsets.UTF_8.encode(java.nio.CharBuffer.wrap(input));
            byte[] bytes = new byte[data.remaining()]; data.get(bytes);
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
            Arrays.fill(bytes, (byte)0);
            return java.util.HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException ex) { throw new IllegalStateException(ex); }
    }
}
