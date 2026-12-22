package bengkel.service;

import bengkel.dao.ServisDao;
import bengkel.model.DetailServis;
import bengkel.model.ItemServis;
import bengkel.model.Pelanggan;
import bengkel.model.Petugas;
import bengkel.model.Servis;
import bengkel.util.Koneksi;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ServisService {
    private final ServisDao dao = new ServisDao();

    // Simpan header + semua detail + kurangi stok dalam SATU transaksi
    public Servis simpan(Pelanggan pelanggan, Petugas petugas, List<DetailServis> details)
            throws SQLException {
        if (pelanggan == null) {
            throw new IllegalArgumentException("Pilih pelanggan terlebih dahulu");
        }
        if (details.isEmpty()) {
            throw new IllegalArgumentException("Tambahkan minimal satu item servis");
        }

        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                Servis s = new Servis(dao.nomorBerikut(c), LocalDate.now(), pelanggan, petugas);
                dao.simpanHeader(c, s);

                for (DetailServis d : details) {
                    s.tambahDetail(d);
                    dao.simpanDetail(c, s.getNo(), d);

                    ItemServis item = d.getItem();
                    // Polimorfis: Jasa false, Sparepart true, tanpa instanceof atau if jenis
                    if (item.isMengurangiStok()
                            && !dao.kurangiStok(c, item.getKode(), d.getJumlah())) {
                        throw new IllegalArgumentException(
                                "Stok " + item.getNama() + " tidak cukup untuk jumlah "
                                + d.getJumlah());
                    }
                }
                c.commit();
                return s;
            } catch (SQLException | RuntimeException e) {
                c.rollback();   // semua perubahan transaksi dibatalkan
                throw e;
            }
        }
    }

    public void selesaikan(String no) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            if (!dao.ubahStatus(c, no, "PROSES", "SELESAI")) {
                throw new IllegalArgumentException(
                        "Hanya servis berstatus PROSES yang dapat diselesaikan");
            }
        }
    }

    // Pembatalan: status menjadi BATAL dan stok sparepart dikembalikan, satu transaksi
    public void batalkan(String no) throws SQLException {
        try (Connection c = Koneksi.getConnection()) {
            c.setAutoCommit(false);
            try {
                if (!dao.ubahStatus(c, no, "PROSES", "BATAL")) {
                    throw new IllegalArgumentException(
                            "Hanya servis berstatus PROSES yang dapat dibatalkan");
                }
                for (DetailServis d : dao.ambilDetail(c, no)) {
                    if (d.getItem().isMengurangiStok()) {
                        dao.tambahStok(c, d.getItem().getKode(), d.getJumlah());
                    }
                }
                c.commit();
            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }
}