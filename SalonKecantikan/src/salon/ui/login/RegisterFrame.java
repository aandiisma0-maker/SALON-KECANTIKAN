package salon.ui.login;

import salon.dao.PelangganDAO;
import salon.model.Pelanggan;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegisterFrame extends JFrame {

    private RoundedField fieldNama, fieldEmail, fieldHp;
    private RoundedPasswordField fieldPassword, fieldKonfirmasi;

    public RegisterFrame() {
        setTitle("Salon Kecantikan - Daftar Akun");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 660);
        setMinimumSize(new Dimension(860, 600));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Theme.BG_LIGHT);

        RoundedPanel card = new RoundedPanel();
        card.setBgColor(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(34, 44, 30, 44));
        card.setPreferredSize(new Dimension(420, 560));

        JLabel titleL = new JLabel("DAFTAR AKUN");
        titleL.setFont(Theme.FONT_TITLE);
        titleL.setForeground(Theme.TEXT_DARK);
        titleL.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Bergabung dan mulai booking layanan salon");
        sub.setFont(Theme.FONT_SMALL);
        sub.setForeground(Theme.TEXT_GRAY);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titleL);
        card.add(Box.createVerticalStrut(4));
        card.add(sub);
        card.add(Box.createVerticalStrut(22));

        fieldNama = addField(card, "Nama Lengkap");
        fieldEmail = addField(card, "Email");
        fieldHp = addField(card, "No. HP");

        card.add(label("Password"));
        card.add(Box.createVerticalStrut(6));
        fieldPassword = new RoundedPasswordField(10);
        fieldPassword.setMaximumSize(new Dimension(1000, 42));
        fieldPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldPassword);
        card.add(Box.createVerticalStrut(14));

        card.add(label("Konfirmasi Password"));
        card.add(Box.createVerticalStrut(6));
        fieldKonfirmasi = new RoundedPasswordField(10);
        fieldKonfirmasi.setMaximumSize(new Dimension(1000, 42));
        fieldKonfirmasi.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldKonfirmasi);
        card.add(Box.createVerticalStrut(24));

        RoundedButton btnDaftar = new RoundedButton("DAFTAR SEKARANG", Theme.ACCENT_PINK);
        btnDaftar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDaftar.setMaximumSize(new Dimension(1000, 46));
        btnDaftar.addActionListener(e -> doDaftar());
        card.add(btnDaftar);
        card.add(Box.createVerticalStrut(16));

        JLabel back = new JLabel("Sudah punya akun? Login di sini");
        back.setFont(Theme.FONT_SMALL);
        back.setForeground(Theme.PRIMARY_PURPLE);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.setAlignmentX(Component.CENTER_ALIGNMENT);
        back.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        card.add(back);

        right.add(card);
        add(buildSidePanel(), BorderLayout.WEST);
        add(right, BorderLayout.CENTER);
    }

    private JPanel buildSidePanel() {
        JPanel left = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.ACCENT_PINK, getWidth(), getHeight(), Theme.PRIMARY_PURPLE);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(255, 255, 255, 26));
                g2.fillOval(-70, getHeight() - 120, 220, 220);
                g2.fillOval(getWidth() - 100, -60, 200, 200);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        left.setPreferredSize(new Dimension(360, 0));
        left.setOpaque(false);

        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        JPanel badge = ImageUtil.createLogoBadge(100);
        badge.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel t = new JLabel("Gabung Sekarang");
        t.setFont(new Font(Theme.FONT_FAMILY, Font.BOLD, 24));
        t.setForeground(Color.WHITE);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel s = new JLabel("Nikmati kemudahan booking salon online");
        s.setFont(Theme.FONT_SMALL);
        s.setForeground(new Color(255, 255, 255, 220));
        s.setAlignmentX(Component.CENTER_ALIGNMENT);

        inner.add(Box.createVerticalGlue());
        inner.add(badge);
        inner.add(Box.createVerticalStrut(20));
        inner.add(t);
        inner.add(Box.createVerticalStrut(6));
        inner.add(s);
        inner.add(Box.createVerticalGlue());
        left.add(inner);
        return left;
    }

    private RoundedField addField(JPanel card, String labelText) {
        card.add(label(labelText));
        card.add(Box.createVerticalStrut(6));
        RoundedField field = new RoundedField();
        field.setMaximumSize(new Dimension(1000, 42));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(field);
        card.add(Box.createVerticalStrut(14));
        return field;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_BODY_BOLD);
        l.setForeground(Theme.TEXT_DARK);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private void doDaftar() {
        String nama = fieldNama.getText().trim();
        String email = fieldEmail.getText().trim();
        String hp = fieldHp.getText().trim();
        String pass = new String(fieldPassword.getPassword());
        String konfirmasi = new String(fieldKonfirmasi.getPassword());

        if (nama.isEmpty() || email.isEmpty() || hp.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, "Format email tidak valid.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!pass.equals(konfirmasi)) {
            JOptionPane.showMessageDialog(this, "Konfirmasi password tidak sama.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        PelangganDAO dao = new PelangganDAO();
        if (dao.isEmailTerdaftar(email)) {
            JOptionPane.showMessageDialog(this, "Email sudah terdaftar. Silakan login.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Pelanggan p = new Pelanggan();
        p.setNama(nama);
        p.setEmail(email);
        p.setNoHp(hp);
        p.setPassword(pass);

        if (dao.daftar(p)) {
            JOptionPane.showMessageDialog(this, "Pendaftaran berhasil! Silakan login.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Pendaftaran gagal. Coba lagi.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
