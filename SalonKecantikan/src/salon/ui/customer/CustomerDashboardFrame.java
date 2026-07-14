package salon.ui.customer;

import salon.ui.login.LoginFrame;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class CustomerDashboardFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private Map<String, SidebarButton> navButtons = new LinkedHashMap<>();

    private DashboardPanel dashboardPanel;
    private BookingLayananPanel bookingLayananPanel;
    private RiwayatBookingPanel riwayatBookingPanel;
    private PembayaranPanel pembayaranPanel;
    private ProfilPanel profilPanel;

    public CustomerDashboardFrame() {
        setTitle("Salon Kecantikan - Dashboard Pelanggan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 760);
        setMinimumSize(new Dimension(1050, 650));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);
        add(buildContent(), BorderLayout.CENTER);

        showPage("Dashboard");
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.SIDEBAR_BG, 0, getHeight(), Theme.SIDEBAR_BG_LIGHT);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(24, 0, 20, 0));

        JPanel logoRow = new JPanel();
        logoRow.setOpaque(false);
        logoRow.setLayout(new BoxLayout(logoRow, BoxLayout.X_AXIS));
        logoRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoRow.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        logoRow.add(ImageUtil.createLogoBadge(46));
        logoRow.add(Box.createHorizontalStrut(10));
        JLabel appName = new JLabel("<html>Salon<br>Kecantikan</html>");
        appName.setFont(Theme.FONT_BODY_BOLD);
        appName.setForeground(Color.WHITE);
        logoRow.add(appName);
        sidebar.add(logoRow);
        sidebar.add(Box.createVerticalStrut(30));

        String[][] menu = {
            {"Dashboard", "\u2302"},
            {"Booking Layanan", "\uD83D\uDCC5"},
            {"Riwayat Booking", "\uD83D\uDCCB"},
            {"Pembayaran", "\uD83D\uDCB3"},
            {"Profil", "\uD83D\uDC64"},
        };

        for (String[] item : menu) {
            SidebarButton btn = new SidebarButton(item[1] + "   " + item[0]);
            btn.addActionListener(e -> showPage(item[0]));
            navButtons.put(item[0], btn);
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(4));
        }

        sidebar.add(Box.createVerticalGlue());

        SidebarButton logout = new SidebarButton("\u23FB   Logout");
        logout.addActionListener(e -> doLogout());
        sidebar.add(logout);

        return sidebar;
    }

    private JPanel buildContent() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(Theme.BG_LIGHT);
        wrapper.add(buildTopBar(), BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(24, 30, 24, 30));

        dashboardPanel = new DashboardPanel(this);
        bookingLayananPanel = new BookingLayananPanel(this);
        riwayatBookingPanel = new RiwayatBookingPanel();
        pembayaranPanel = new PembayaranPanel();
        profilPanel = new ProfilPanel();

        contentPanel.add(dashboardPanel, "Dashboard");
        contentPanel.add(bookingLayananPanel, "Booking Layanan");
        contentPanel.add(riwayatBookingPanel, "Riwayat Booking");
        contentPanel.add(pembayaranPanel, "Pembayaran");
        contentPanel.add(profilPanel, "Profil");

        JScrollPane scroll = new JScrollPane(contentPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        wrapper.add(scroll, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER_LIGHT),
                BorderFactory.createEmptyBorder(16, 30, 16, 30)));

        String nama = Session.getPelanggan() != null ? Session.getPelanggan().getNama() : "Pelanggan";
        JLabel greeting = new JLabel("Halo, " + nama + " \uD83D\uDC4B");
        greeting.setFont(Theme.FONT_HEADING);
        greeting.setForeground(Theme.TEXT_DARK);
        top.add(greeting, BorderLayout.WEST);

        JLabel notif = new JLabel("\uD83D\uDD14");
        notif.setFont(new Font(Theme.FONT_FAMILY, Font.PLAIN, 20));
        top.add(notif, BorderLayout.EAST);

        return top;
    }

    public void showPage(String key) {
        cardLayout.show(contentPanel, key);
        for (Map.Entry<String, SidebarButton> e : navButtons.entrySet()) {
            e.getValue().setActive(e.getKey().equals(key));
        }
        if (key.equals("Riwayat Booking")) riwayatBookingPanel.reload();
        if (key.equals("Pembayaran")) pembayaranPanel.reload();
        if (key.equals("Dashboard")) dashboardPanel.reload();
        if (key.equals("Profil")) profilPanel.reload();
    }

    private void doLogout() {
        int r = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            Session.clear();
            new LoginFrame().setVisible(true);
            dispose();
        }
    }
}
