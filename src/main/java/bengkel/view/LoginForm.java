package bengkel.view;

import bengkel.dao.PetugasDao;
import bengkel.model.Petugas;
import java.awt.GridLayout;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginForm extends JFrame {
    private final JTextField txtUsername = new JTextField(15);
    private final JPasswordField txtPassword = new JPasswordField(15);
    private final PetugasDao petugasDao = new PetugasDao();

    public LoginForm() {
        setTitle("Login - SIBengkel");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton btnLogin = new JButton("Login");
        JButton btnKeluar = new JButton("Keluar");

        JPanel panel = new JPanel(new GridLayout(3, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        panel.add(new JLabel("Username"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password"));
        panel.add(txtPassword);
        panel.add(btnLogin);
        panel.add(btnKeluar);

        btnLogin.addActionListener(e -> login());
        btnKeluar.addActionListener(e -> System.exit(0));
        getRootPane().setDefaultButton(btnLogin);

        add(panel);
        pack();
        setLocationRelativeTo(null);
    }

    private void login() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());
        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi",
                    "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Petugas petugas = petugasDao.login(user, pass);
            if (petugas == null) {
                JOptionPane.showMessageDialog(this, "Username atau password salah",
                        "Login gagal", JOptionPane.ERROR_MESSAGE);
                return;
            }
            new MenuUtamaForm(petugas).setVisible(true);
            dispose();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Kesalahan database", JOptionPane.ERROR_MESSAGE);
        }
    }
}