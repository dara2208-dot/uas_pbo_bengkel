package bengkel.dao;

import bengkel.util.Koneksi;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LaporanDao {

    // L2: JOIN 3 tabel (servis, pelanggan, detail_servis) + COUNT, SUM, GROUP BY
    // Servis berstatus BATAL tidak dihitung
    public List<Object[]> rekapPerPelanggan(LocalDate awal, LocalDate akhir) throws SQLException {
        String sql = "SELECT p.nama, p.jenis, "
                   + "COUNT(DISTINCT s.`no`) AS jumlah_servis, "
                   + "SUM(d.subtotal) AS total_biaya "
                   + "FROM servis s "
                   + "JOIN pelanggan p ON p.id = s.id_pelanggan "
                   + "JOIN detail_servis d ON d.no_servis = s.`no` "
                   + "WHERE s.tanggal BETWEEN ? AND ? AND s.status <> 'BATAL' "
                   + "GROUP BY p.id, p.nama, p.jenis "
                   + "ORDER BY total_biaya DESC";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(awal));
            ps.setDate(2, Date.valueOf(akhir));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Object[] {
                        rs.getString("nama"), rs.getString("jenis"),
                        rs.getInt("jumlah_servis"), rs.getDouble("total_biaya")
                    });
                }
            }
        }
        return hasil;
    }
}