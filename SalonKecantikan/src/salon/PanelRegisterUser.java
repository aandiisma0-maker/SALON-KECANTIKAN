package salon;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.*;

public class PanelRegisterUser extends JPanel {

    private JTextField txtNama, txtEmail, txtHp;
    private JPasswordField txtPassword;

    public PanelRegisterUser() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);
        add(UIStyle.headerBar("DAFTAR AKUN PELANGGAN"), BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setBackground(UIStyle.ABU);

        JPanel kartu = UIStyle.kartu();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setPreferredSize(new Dimension(380, 460));

        txtNama = fieldDenganLabel(kartu, "Nama Lengkap");
        txtEmail = fieldDenganLabel(kartu, "Email");
        txtHp = fieldDenganLabel(kartu, "No. HP");

        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(UIStyle.FONT_NORMAL);
        lblPass.setForeground(UIStyle.TEKS_ABU);
        lblPass.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPassword = new JPasswordField();
        txtPassword.setMaximumSize(new Dimension(300, 36));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIStyle.ABU_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        kartu.add(lblPass);
        kartu.add(Box.createVerticalStrut(4));
        kartu.add(txtPassword);
        kartu.add(Box.createVerticalStrut(20));

        JButton btnDaftar = UIStyle.tombolGelap("DAFTAR");
        btnDaftar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDaftar.setMaximumSize(new Dimension(300, 42));
        btnDaftar.addActionListener(e -> daftar());

        JButton btnKembali = new JButton("Sudah punya akun? Masuk");
        btnKembali.setBorderPainted(false);
        btnKembali.setContentAreaFilled(false);
        btnKembali.setForeground(UIStyle.UNGU);
        btnKembali.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKembali.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.LOGIN_USER));

        kartu.add(btnDaftar);
        kartu.add(Box.createVerticalStrut(10));
        kartu.add(btnKembali);

        tengah.add(kartu);
        add(tengah, BorderLayout.CENTER);
    }

    private JTextField fieldDenganLabel(JPanel induk, String label) {
        JLabel l = new JLabel(label);
        l.setFont(UIStyle.FONT_NORMAL);
        l.setForeground(UIStyle.TEKS_ABU);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        JTextField t = UIStyle.textField();
        t.setMaximumSize(new Dimension(300, 36));
        induk.add(l);
        induk.add(Box.createVerticalStrut(4));
        induk.add(t);
        induk.add(Box.createVerticalStrut(14));
        return t;
    }

    private void daftar() {
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String hp = txtHp.getText().trim();
        String pass = new String(txtPassword.getPassword());

        if (nama.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama, email, dan password wajib diisi.");
            return;
        }

        String sql = "INSERT INTO pelanggan (nama, email, no_hp, password) VALUES (?, ?, ?, ?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nama);
            ps.setString(2, email);
            ps.setString(3, hp);
            ps.setString(4, pass);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Pendaftaran berhasil, silakan login.");
            txtNama.setText(""); txtEmail.setText(""); txtHp.setText(""); txtPassword.setText("");
            MainApp.showPanel(MainApp.LOGIN_USER);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal mendaftar (email mungkin sudah dipakai): "
                    + e.getMessage());
        }
    }
}
