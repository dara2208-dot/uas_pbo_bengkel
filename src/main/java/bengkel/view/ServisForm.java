package bengkel.view;

import bengkel.dao.ItemServisDao;
import bengkel.dao.PelangganDao;
import bengkel.dao.ServisDao;
import bengkel.model.DetailServis;
import bengkel.model.ItemServis;
import bengkel.model.Pelanggan;
import bengkel.model.Petugas;
import bengkel.model.Servis;
import bengkel.service.ServisService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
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

public class ServisForm extends JFrame {
    private final PelangganDao pelangganDao = new PelangganDao();
    private final ItemServisDao itemDao = new ItemServisDao();
    private final ServisDao servisDao = new ServisDao();
    private final ServisService service = new ServisService();
    private final Petugas petugas;

    private final JComboBox<Pelanggan> cmbPelanggan = new JComboBox<>();
    private final JComboBox<ItemServis> cmbItem = new JComboBox<>();
    private final JTextField txtJumlah = new JTextField("1", 5);
    private final JLabel lblTotal = new JLabel();

    private final List<DetailServis> details = new ArrayList<>();
    private final DefaultTableModel modelDetail = buatModel(
            "Kode", "Nama", "Jenis", "Jumlah", "Subtotal");
    private final JTable tabelDetail = new JTable(modelDetail);

    private final DefaultTableModel modelDaftar = buatModel(
            "No", "Tanggal", "Pelanggan", "Status", "Total");
    private final JTable tabelDaftar = new JTable(modelDaftar);

    public ServisForm(Petugas petugas) {
        this.petugas = petugas;
        setTitle("Transaksi Servis");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JTabbedPane tab = new JTabbedPane();
        tab.addTab("Servis baru", buatPanelBaru());
        tab.addTab("Daftar servis", buatPanelDaftar());
        add(tab);

        muatPelanggan();
        muatItem();
        muatDaftar();
        cmbPelanggan.addActionListener(e -> perbaruiRingkasan());
        perbaruiRingkasan();

        setSize(760, 520);
        setLocationRelativeTo(null);
    }

    private static DefaultTableModel buatModel(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
    }

    // ---------- tab servis baru ----------

    private JPanel buatPanelBaru() {
        JPanel input = new JPanel(new GridLayout(3, 2, 6, 6));
        input.add(new JLabel("Pelanggan"));
        input.add(cmbPelanggan);
        input.add(new JLabel("Item servis"));
        input.add(cmbItem);
        input.add(new JLabel("Jumlah"));
        input.add(txtJumlah);

        JButton btnTambah = new JButton("Tambah item");
        JButton btnHapusBaris = new JButton("Hapus baris");
        btnTambah.addActionListener(e -> tambahItem());
        btnHapusBaris.addActionListener(e -> hapusBaris());
        JPanel tombolDetail = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombolDetail.add(btnTambah);
        tombolDetail.add(btnHapusBaris);

        JPanel atas = new JPanel(new BorderLayout(6, 6));
        atas.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        atas.add(input, BorderLayout.CENTER);
        atas.add(tombolDetail, BorderLayout.SOUTH);

        JButton btnSimpan = new JButton("Simpan servis");
        JButton btnReset = new JButton("Reset");
        btnSimpan.addActionListener(e -> simpanServis());
        btnReset.addActionListener(e -> reset());
        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bawah.add(lblTotal);
        bawah.add(btnSimpan);
        bawah.add(btnReset);

        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.add(atas, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabelDetail), BorderLayout.CENTER);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void tambahItem() {
        ItemServis item = (ItemServis) cmbItem.getSelectedItem();
        if (item == null) {
            peringatan("Pilih item servis terlebih dahulu");
            return;
        }
        try {
            int jumlah = Integer.parseInt(txtJumlah.getText().trim());
            DetailServis baru = new DetailServis(item, jumlah);   // menolak jumlah <= 0

            // Item yang sama digabung, bukan dibuat baris baru
            for (DetailServis d : details) {
                if (d.getItem().getKode().equals(item.getKode())) {
                    d.setJumlah(d.getJumlah() + jumlah);
                    tampilkanDetail();
                    return;
                }
            }
            details.add(baru);
            tampilkanDetail();
            txtJumlah.setText("1");
        } catch (NumberFormatException ex) {
            peringatan("Jumlah harus berupa bilangan bulat");
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        }
    }

    private void hapusBaris() {
        int baris = tabelDetail.getSelectedRow();
        if (baris < 0) {
            peringatan("Pilih baris item di tabel terlebih dahulu");
            return;
        }
        details.remove(baris);
        tampilkanDetail();
    }

    private void simpanServis() {
        try {
            Servis s = service.simpan((Pelanggan) cmbPelanggan.getSelectedItem(),
                    petugas, new ArrayList<>(details));
            info(String.format("Servis %s disimpan.%nTotal bayar: Rp %,.0f",
                    s.getNo(), s.getTotalBayar()));
            reset();
            muatItem();      // stok di combo diperbarui
            muatDaftar();
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void reset() {
        details.clear();
        txtJumlah.setText("1");
        tampilkanDetail();
    }

    private void tampilkanDetail() {
        modelDetail.setRowCount(0);
        for (DetailServis d : details) {
            modelDetail.addRow(new Object[] {
                d.getItem().getKode(), d.getItem().getNama(), d.getItem().getJenis(),
                d.getJumlah(), String.format("%,.0f", d.getSubtotal())
            });
        }
        perbaruiRingkasan();
    }

    // Memakai Servis sementara, sehingga total dan diskon dihitung oleh model (polimorfis)
    private void perbaruiRingkasan() {
        Pelanggan p = (Pelanggan) cmbPelanggan.getSelectedItem();
        if (p == null) {
            lblTotal.setText("Total: 0   ");
            return;
        }
        Servis sementara = new Servis("-", LocalDate.now(), p, petugas);
        for (DetailServis d : details) {
            sementara.tambahDetail(d);
        }
        lblTotal.setText(String.format("Total: %,.0f | Diskon: %.0f%% | Total bayar: %,.0f   ",
                sementara.getTotal(), p.getDiskon() * 100, sementara.getTotalBayar()));
    }

    // ---------- tab daftar servis ----------

    private JPanel buatPanelDaftar() {
        JButton btnSelesai = new JButton("Tandai selesai");
        JButton btnBatal = new JButton("Batalkan servis");
        JButton btnMuat = new JButton("Muat ulang");
        btnSelesai.addActionListener(e -> selesaikan());
        btnBatal.addActionListener(e -> batalkan());
        btnMuat.addActionListener(e -> muatDaftar());

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombol.add(btnSelesai);
        tombol.add(btnBatal);
        tombol.add(btnMuat);

        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(tabelDaftar), BorderLayout.CENTER);
        panel.add(tombol, BorderLayout.SOUTH);
        return panel;
    }

    private void selesaikan() {
        String no = nomorTerpilih();
        if (no == null) {
            return;
        }
        try {
            service.selesaikan(no);
            info("Servis " + no + " ditandai selesai");
            muatDaftar();
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void batalkan() {
        String no = nomorTerpilih();
        if (no == null) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Batalkan servis " + no + "? Stok sparepart akan dikembalikan.",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            service.batalkan(no);
            info("Servis " + no + " dibatalkan dan stok dikembalikan");
            muatDaftar();
            muatItem();
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private String nomorTerpilih() {
        int baris = tabelDaftar.getSelectedRow();
        if (baris < 0) {
            peringatan("Pilih servis di tabel terlebih dahulu");
            return null;
        }
        return (String) modelDaftar.getValueAt(baris, 0);
    }

    // ---------- memuat data ----------

    private void muatPelanggan() {
        try {
            cmbPelanggan.removeAllItems();
            for (Pelanggan p : pelangganDao.cariSemua()) {
                cmbPelanggan.addItem(p);
            }
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void muatItem() {
        try {
            cmbItem.removeAllItems();
            for (ItemServis i : itemDao.cariSemua()) {
                cmbItem.addItem(i);
            }
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void muatDaftar() {
        try {
            modelDaftar.setRowCount(0);
            for (Object[] r : servisDao.ringkasan()) {
                modelDaftar.addRow(new Object[] {
                    r[0], r[1], r[2], r[3], String.format("%,.0f", (Double) r[4])
                });
            }
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    // ---------- pesan ----------

    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Validasi", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanError(SQLException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(),
                "Kesalahan database", JOptionPane.ERROR_MESSAGE);
    }
}