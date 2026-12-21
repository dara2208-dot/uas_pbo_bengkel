package bengkel.view;

import bengkel.dao.ItemServisDao;
import bengkel.model.ItemServis;
import bengkel.model.Jasa;
import bengkel.model.Sparepart;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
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
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ItemServisForm extends JFrame {
    private final ItemServisDao dao = new ItemServisDao();

    private final JTextField txtKode = new JTextField(20);
    private final JTextField txtNama = new JTextField(20);
    private final JTextField txtHarga = new JTextField(20);
    private final JTextField txtStok = new JTextField(20);
    private final JComboBox<String> cmbJenis = new JComboBox<>(new String[] {"JASA", "SPAREPART"});
    private final JTextField txtCari = new JTextField(15);
    private final JComboBox<String> cmbFilter =
            new JComboBox<>(new String[] {"SEMUA", "JASA", "SPAREPART"});

    private final DefaultTableModel model = new DefaultTableModel(
            new String[] {"Kode", "Nama", "Harga", "Stok", "Jenis"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable tabel = new JTable(model);

    private List<ItemServis> daftarTampil = new ArrayList<>();
    private ItemServis dipilih;

    public ItemServisForm() {
        setTitle("Data Item Servis");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        add(buatPanelInput(), BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(buatPanelCari(), BorderLayout.SOUTH);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariTabel();
            }
        });

        aturStok();
        muatData();
        setSize(700, 500);
        setLocationRelativeTo(null);
    }

    private JPanel buatPanelInput() {
        JPanel form = new JPanel(new GridLayout(5, 2, 6, 6));
        form.add(new JLabel("Kode"));
        form.add(txtKode);
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Harga"));
        form.add(txtHarga);
        form.add(new JLabel("Stok"));
        form.add(txtStok);
        form.add(new JLabel("Jenis"));
        form.add(cmbJenis);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBaru = new JButton("Baru");
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombol.add(btnSimpan);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBaru);

        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBaru.addActionListener(e -> kosongkan());
        cmbJenis.addActionListener(e -> aturStok());

        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panel.add(form, BorderLayout.CENTER);
        panel.add(tombol, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatPanelCari() {
        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan semua");
        btnCari.addActionListener(e -> cari());
        btnSemua.addActionListener(e -> {
            txtCari.setText("");
            cmbFilter.setSelectedIndex(0);
            muatData();
        });

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(new JLabel("Cari nama/kode:"));
        panel.add(txtCari);
        panel.add(new JLabel("Jenis:"));
        panel.add(cmbFilter);
        panel.add(btnCari);
        panel.add(btnSemua);
        return panel;
    }

    // ---------- aksi tombol ----------

    private void simpan() {
        try {
            ItemServis item = buatDariForm();
            if (dao.kodeSudahAda(item.getKode())) {
                peringatan("Kode " + item.getKode() + " sudah dipakai");
                return;
            }
            dao.simpan(item);
            info("Data item servis disimpan");
            kosongkan();
            muatData();
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void ubah() {
        if (dipilih == null) {
            peringatan("Pilih data di tabel terlebih dahulu");
            return;
        }
        try {
            dao.ubah(buatDariForm());
            info("Data item servis diubah");
            kosongkan();
            muatData();
        } catch (IllegalArgumentException ex) {
            peringatan(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void hapus() {
        if (dipilih == null) {
            peringatan("Pilih data di tabel terlebih dahulu");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Hapus item " + dipilih.getNama() + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.hapus(dipilih);
            info("Data item servis dihapus");
            kosongkan();
            muatData();
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void cari() {
        try {
            String filter = (String) cmbFilter.getSelectedItem();
            String jenis = "SEMUA".equals(filter) ? null : filter;
            tampilkan(dao.cari(txtCari.getText().trim(), jenis));
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void muatData() {
        try {
            tampilkan(dao.cariSemua());
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    // ---------- bantuan ----------

    // Setter di model melempar IllegalArgumentException bila input tidak sah
    private ItemServis buatDariForm() {
        ItemServis i = "SPAREPART".equals(cmbJenis.getSelectedItem()) ? new Sparepart() : new Jasa();
        i.setKode(txtKode.getText());
        i.setNama(txtNama.getText());
        i.setHarga(ambilHarga());
        i.setStok(ambilStok());
        return i;
    }

    private double ambilHarga() {
        String teks = txtHarga.getText().trim();
        if (teks.isEmpty()) {
            throw new IllegalArgumentException("Harga tidak boleh kosong");
        }
        try {
            return Double.parseDouble(teks);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Harga harus berupa angka");
        }
    }

    private int ambilStok() {
        if (!txtStok.isEnabled()) {
            return 0;   // jasa tidak memakai stok
        }
        String teks = txtStok.getText().trim();
        if (teks.isEmpty()) {
            throw new IllegalArgumentException("Stok tidak boleh kosong");
        }
        try {
            return Integer.parseInt(teks);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Stok harus berupa bilangan bulat");
        }
    }

    private void tampilkan(List<ItemServis> daftar) {
        daftarTampil = daftar;
        model.setRowCount(0);
        for (ItemServis i : daftar) {
            model.addRow(new Object[] {
                i.getKode(), i.getNama(), String.format("%,.0f", i.getHarga()),
                i.getStok(), i.getJenis()
            });
        }
    }

    private void isiFormDariTabel() {
        int baris = tabel.getSelectedRow();
        if (baris < 0 || baris >= daftarTampil.size()) {
            return;
        }
        dipilih = daftarTampil.get(baris);
        txtKode.setText(dipilih.getKode());
        txtKode.setEnabled(false);   // kode adalah primary key, tidak boleh diubah
        txtNama.setText(dipilih.getNama());
        txtHarga.setText(String.valueOf((long) dipilih.getHarga()));
        txtStok.setText(String.valueOf(dipilih.getStok()));
        cmbJenis.setSelectedItem(dipilih.getJenis());
        aturStok();
    }

    // Jasa tidak memakai stok, jadi kolom stok dimatikan
    private void aturStok() {
        boolean sparepart = "SPAREPART".equals(cmbJenis.getSelectedItem());
        txtStok.setEnabled(sparepart);
        if (!sparepart) {
            txtStok.setText("0");
        }
    }

    private void kosongkan() {
        dipilih = null;
        txtKode.setText("");
        txtKode.setEnabled(true);
        txtNama.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        cmbJenis.setSelectedIndex(0);
        tabel.clearSelection();
        aturStok();
    }

    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Validasi", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanError(SQLException ex) {
        String pesan;
        if (ex.getErrorCode() == 1451) {
            pesan = "Item tidak dapat dihapus karena sudah dipakai di transaksi servis";
        } else if (ex.getErrorCode() == 1062) {
            pesan = "Kode item sudah dipakai";
        } else {
            pesan = ex.getMessage();
        }
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan database", JOptionPane.ERROR_MESSAGE);
    }
}