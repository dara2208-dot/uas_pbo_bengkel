package bengkel.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Koneksi {
    private Koneksi() { }

    public static Connection getConnection() throws SQLException {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream("db.properties")) {
            p.load(in);
        } catch (IOException e) {
            throw new SQLException("File db.properties tidak ditemukan di folder proyek", e);
        }
        try {
            return DriverManager.getConnection(
                    p.getProperty("db.url"),
                    p.getProperty("db.user"),
                    p.getProperty("db.password", ""));
        } catch (SQLException e) {
            throw new SQLException(
                    "Tidak dapat terhubung ke MySQL. Pastikan MySQL berjalan dan db.properties benar.", e);
        }
    }
}