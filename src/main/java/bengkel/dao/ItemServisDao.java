package bengkel.dao;

import bengkel.model.ItemServis;
import bengkel.model.Jasa;
import bengkel.model.Sparepart;
import bengkel.util.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemServisDao implements Dao<ItemServis> {

    @Override
    public void simpan(ItemServis i) throws SQLException {
        String sql = "INSERT INTO item_servis (kode, nama, harga, stok, jenis) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getKode());
            ps.setString(2, i.getNama());
            ps.setDouble(3, i.getHarga());
            ps.setInt(4, i.getStok());
            ps.setString(5, i.getJenis());
            ps.executeUpdate();
        }
    }

    @Override
    public void ubah(ItemServis i) throws SQLException {
        String sql = "UPDATE item_servis SET nama = ?, harga = ?, stok = ?, jenis = ? WHERE kode = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getNama());
            ps.setDouble(2, i.getHarga());
            ps.setInt(3, i.getStok());
            ps.setString(4, i.getJenis());
            ps.setString(5, i.getKode());
            ps.executeUpdate();
        }
    }

    @Override
    public void hapus(ItemServis i) throws SQLException {
        String sql = "DELETE FROM item_servis WHERE kode = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, i.getKode());
            ps.executeUpdate();
        }
    }

    @Override
    public List<ItemServis> cariSemua() throws SQLException {
        return cari("");
    }

    // Overloading: cari(String) dan cari(String, String)
    public List<ItemServis> cari(String kata) throws SQLException {
        return cari(kata, null);
    }

    public List<ItemServis> cari(String kata, String jenis) throws SQLException {
        String sql = "SELECT kode, nama, harga, stok, jenis FROM item_servis "
                   + "WHERE (kode LIKE ? OR nama LIKE ?)";
        if (jenis != null) {
            sql += " AND jenis = ?";
        }
        sql += " ORDER BY kode";

        List<ItemServis> hasil = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            ps.setString(2, "%" + kata + "%");
            if (jenis != null) {
                ps.setString(3, jenis);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(petakan(rs));
                }
            }
        }
        return hasil;
    }

    // Dipakai form untuk menolak kode duplikat
    public boolean kodeSudahAda(String kode) throws SQLException {
        String sql = "SELECT COUNT(*) FROM item_servis WHERE kode = ?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    // Mengubah satu baris tabel menjadi objek Jasa atau Sparepart
    private ItemServis petakan(ResultSet rs) throws SQLException {
        ItemServis i = "SPAREPART".equals(rs.getString("jenis")) ? new Sparepart() : new Jasa();
        i.setKode(rs.getString("kode"));
        i.setNama(rs.getString("nama"));
        i.setHarga(rs.getDouble("harga"));
        i.setStok(rs.getInt("stok"));
        return i;
    }
}