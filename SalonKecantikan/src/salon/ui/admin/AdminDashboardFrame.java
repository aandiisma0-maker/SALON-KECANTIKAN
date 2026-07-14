package salon.ui.admin;

import salon.ui.login.LoginFrame;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class AdminDashboardFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private Map<String, SidebarButton> navButtons = new LinkedHashMap<>();

    private AdminHomePanel homePanel;
    private DataBookingPanel dataBookingPanel;
    private DataLayananPanel dataLayananPanel;
    private DataPelangganPanel dataPelangganPanel;
    private LaporanPanel laporanPanel;
    private PengaturanPanel pengaturanPanel;

    public AdminDashboardFrame() {
        setTitle("Salon Kecantikan - Panel Admin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 780);
        setMinimumSize(new Dimension(1100, 680));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildSidebar(), BorderLayout.WEST);
        add(buildContent(), BorderLayout.CENTER);

        showPage("Dashboard Admin");
    }

    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.SIDEBAR_BG, 0, getHeight(), Theme.PRIMARY_PURPLE_DARK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        sidebar.setPreferredSize(new Dimension(240, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(24, 0, 20, 0));

        JPanel logoRow = new JPanel();
        logoRow.setOpaque(false);
        logoRow.setLayout(new BoxLayout(logoRow, BoxLayout.X_AXIS));
        logoRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoRow.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        logoRow.add(ImageUtil.createLogoBadge(46));
        logoRow.add(Box.createHorizontalStrut(10));
        JLabel appName = new JLabel("<html>Admin<br>Salon Kecantikan</html>");
        appName.setFont(Theme.FONT_BODY_BOLD);
        appName.setForeground(Color.WHITE);
        logoRow.add(appName);
        sidebar.add(logoRow);
        sidebar.add(Box.createVerticalStrut(30));

        String[][] menu = {
            {"Dashboard Admin", "\u2302"},
            {"Data Booking", "\uD83D\uDCC5"},
            {"Data Layanan", "\uD83D\uDC87"},
            {"Data Pelanggan", "\uD83D\uDC65"},
            {"Laporan", "\uD83D\uDCCA"},
            {"Pengaturan", "\u2699"},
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

        homePanel = new AdminHomePanel(this);
        dataBookingPanel = new DataBookingPanel();
        dataLayananPanel = new DataLayananPanel();
        dataPelangganPanel = new DataPelangganPanel();
        laporanPanel = new LaporanPanel();
        pengaturanPanel = new PengaturanPanel();

        contentPanel.add(homePanel, "Dashboard Admin");
        contentPanel.add(dataBookingPanel, "Data Booking");
        contentPanel.add(dataLayananPanel, "Data Layanan");
        contentPanel.add(dataPelangganPanel, "Data Pelanggan");
        contentPanel.add(laporanPanel, "Laporan");
        contentPanel.add(pengaturanPanel, "Pengaturan");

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

        String nama = Session.getAdmin() != null ? Session.getAdmin().getNama() : "Admin";
        JLabel greeting = new JLabel("Selamat Datang, " + nama + " \uD83D\uDC4B");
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
        if (key.equals("Dashboard Admin")) homePanel.reload();
        if (key.equals("Data Booking")) dataBookingPanel.reload();
        if (key.equals("Data Layanan")) dataLayananPanel.reload();
        if (key.equals("Data Pelanggan")) dataPelangganPanel.reload();
        if (key.equals("Laporan")) laporanPanel.reload();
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
