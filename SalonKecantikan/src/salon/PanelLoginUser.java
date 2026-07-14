package salon;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class PanelLoginUser extends JPanel {

    private JTextField txtEmail;
    private JPasswordField txtPassword;

    public PanelLoginUser() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);

        add(UIStyle.headerBar("MASUK PELANGGAN"), BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setBackground(UIStyle.ABU);

        JPanel kartu = UIStyle.kartu();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setPreferredSize(new Dimension(360, 420));

        // Logo gambar (hair.png) - ukuran disesuaikan dengan lebar kartu login (360px)
        JLabel logo = new JLabel();
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        ImageIcon iconLogo = UIStyle.logoIcon(96);
        if (iconLogo != null) {
            logo.setIcon(iconLogo);
        } else {
            logo.setText("💇");
            logo.setFont(new Font("SansSerif", Font.PLAIN, 48));
        }
        logo.setBorder(BorderFactory.createEmptyBorder(20, 0, 6, 0));

        JLabel namaSalon = new JLabel("SALON KECANTIKAN", SwingConstants.CENTER);
        namaSalon.setFont(new Font("SansSerif", Font.BOLD, 17));
        namaSalon.setForeground(UIStyle.UNGU_TUA);
        namaSalon.setAlignmentX(Component.CENTER_ALIGNMENT);
        namaSalon.setBorder(BorderFactory.createEmptyBorder(0, 0, 24, 0));

        JLabel lblEmail = buatLabel("Email");
        txtEmail = UIStyle.textField();
        txtEmail.setMaximumSize(new Dimension(300, 36));

        JLabel lblPass = buatLabel("Password");
        txtPassword = new JPasswordField();
        txtPassword.setFont(UIStyle.FONT_NORMAL);
        txtPassword.setMaximumSize(new Dimension(300, 36));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIStyle.ABU_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));

        JButton btnLogin = UIStyle.tombolGelap("LOGIN");
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(300, 42));
        btnLogin.addActionListener(e -> login());

        JButton btnDaftar = new JButton("Belum punya akun? Daftar di sini");
        btnDaftar.setBorderPainted(false);
        btnDaftar.setContentAreaFilled(false);
        btnDaftar.setForeground(UIStyle.UNGU);
        btnDaftar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDaftar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDaftar.addActionListener(e -> MainApp.showPanel(MainApp.REGISTER_USER));

        JButton btnAdmin = new JButton("Masuk sebagai Admin »");
        btnAdmin.setBorderPainted(false);
        btnAdmin.setContentAreaFilled(false);
        btnAdmin.setForeground(UIStyle.TEKS_ABU);
        btnAdmin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAdmin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAdmin.addActionListener(e -> MainApp.showPanel(MainApp.LOGIN_ADMIN));

        kartu.add(logo);
        kartu.add(namaSalon);
        kartu.add(lblEmail);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(txtEmail);
        kartu.add(Box.createVerticalStrut(14));
        kartu.add(lblPass);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(txtPassword);
        kartu.add(Box.createVerticalStrut(20));
        kartu.add(btnLogin);
        kartu.add(Box.createVerticalStrut(10));
        kartu.add(btnDaftar);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(btnAdmin);

        tengah.add(kartu);
        add(tengah, BorderLayout.CENTER);
    }

    private JLabel buatLabel(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(UIStyle.FONT_NORMAL);
        l.setForeground(UIStyle.TEKS_ABU);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    private void login() {
        String email = txtEmail.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email dan password wajib diisi.");
            return;
        }

        String sql = "SELECT id, nama, email FROM pelanggan WHERE email = ? AND password = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Session.userId = rs.getInt("id");
                    Session.userNama = rs.getString("nama");
                    Session.userEmail = rs.getString("email");
                    txtEmail.setText("");
                    txtPassword.setText("");
                    MainApp.showPanel(MainApp.DASHBOARD_USER);
                } else {
                    JOptionPane.showMessageDialog(this, "Email atau password salah.",
                            "Login Gagal", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan database: " + e.getMessage());
        }
    }
}
