package bengkel.dao;

import bengkel.model.DetailServis;
import bengkel.model.ItemServis;
import bengkel.model.Servis;
import bengkel.model.Pelanggan;
import bengkel.model.Petugas;
import bengkel.util.Koneksi;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServisDao {

    // Semua method yang menerima Connection dipakai di dalam satu transaksi
    // yang dikendalikan oleh ServisService.

    public String nomorBerikut(Connection c) throws SQLException {
        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(`no`, 5) AS UNSIGNED)), 0) + 1 FROM servis";
        try (PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return String.format("SRV-%03d", rs.getInt(1));
        }
    }

    public void simpanHeader(Connection c, Servis s) throws SQLException {
        String sql = "INSERT INTO servis (`no`, tanggal, status, id_pelanggan, id_petugas) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getNo());
            ps.setDate(2, Date.valueOf(s.getTanggal()));
            ps.setString(3, s.getStatus());
            ps.setInt(4, s.getPelanggan().getId());
            ps.setInt(5, s.getPetugas().getId());
            ps.executeUpdate();
        }
    }

    public void simpanDetail(Connection c, String noServis, DetailServis d) throws SQLException {
        String sql = "INSERT INTO detail_servis (no_servis, kode_item, jumlah, subtotal) "
                   + "VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, noServis);
            ps.setString(2, d.getItem().getKode());
            ps.setInt(3, d.getJumlah());
            ps.setDouble(4, d.getSubtotal());
            ps.executeUpdate();
        }
    }

    // Mengembalikan false bila stok tidak cukup (tidak ada baris yang berubah)
    public boolean kurangiStok(Connection c, String kode, int jumlah) throws SQLException {
        String sql = "UPDATE item_servis SET stok = stok - ? WHERE kode = ? AND stok >= ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setString(2, kode);
            ps.setInt(3, jumlah);
            return ps.executeUpdate() > 0;
        }
    }

    public void tambahStok(Connection c, String kode, int jumlah) throws SQLException {
        String sql = "UPDATE item_servis SET stok = stok + ? WHERE kode = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setString(2, kode);
            ps.executeUpdate();
        }
    }

    // Mengubah status hanya bila status saat ini sesuai. Mengembalikan false bila tidak cocok.
    public boolean ubahStatus(Connection c, String no, String dari, String ke) throws SQLException {
        String sql = "UPDATE servis SET status = ? WHERE `no` = ? AND status = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, ke);
            ps.setString(2, no);
            ps.setString(3, dari);
            return ps.executeUpdate() > 0;
        }
    }

    // Detail beserta item (Jasa atau Sparepart) untuk satu servis
    public List<DetailServis> ambilDetail(Connection c, String no) throws SQLException {
        String sql = "SELECT i.kode, i.nama, i.harga, i.stok, i.jenis, d.jumlah "
                   + "FROM detail_servis d JOIN item_servis i ON i.kode = d.kode_item "
                   + "WHERE d.no_servis = ?";
        List<DetailServis> hasil = new ArrayList<>();
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, no);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ItemServis item = ItemServisDao.petakan(rs);
                    hasil.add(new DetailServis(item, rs.getInt("jumlah")));
                }
            }
        }
        return hasil;
    }

    // Ringkasan untuk tabel daftar servis: no, tanggal, pelanggan, status, total
    public List<Object[]> ringkasan() throws SQLException {
        String sql = "SELECT s.`no`, s.tanggal, p.nama, s.status, SUM(d.subtotal) "
                   + "FROM servis s "
                   + "JOIN pelanggan p ON p.id = s.id_pelanggan "
                   + "JOIN detail_servis d ON d.no_servis = s.`no` "
                   + "GROUP BY s.`no`, s.tanggal, p.nama, s.status "
                   + "ORDER BY s.`no` DESC";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection c = bengkel.util.Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Object[] {
                    rs.getString(1), rs.getDate(2).toString(),
                    rs.getString(3), rs.getString(4), rs.getDouble(5)
                });
            }
        }
        return hasil;
    }

        // Satu servis lengkap: pelanggan, petugas, dan semua detail (untuk nota)
    public Servis cariByNo(String no) throws SQLException {
        String sql = "SELECT s.`no`, s.tanggal, s.status, "
                   + "p.id, p.nama, p.no_hp, p.jenis, p.no_member, "
                   + "t.id AS id_petugas, t.nama AS nama_petugas "
                   + "FROM servis s "
                   + "JOIN pelanggan p ON p.id = s.id_pelanggan "
                   + "JOIN petugas t ON t.id = s.id_petugas "
                   + "WHERE s.`no` = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, no);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Pelanggan pelanggan = PelangganDao.petakan(rs);
                Petugas petugas = new Petugas();
                petugas.setId(rs.getInt("id_petugas"));
                petugas.setNama(rs.getString("nama_petugas"));

                Servis s = new Servis(rs.getString("no"), rs.getDate("tanggal").toLocalDate(),
                        pelanggan, petugas);
                s.setStatus(rs.getString("status"));
                for (DetailServis d : ambilDetail(c, no)) {
                    s.tambahDetail(d);
                }
                return s;
            }
        }
    }
}