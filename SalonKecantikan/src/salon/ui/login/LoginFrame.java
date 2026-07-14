package salon.ui.login;

import salon.dao.PelangganDAO;
import salon.model.Pelanggan;
import salon.ui.customer.CustomerDashboardFrame;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginFrame extends JFrame {

    private RoundedField fieldEmail;
    private RoundedPasswordField fieldPassword;

    public LoginFrame() {
        setTitle("Salon Kecantikan - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 620);
        setMinimumSize(new Dimension(860, 560));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildLeftPanel(), BorderLayout.WEST);
        add(buildRightPanel(), BorderLayout.CENTER);
    }

    private JPanel buildLeftPanel() {
        JPanel left = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.PRIMARY_PURPLE, getWidth(), getHeight(), Theme.ACCENT_PINK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // dekorasi lingkaran transparan
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillOval(-60, -60, 220, 220);
                g2.fillOval(getWidth() - 140, getHeight() - 160, 240, 240);
                g2.setColor(new Color(255, 255, 255, 18));
                g2.fillOval(getWidth() / 2 - 40, getHeight() / 2 + 60, 160, 160);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        left.setPreferredSize(new Dimension(380, 0));
        left.setOpaque(false);

        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));

        JPanel badge = ImageUtil.createLogoBadge(110);
        badge.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Salon Kecantikan");
        title.setFont(new Font(Theme.FONT_FAMILY, Font.BOLD, 26));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Cantik & Percaya Diri Setiap Hari");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(new Color(255, 255, 255, 220));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextArea desc = new JTextArea("Booking layanan salon favorit Anda kapan saja,\ndi mana saja, dengan mudah dan cepat.");
        desc.setEditable(false);
        desc.setOpaque(false);
        desc.setFont(Theme.FONT_SMALL);
        desc.setForeground(new Color(255, 255, 255, 200));
        desc.setAlignmentX(Component.CENTER_ALIGNMENT);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);

        inner.add(Box.createVerticalGlue());
        inner.add(badge);
        inner.add(Box.createVerticalStrut(22));
        inner.add(title);
        inner.add(Box.createVerticalStrut(6));
        inner.add(subtitle);
        inner.add(Box.createVerticalStrut(20));
        inner.add(desc);
        inner.add(Box.createVerticalGlue());

        left.add(inner);
        return left;
    }

    private JPanel buildRightPanel() {
        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Theme.BG_LIGHT);

        RoundedPanel card = new RoundedPanel();
        card.setBgColor(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(40, 44, 36, 44));
        card.setPreferredSize(new Dimension(400, 430));

        JLabel login = new JLabel("LOGIN");
        login.setFont(Theme.FONT_TITLE);
        login.setForeground(Theme.TEXT_DARK);
        login.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel("Selamat datang kembali!");
        welcome.setFont(Theme.FONT_SMALL);
        welcome.setForeground(Theme.TEXT_GRAY);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(login);
        card.add(Box.createVerticalStrut(4));
        card.add(welcome);
        card.add(Box.createVerticalStrut(28));

        card.add(label("Email"));
        card.add(Box.createVerticalStrut(6));
        fieldEmail = new RoundedField();
        fieldEmail.setMaximumSize(new Dimension(1000, 42));
        fieldEmail.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldEmail);
        card.add(Box.createVerticalStrut(16));

        card.add(label("Password"));
        card.add(Box.createVerticalStrut(6));
        fieldPassword = new RoundedPasswordField(10);
        fieldPassword.setMaximumSize(new Dimension(1000, 42));
        fieldPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldPassword);
        card.add(Box.createVerticalStrut(26));

        RoundedButton btnLogin = new RoundedButton("LOGIN", Theme.PRIMARY_PURPLE);
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(1000, 46));
        btnLogin.addActionListener(e -> doLogin());
        card.add(btnLogin);
        card.add(Box.createVerticalStrut(18));

        JLabel daftar = linkLabel("Belum punya akun? Daftar di sini");
        daftar.setAlignmentX(Component.CENTER_ALIGNMENT);
        daftar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new RegisterFrame().setVisible(true);
                dispose();
            }
        });
        card.add(daftar);
        card.add(Box.createVerticalStrut(10));

        JLabel admin = linkLabel("Login sebagai Admin Salon");
        admin.setForeground(Theme.ACCENT_PINK);
        admin.setAlignmentX(Component.CENTER_ALIGNMENT);
        admin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new AdminLoginFrame().setVisible(true);
                dispose();
            }
        });
        card.add(admin);

        right.add(card);
        return right;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_BODY_BOLD);
        l.setForeground(Theme.TEXT_DARK);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JLabel linkLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.PRIMARY_PURPLE);
        l.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return l;
    }

    private void doLogin() {
        String email = fieldEmail.getText().trim();
        String pass = new String(fieldPassword.getPassword());

        if (email.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email dan password wajib diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        PelangganDAO dao = new PelangganDAO();
        Pelanggan p = dao.login(email, pass);
        if (p != null) {
            Session.setPelanggan(p);
            new CustomerDashboardFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Email atau password salah.", "Login Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}
