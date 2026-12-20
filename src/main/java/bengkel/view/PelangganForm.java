package bengkel.view;

import bengkel.dao.PelangganDao;
import bengkel.model.Member;
import bengkel.model.Pelanggan;
import bengkel.model.Reguler;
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

public class PelangganForm extends JFrame {
    private final PelangganDao dao = new PelangganDao();

    private final JTextField txtNama = new JTextField(20);
    private final JTextField txtNoHp = new JTextField(20);
    private final JComboBox<String> cmbJenis = new JComboBox<>(new String[] {"REGULER", "MEMBER"});
    private final JTextField txtNoMember = new JTextField(20);
    private final JTextField txtCari = new JTextField(15);

    private final DefaultTableModel model = new DefaultTableModel(
            new String[] {"ID", "Nama", "No HP", "Jenis", "No Member"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable tabel = new JTable(model);

    private List<Pelanggan> daftarTampil = new ArrayList<>();
    private Pelanggan dipilih;

    public PelangganForm() {
        setTitle("Data Pelanggan");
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

        aturNoMember();
        muatData();
        setSize(640, 480);
        setLocationRelativeTo(null);
    }

    private JPanel buatPanelInput() {
        JPanel form = new JPanel(new GridLayout(4, 2, 6, 6));
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("No HP"));
        form.add(txtNoHp);
        form.add(new JLabel("Jenis"));
        form.add(cmbJenis);
        form.add(new JLabel("No member"));
        form.add(txtNoMember);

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
        cmbJenis.addActionListener(e -> aturNoMember());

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
            muatData();
        });

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.add(new JLabel("Cari nama:"));
        panel.add(txtCari);
        panel.add(btnCari);
        panel.add(btnSemua);
        return panel;
    }

    // ---------- aksi tombol ----------

    private void simpan() {
        try {
            dao.simpan(buatDariForm());
            info("Data pelanggan disimpan");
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
            Pelanggan p = buatDariForm();
            p.setId(dipilih.getId());
            dao.ubah(p);
            info("Data pelanggan diubah");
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
                "Hapus pelanggan " + dipilih.getNama() + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.hapus(dipilih);
            info("Data pelanggan dihapus");
            kosongkan();
            muatData();
        } catch (SQLException ex) {
            tampilkanError(ex);
        }
    }

    private void cari() {
        try {
            tampilkan(dao.cari(txtCari.getText().trim()));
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
    private Pelanggan buatDariForm() {
        Pelanggan p;
        if ("MEMBER".equals(cmbJenis.getSelectedItem())) {
            Member m = new Member();
            m.setNoMember(txtNoMember.getText());
            p = m;
        } else {
            p = new Reguler();
        }
        p.setNama(txtNama.getText());
        p.setNoHp(txtNoHp.getText().trim());
        return p;
    }

    private void tampilkan(List<Pelanggan> daftar) {
        daftarTampil = daftar;
        model.setRowCount(0);
        for (Pelanggan p : daftar) {
            model.addRow(new Object[] {
                p.getId(), p.getNama(), p.getNoHp(), p.getJenis(), p.getNoMember()
            });
        }
    }

    private void isiFormDariTabel() {
        int baris = tabel.getSelectedRow();
        if (baris < 0 || baris >= daftarTampil.size()) {
            return;
        }
        dipilih = daftarTampil.get(baris);
        txtNama.setText(dipilih.getNama());
        txtNoHp.setText(dipilih.getNoHp());
        cmbJenis.setSelectedItem(dipilih.getJenis());
        txtNoMember.setText(dipilih.getNoMember() == null ? "" : dipilih.getNoMember());
        aturNoMember();
    }

    private void aturNoMember() {
        boolean member = "MEMBER".equals(cmbJenis.getSelectedItem());
        txtNoMember.setEnabled(member);
        if (!member) {
            txtNoMember.setText("");
        }
    }

    private void kosongkan() {
        dipilih = null;
        txtNama.setText("");
        txtNoHp.setText("");
        txtNoMember.setText("");
        cmbJenis.setSelectedIndex(0);
        tabel.clearSelection();
        aturNoMember();
    }

    private void info(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Validasi", JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanError(SQLException ex) {
        String pesan = ex.getErrorCode() == 1451
                ? "Data tidak dapat dihapus karena sudah dipakai di transaksi servis"
                : ex.getMessage();
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan database", JOptionPane.ERROR_MESSAGE);
    }
}