package bengkel;

import bengkel.util.Koneksi;
import java.sql.Connection;

public class TesKoneksi {
    public static void main(String[] args) {
        try (Connection c = Koneksi.getConnection()) {
            System.out.println("Koneksi BERHASIL ke: " + c.getCatalog());
        } catch (Exception e) {
            System.out.println("Koneksi GAGAL: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("Penyebab: " + e.getCause().getMessage());
            }
        }
    }
}