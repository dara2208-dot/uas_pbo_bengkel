package bengkel.dao;

import bengkel.model.Member;
import bengkel.model.Pelanggan;
import bengkel.model.Reguler;
import bengkel.util.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PelangganDao implements Dao<Pelanggan> {

    @Override
    public void simpan(Pelanggan p) throws SQLException {
        String sql = "INSERT INTO pelanggan (nama, no_hp, jenis, no_member) VALUES (?, ?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoHp());
            ps.setString(3, p.getJenis());
            ps.setString(4, p.getNoMember());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(Pelanggan p) throws SQLException {
        String sql = "UPDATE pelanggan SET nama = ?, no_hp = ?, jenis = ?, no_member = ? WHERE id = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoHp());
            ps.setString(3, p.getJenis());
            ps.setString(4, p.getNoMember());
            ps.setInt(5, p.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(Pelanggan p) throws SQLException {
        String sql = "DELETE FROM pelanggan WHERE id = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Pelanggan> cariSemua() throws SQLException {
        return cari("");
    }

    // Overloading: cari(String) dan cari(String, String)
    public List<Pelanggan> cari(String kata) throws SQLException {
        return cari(kata, null);
    }

    public List<Pelanggan> cari(String kata, String jenis) throws SQLException {
        String sql = "SELECT id, nama, no_hp, jenis, no_member FROM pelanggan WHERE nama LIKE ?";
        if (jenis != null) {
            sql += " AND jenis = ?";
        }
        sql += " ORDER BY id";

        List<Pelanggan> hasil = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            if (jenis != null) {
                ps.setString(2, jenis);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(petakan(rs));
                }
            }
        }
        return hasil;
    }

    // Mengubah satu baris tabel menjadi objek Reguler atau Member
    private Pelanggan petakan(ResultSet rs) throws SQLException {
        Pelanggan p;
        if ("MEMBER".equals(rs.getString("jenis"))) {
            Member m = new Member();
            m.setNoMember(rs.getString("no_member"));
            p = m;
        } else {
            p = new Reguler();
        }
        p.setId(rs.getInt("id"));
        p.setNama(rs.getString("nama"));
        p.setNoHp(rs.getString("no_hp"));
        return p;
    }
}