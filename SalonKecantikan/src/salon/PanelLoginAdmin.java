package salon;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class PanelLoginAdmin extends JPanel {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public PanelLoginAdmin() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);
        add(UIStyle.headerBar("LOGIN ADMIN"), BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setBackground(UIStyle.ABU);

        JPanel kartu = UIStyle.kartu();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setPreferredSize(new Dimension(360, 400));

        // Logo gambar (hair.png) - dibuat sedikit lebih kecil dibanding login pelanggan
        JLabel logo = new JLabel();
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        ImageIcon iconLogo = UIStyle.logoIcon(72);
        if (iconLogo != null) {
            logo.setIcon(iconLogo);
        } else {
            logo.setText("🛠");
            logo.setFont(new Font("SansSerif", Font.PLAIN, 40));
        }
        logo.setBorder(BorderFactory.createEmptyBorder(16, 0, 6, 0));

        JLabel namaPanel = new JLabel("PANEL ADMIN SALON", SwingConstants.CENTER);
        namaPanel.setFont(new Font("SansSerif", Font.BOLD, 16));
        namaPanel.setForeground(UIStyle.UNGU_TUA);
        namaPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        namaPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 22, 0));

        JLabel lblUser = labelKecil("Username");
        txtUsername = UIStyle.textField();
        txtUsername.setMaximumSize(new Dimension(300, 36));

        JLabel lblPass = labelKecil("Password");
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

        JButton btnKembali = new JButton("‹ Kembali ke login pelanggan");
        btnKembali.setBorderPainted(false);
        btnKembali.setContentAreaFilled(false);
        btnKembali.setForeground(UIStyle.TEKS_ABU);
        btnKembali.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKembali.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.LOGIN_USER));

        kartu.add(logo);
        kartu.add(namaPanel);
        kartu.add(lblUser);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(txtUsername);
        kartu.add(Box.createVerticalStrut(14));
        kartu.add(lblPass);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(txtPassword);
        kartu.add(Box.createVerticalStrut(20));
        kartu.add(btnLogin);
        kartu.add(Box.createVerticalStrut(10));
        kartu.add(btnKembali);

        tengah.add(kartu);
        add(tengah, BorderLayout.CENTER);
    }

    private JLabel labelKecil(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(UIStyle.FONT_NORMAL);
        l.setForeground(UIStyle.TEKS_ABU);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    private void login() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.");
            return;
        }

        String sql = "SELECT nama FROM admin WHERE username = ? AND password = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Session.adminLogin = true;
                    Session.adminNama = rs.getString("nama");
                    txtUsername.setText("");
                    txtPassword.setText("");
                    MainApp.showPanel(MainApp.DASHBOARD_ADMIN);
                } else {
                    JOptionPane.showMessageDialog(this, "Username atau password salah.",
                            "Login Gagal", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan database: " + e.getMessage());
        }
    }
}
