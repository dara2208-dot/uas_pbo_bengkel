package bengkel.view;

import bengkel.dao.LaporanDao;
import bengkel.dao.ServisDao;
import bengkel.model.DetailServis;
import bengkel.model.Servis;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.print.PrinterException;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class LaporanForm extends JFrame {
    private final ServisDao servisDao = new ServisDao();
    private final LaporanDao laporanDao = new LaporanDao();

    // ----- L1: nota servis -----
    private final JComboBox<String> cmbNomor = new JComboBox<>();
    private final JLabel lblInfoNota = new JLabel(" ");
    private final JLabel lblTotalNota = new JLabel(" ");
    private final DefaultTableModel modelNota = buatModel(
            "No", "Item", "Jenis", "Jumlah", "Harga", "Subtotal");
    private final JTable tabelNota = new JTable(modelNota);
    private Servis notaAktif;

    // ----- L2: rekap per periode -----
    private final JTextField txtAwal =
            new JTextField(LocalDate.now().withDayOfMonth(1).toString(), 10);
    private final JTextField txtAkhir = new JTextField(LocalDate.now().toString(), 10);
    private final JLabel lblRingkas = new JLabel(" ");
    private final DefaultTableModel modelRekap = buatModel(
            "No", "Pelanggan", "Jenis", "Jumlah servis", "Total biaya");
    private final JTable tabelRekap = new JTable(modelRekap);

    public LaporanForm() {
        setTitle("Laporan");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTabbedPane tab = new JTabbedPane();
        tab.addTab("L1 - Nota servis", buatPanelNota());
        tab.addTab("L2 - Rekap per periode", buatPanelRekap());
        add(tab);

        muatNomor();
        setSize(760, 460);
        setLocationRelativeTo(null);
    }

    private static DefaultTableModel buatModel(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
    }

    // ================= L1 =================

    private JPanel buatPanelNota() {
        JButton btnTampil = new JButton("Tampilkan");
        JButton btnCetak = new JButton("Cetak / simpan PDF");
        JButton btnMuat = new JButton("Muat ulang nomor");
        btnTampil.addActionListener(e -> tampilkanNota());
        btnCetak.addActionListener(e -> cetakNota());
        btnMuat.addActionListener(e -> muatNomor());

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Nomor servis:"));
        atas.add(cmbNomor);
        atas.add(btnTampil);
        atas.add(btnCetak);
        atas.add(btnMuat);

        JPanel tengah = new JPanel(new BorderLayout(4, 4));
        tengah.add(lblInfoNota, BorderLayout.NORTH);
        tengah.add(new JScrollPane(tabelNota), BorderLayout.CENTER);
        tengah.add(lblTotalNota, BorderLayout.SOUTH);

        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panel.add(atas, BorderLayout.NORTH);
        panel.add(tengah, BorderLayout.CENTER);
        return panel;
    }

    private void tampilkanNota() {
        String no = (String) cmbNomor.getSelectedItem();
        if (no == null) {
            peringatan("Pilih nomor servis terlebih dahulu");
            return;
        }
        try {
            Servis s = servisDao.cariByNo(no);
            if (s == null) {
                peringatan("Servis " + no + " tidak ditemukan");
                return;
            }
            notaAktif = s;
            modelNota.setRowCount(0);
            int nomor = 1;
            for (DetailServis d : s.getDetails()) {
                modelNota.addRow(new Object[] {
                    nomor++, d.getItem().getNama(), d.getItem().getJenis(), d.getJumlah(),
                    String.format("%,.0f", d.getItem().getHarga()),
                    String.format("%,.0f", d.getSubtotal())
                });
            }
            lblInfoNota.setText(String.format(
                    "No %s | Tanggal %s | Pelanggan: %s (%s) | Petugas: %s | Status: %s",
                    s.getNo(), s.getTanggal(), s.getPelanggan().getNama(),
                    s.getPelanggan().getJenis(), s.getPetugas().getNama(), s.getStatus()));
            lblTotalNota.setText(String.format("Total: %,.0f | Diskon: %.0f%% | Total bayar: %,.0f",
                    s.getTotal(), s.getPelanggan().getDiskon() * 100, s.getTotalBayar()));
        } catch (SQLException ex) {
            error("Kesalahan database", ex.getMessage());
        }
    }

    private void cetakNota() {
        if (notaAktif == null) {
            peringatan("Tampilkan nota terlebih dahulu");
            return;
        }
        try {
            MessageFormat header = new MessageFormat(aman("NOTA SERVIS " + notaAktif.getNo()
                    + " | " + notaAktif.getPelanggan().getNama()
                    + " (" + notaAktif.getPelanggan().getJenis() + ") | " + notaAktif.getTanggal()));
            MessageFormat footer = new MessageFormat(aman(lblTotalNota.getText()));
            tabelNota.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (PrinterException ex) {
            error("Gagal mencetak", ex.getMessage());
        }
    }

    private void muatNomor() {
        try {
            cmbNomor.removeAllItems();
            for (Object[] r : servisDao.ringkasan()) {
                cmbNomor.addItem((String) r[0]);
            }
        } catch (SQLException ex) {
            error("Kesalahan database", ex.getMessage());
        }
    }

    // ================= L2 =================

            private JPanel buatPanelRekap() {
        JButton btnTampil = new JButton("Tampilkan");
        JButton btnCetak = new JButton("Cetak / simpan PDF");
        btnTampil.addActionListener(e -> tampilkanRekap());
        btnCetak.addActionListener(e -> cetakRekap());

        // Baris 1: filter tanggal
        JPanel baris1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        baris1.add(new JLabel("Tanggal awal (yyyy-MM-dd):"));
        baris1.add(txtAwal);
        baris1.add(new JLabel("Tanggal akhir:"));
        baris1.add(txtAkhir);

        // Baris 2: tombol
        JPanel baris2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        baris2.add(btnTampil);
        baris2.add(btnCetak);

        JPanel atas = new JPanel(new GridLayout(2, 1));
        atas.add(baris1);
        atas.add(baris2);

        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        panel.add(atas, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabelRekap), BorderLayout.CENTER);
        panel.add(lblRingkas, BorderLayout.SOUTH);
        return panel;
    }

    private void tampilkanRekap() {
        try {
            muatRekap(ambilPeriode());
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (SQLException ex) {
            error("Kesalahan database", ex.getMessage());
        }
    }

       private void cetakRekap() {
        try {
            LocalDate[] p = ambilPeriode();
            if (!muatRekap(p)) {
                peringatan("Tidak ada data servis pada periode ini");
                return;
            }
            MessageFormat header = new MessageFormat(aman(
                    "REKAP SERVIS PER PELANGGAN | " + p[0] + " s.d. " + p[1]));
            MessageFormat footer = new MessageFormat(aman(lblRingkas.getText()));
            tabelRekap.print(JTable.PrintMode.FIT_WIDTH, header, footer);
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (SQLException ex) {
            error("Kesalahan database", ex.getMessage());
        } catch (PrinterException ex) {
            error("Gagal mencetak", ex.getMessage());
        }
    }

    // Mengisi tabel L2. Mengembalikan false bila tidak ada data pada periode itu
    private boolean muatRekap(LocalDate[] p) throws SQLException {
        List<Object[]> data = laporanDao.rekapPerPelanggan(p[0], p[1]);
        modelRekap.setRowCount(0);
        double total = 0;
        int nomor = 1;
        for (Object[] r : data) {
            modelRekap.addRow(new Object[] {
                nomor++, r[0], r[1], r[2], String.format("%,.0f", (Double) r[3])
            });
            total += (Double) r[3];
        }
        lblRingkas.setText(String.format("%d pelanggan | Total biaya: %,.0f (sebelum diskon)",
                data.size(), total));
        return !data.isEmpty();
    }

    private LocalDate[] ambilPeriode() {
        try {
            LocalDate awal = LocalDate.parse(txtAwal.getText().trim());
            LocalDate akhir = LocalDate.parse(txtAkhir.getText().trim());
            if (akhir.isBefore(awal)) {
                throw new IllegalArgumentException("Tanggal akhir tidak boleh sebelum tanggal awal");
            }
            return new LocalDate[] {awal, akhir};
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Format tanggal harus yyyy-MM-dd, contoh 2026-12-01");
        }
    }

    // ================= bantuan =================

    // MessageFormat memperlakukan tanda kutip tunggal dan kurung kurawal sebagai kode khusus
    private static String aman(String teks) {
        return teks.replace("'", "''").replace("{", "'{'");
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Validasi", JOptionPane.WARNING_MESSAGE);
    }

    private void error(String judul, String pesan) {
        JOptionPane.showMessageDialog(this, pesan, judul, JOptionPane.ERROR_MESSAGE);
    }
}