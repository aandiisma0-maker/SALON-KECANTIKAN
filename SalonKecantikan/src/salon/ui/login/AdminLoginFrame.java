package salon.ui.login;

import salon.dao.AdminDAO;
import salon.model.Admin;
import salon.ui.admin.AdminDashboardFrame;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AdminLoginFrame extends JFrame {

    private RoundedField fieldUsername;
    private RoundedPasswordField fieldPassword;

    public AdminLoginFrame() {
        setTitle("Salon Kecantikan - Login Admin");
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
                GradientPaint gp = new GradientPaint(0, 0, Theme.SIDEBAR_BG, getWidth(), getHeight(), Theme.PRIMARY_PURPLE_DARK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(255, 255, 255, 20));
                g2.fillOval(-60, -60, 220, 220);
                g2.fillOval(getWidth() - 140, getHeight() - 160, 240, 240);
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

        JLabel title = new JLabel("Panel Admin Salon");
        title.setFont(new Font(Theme.FONT_FAMILY, Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Kelola booking, layanan & pelanggan Anda");
        subtitle.setFont(Theme.FONT_SMALL);
        subtitle.setForeground(new Color(255, 255, 255, 210));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        inner.add(Box.createVerticalGlue());
        inner.add(badge);
        inner.add(Box.createVerticalStrut(22));
        inner.add(title);
        inner.add(Box.createVerticalStrut(6));
        inner.add(subtitle);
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
        card.setPreferredSize(new Dimension(400, 400));

        JLabel login = new JLabel("LOGIN ADMIN");
        login.setFont(Theme.FONT_TITLE);
        login.setForeground(Theme.TEXT_DARK);
        login.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcome = new JLabel("Khusus pengelola salon");
        welcome.setFont(Theme.FONT_SMALL);
        welcome.setForeground(Theme.TEXT_GRAY);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(login);
        card.add(Box.createVerticalStrut(4));
        card.add(welcome);
        card.add(Box.createVerticalStrut(28));

        card.add(label("Username"));
        card.add(Box.createVerticalStrut(6));
        fieldUsername = new RoundedField();
        fieldUsername.setMaximumSize(new Dimension(1000, 42));
        fieldUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldUsername);
        card.add(Box.createVerticalStrut(16));

        card.add(label("Password"));
        card.add(Box.createVerticalStrut(6));
        fieldPassword = new RoundedPasswordField(10);
        fieldPassword.setMaximumSize(new Dimension(1000, 42));
        fieldPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldPassword);
        card.add(Box.createVerticalStrut(26));

        RoundedButton btnLogin = new RoundedButton("LOGIN", Theme.SIDEBAR_BG);
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(1000, 46));
        btnLogin.addActionListener(e -> doLogin());
        card.add(btnLogin);
        card.add(Box.createVerticalStrut(18));

        JLabel backToUser = new JLabel("Kembali ke Login Pelanggan");
        backToUser.setFont(Theme.FONT_SMALL);
        backToUser.setForeground(Theme.PRIMARY_PURPLE);
        backToUser.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backToUser.setAlignmentX(Component.CENTER_ALIGNMENT);
        backToUser.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        card.add(backToUser);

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

    private void doLogin() {
        String username = fieldUsername.getText().trim();
        String pass = new String(fieldPassword.getPassword());

        if (username.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        AdminDAO dao = new AdminDAO();
        Admin a = dao.login(username, pass);
        if (a != null) {
            Session.setAdmin(a);
            new AdminDashboardFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username atau password salah.", "Login Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}
