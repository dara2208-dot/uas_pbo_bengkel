package bengkel.view;

import bengkel.dao.PetugasDao;
import bengkel.model.Petugas;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PetugasForm extends JFrame {
    private final PetugasDao dao = new PetugasDao();
    private final Petugas aktif;   // petugas yang sedang login

    private final JTextField txtUsername = new JTextField(20);
    private final JTextField txtNama = new JTextField(20);
    private final JPasswordField txtPassword = new JPasswordField(20);
    private final JTextField txtCari = new JTextField(15);

    private final DefaultTableModel model = new DefaultTableModel(
            new String[] {"ID", "Username", "Nama"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable tabel = new JTable(model);

    private List<Petugas> daftarTampil = new ArrayList<>();
    private Petugas dipilih;

    public PetugasForm(Petugas aktif) {
        this.aktif = aktif;
        setTitle("Data Petugas");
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

        muatData();
        setSize(620, 440);
        setLocationRelativeTo(null);
    }

    private JPanel buatPanelInput() {
        JPanel form = new JPanel(new GridLayout(3, 2, 6, 6));
        form.add(new JLabel("Username"));
        form.add(txtUsername);
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Password (kosongkan bila tidak diubah)"));
        form.add(txtPassword);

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
        panel.add(new JLabel("Cari username/nama:"));
        panel.add(txtCari);
        panel.add(btnCari);
        panel.add(btnSemua);
        return panel;
    }

    // ---------- aksi tombol ----------

    private void simpan() {
        try {
            Petugas p = buatDariForm(null);
            if (dao.usernameSudahAda(p.getUsername(), 0)) {
                peringatan("Username " + p.getUsername() + " sudah dipakai");
                return;
            }
            dao.simpan(p);
            info("Data petugas disimpan");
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
            Petugas p = buatDariForm(dipilih.getPassword());
            p.setId(dipilih.getId());
            if (dao.usernameSudahAda(p.getUsername(), p.getId())) {
                peringatan("Username " + p.getUsername() + " sudah dipakai");
                return;
            }
            dao.ubah(p);
            info("Data petugas diubah");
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
        if (dipilih.getId() == aktif.getId()) {
            peringatan("Akun yang sedang dipakai login tidak dapat dihapus");
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Hapus petugas " + dipilih.getNama() + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.hapus(dipilih);
            info("Data petugas dihapus");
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

    // Setter model melempar IllegalArgumentException bila input tidak sah.
    // passwordLama dipakai bila kolom password dikosongkan saat mengubah data.
    private Petugas buatDariForm(String passwordLama) {
        Petugas p = new Petugas();
        p.setUsername(txtUsername.getText());
        p.setNama(txtNama.getText());
        String baru = new String(txtPassword.getPassword());
        p.setPassword(baru.isEmpty() && passwordLama != null ? passwordLama : baru);
        return p;
    }

    private void tampilkan(List<Petugas> daftar) {
        daftarTampil = daftar;
        model.setRowCount(0);
        for (Petugas p : daftar) {
            model.addRow(new Object[] {p.getId(), p.getUsername(), p.getNama()});
        }
    }

    private void isiFormDariTabel() {
        int baris = tabel.getSelectedRow();
        if (baris < 0 || baris >= daftarTampil.size()) {
            return;
        }
        dipilih = daftarTampil.get(baris);
        txtUsername.setText(dipilih.getUsername());
        txtNama.setText(dipilih.getNama());
        txtPassword.setText("");
    }

    private void kosongkan() {
        dipilih = null;
        txtUsername.setText("");
        txtNama.setText("");
        txtPassword.setText("");
        tabel.clearSelection();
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
            pesan = "Petugas tidak dapat dihapus karena sudah mencatat transaksi servis";
        } else if (ex.getErrorCode() == 1062) {
            pesan = "Username sudah dipakai";
        } else {
            pesan = ex.getMessage();
        }
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan database", JOptionPane.ERROR_MESSAGE);
    }
}