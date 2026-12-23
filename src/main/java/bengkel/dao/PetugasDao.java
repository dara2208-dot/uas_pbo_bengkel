package bengkel.dao;

import bengkel.model.Petugas;
import bengkel.util.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PetugasDao implements Dao<Petugas> {

    // Mengembalikan Petugas bila cocok, null bila username atau password salah
    public Petugas login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, password, nama FROM petugas WHERE username = ? AND password = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return petakan(rs);
                }
            }
        }
        return null;
    }

    @Override
    public void simpan(Petugas p) throws SQLException {
        String sql = "INSERT INTO petugas (username, password, nama) VALUES (?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getUsername());
            ps.setString(2, p.getPassword());
            ps.setString(3, p.getNama());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Petugas p) throws SQLException {
        String sql = "UPDATE petugas SET username = ?, password = ?, nama = ? WHERE id = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getUsername());
            ps.setString(2, p.getPassword());
            ps.setString(3, p.getNama());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(Petugas p) throws SQLException {
        String sql = "DELETE FROM petugas WHERE id = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Petugas> cariSemua() throws SQLException {
        return cari("");
    }

    public List<Petugas> cari(String kata) throws SQLException {
        String sql = "SELECT id, username, password, nama FROM petugas "
                   + "WHERE username LIKE ? OR nama LIKE ? ORDER BY id";
        List<Petugas> hasil = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            ps.setString(2, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(petakan(rs));
                }
            }
        }
        return hasil;
    }

    // Untuk menolak username kembar. kecualiId = id petugas yang sedang diubah (0 bila baru)
    public boolean usernameSudahAda(String username, int kecualiId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM petugas WHERE username = ? AND id <> ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setInt(2, kecualiId);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    private Petugas petakan(ResultSet rs) throws SQLException {
        return new Petugas(rs.getInt("id"), rs.getString("username"),
                rs.getString("password"), rs.getString("nama"));
    }
}