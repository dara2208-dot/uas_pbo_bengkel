package bengkel.view;

import bengkel.model.Petugas;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MenuUtamaForm extends JFrame {

    public MenuUtamaForm(Petugas petugas) {
        setTitle("Menu Utama - SIBengkel");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel lblSapa = new JLabel("Selamat datang, " + petugas.getNama(), SwingConstants.CENTER);
        lblSapa.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JButton btnPelanggan = new JButton("Data pelanggan");
        JButton btnItem = new JButton("Data item servis");
        JButton btnServis = new JButton("Transaksi servis");
        JButton btnLaporan = new JButton("Laporan");
        JButton btnLogout = new JButton("Logout");

        JPanel menu = new JPanel(new GridLayout(2, 2, 10, 10));
        menu.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        menu.add(btnPelanggan);
        menu.add(btnItem);
        menu.add(btnServis);
        menu.add(btnLaporan);

        btnPelanggan.addActionListener(e -> new PelangganForm().setVisible(true));
        btnItem.addActionListener(e -> new ItemServisForm().setVisible(true));
        btnServis.addActionListener(e -> new ServisForm(petugas).setVisible(true));
        btnLaporan.addActionListener(e -> belumTersedia());
        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        add(lblSapa, BorderLayout.NORTH);
        add(menu, BorderLayout.CENTER);
        add(btnLogout, BorderLayout.SOUTH);
        setSize(420, 260);
        setLocationRelativeTo(null);
    }

    private void belumTersedia() {
        JOptionPane.showMessageDialog(this, "Fitur ini dibuat di hari berikutnya");
    }
}