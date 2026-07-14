package salon.ui.customer;

import salon.dao.BookingDAO;
import salon.model.Booking;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel {

    private final CustomerDashboardFrame parent;
    private JPanel statsRow;
    private JPanel upcomingWrap;

    public DashboardPanel(CustomerDashboardFrame parent) {
        this.parent = parent;
        setOpaque(false);
        setLayout(new BorderLayout(0, 20));
        add(buildBanner(), BorderLayout.NORTH);

        JPanel middle = new JPanel();
        middle.setOpaque(false);
        middle.setLayout(new BoxLayout(middle, BoxLayout.Y_AXIS));
        middle.add(buildMenuGrid());
        middle.add(Box.createVerticalStrut(20));

        upcomingWrap = new JPanel(new BorderLayout());
        upcomingWrap.setOpaque(false);
        middle.add(upcomingWrap);

        add(middle, BorderLayout.CENTER);
    }

    private JPanel buildBanner() {
        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        JLabel t1 = new JLabel("Selamat Datang di Salon Kecantikan!");
        t1.setFont(Theme.FONT_HEADING);
        t1.setForeground(Color.WHITE);
        JLabel t2 = new JLabel("Tampil cantik lebih mudah, booking layanan favorit Anda sekarang.");
        t2.setFont(Theme.FONT_BODY);
        t2.setForeground(new Color(255, 255, 255, 220));
        textPanel.add(t1);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(t2);

        RoundedButton btn = new RoundedButton("+ Booking Sekarang", Theme.ACCENT_PINK);
        btn.addActionListener(e -> parent.showPage("Booking Layanan"));
        JPanel btnWrap = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 14));
        btnWrap.setOpaque(false);
        btnWrap.add(btn);
        textPanel.add(btnWrap);

        // paint custom to override rounded panel bg with gradient
        JPanel gradientOverlay = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.PRIMARY_PURPLE, getWidth(), getHeight(), Theme.ACCENT_PINK);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        gradientOverlay.setOpaque(false);
        gradientOverlay.setBorder(BorderFactory.createEmptyBorder(24, 30, 24, 30));
        gradientOverlay.add(textPanel, BorderLayout.WEST);
        // Sebelumnya tinggi dipaksa 130px (preferredSize), padahal konten
        // (judul + subjudul + tombol) butuh lebih dari itu, sehingga
        // tombol/teks bagian bawah terpotong/tertutup. Sekarang tinggi
        // mengikuti konten secara alami (hanya beri tinggi minimum).
        gradientOverlay.setMinimumSize(new Dimension(100, 150));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(gradientOverlay, BorderLayout.CENTER);
        return wrapper;
    }

    private JPanel buildMenuGrid() {
        JPanel grid = new JPanel(new GridLayout(1, 4, 18, 0));
        grid.setOpaque(false);
        grid.setPreferredSize(new Dimension(100, 150));
        grid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        grid.add(menuCard("\uD83D\uDCC5", "Booking Layanan", "Pesan layanan baru", Theme.PRIMARY_PURPLE, "Booking Layanan"));
        grid.add(menuCard("\uD83D\uDCCB", "Riwayat Booking", "Lihat semua booking", Theme.ACCENT_TEAL, "Riwayat Booking"));
        grid.add(menuCard("\uD83D\uDCB3", "Pembayaran", "Cek status bayar", Theme.ACCENT_ORANGE, "Pembayaran"));
        grid.add(menuCard("\uD83D\uDC64", "Profil", "Kelola akun Anda", Theme.ACCENT_PINK, "Profil"));
        return grid;
    }

    private JPanel menuCard(String icon, String title, String desc, Color color, String target) {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 8));
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 18, 20, 18));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel iconCircle = new JLabel(icon, SwingConstants.CENTER);
        iconCircle.setOpaque(true);
        iconCircle.setBackground(color);
        iconCircle.setForeground(Color.WHITE);
        iconCircle.setFont(new Font(Theme.FONT_FAMILY, Font.PLAIN, 20));
        iconCircle.setPreferredSize(new Dimension(44, 44));
        iconCircle.setMaximumSize(new Dimension(44, 44));
        iconCircle.setBorder(BorderFactory.createEmptyBorder());
        RoundedPanel iconWrap = new RoundedPanel(new BorderLayout());
        iconWrap.setBgColor(color);
        iconWrap.setWithShadow(false);
        iconWrap.setPreferredSize(new Dimension(44, 44));
        iconWrap.setMaximumSize(new Dimension(44, 44));
        JLabel iconLbl = new JLabel(icon, SwingConstants.CENTER);
        iconLbl.setFont(new Font(Theme.FONT_FAMILY, Font.PLAIN, 20));
        iconWrap.add(iconLbl);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        top.setOpaque(false);
        top.add(iconWrap);

        JLabel titleL = new JLabel(title);
        titleL.setFont(Theme.FONT_BODY_BOLD);
        titleL.setForeground(Theme.TEXT_DARK);

        JLabel descL = new JLabel(desc);
        descL.setFont(Theme.FONT_SMALL);
        descL.setForeground(Theme.TEXT_GRAY);

        JPanel textWrap = new JPanel();
        textWrap.setOpaque(false);
        textWrap.setLayout(new BoxLayout(textWrap, BoxLayout.Y_AXIS));
        textWrap.add(titleL);
        textWrap.add(descL);

        card.add(top, BorderLayout.NORTH);
        card.add(textWrap, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                parent.showPage(target);
            }
        });
        return card;
    }

    public void reload() {
        upcomingWrap.removeAll();
        if (Session.getPelanggan() == null) return;

        BookingDAO dao = new BookingDAO();
        List<Booking> list = dao.getByUser(Session.getPelanggan().getId());

        RoundedPanel panel = new RoundedPanel(new BorderLayout(0, 12));
        panel.setBgColor(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        JLabel title = new JLabel("Booking Terbaru");
        title.setFont(Theme.FONT_SUBTITLE);
        title.setForeground(Theme.TEXT_DARK);
        panel.add(title, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        listPanel.setOpaque(false);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        if (list.isEmpty()) {
            JLabel empty = new JLabel("Belum ada booking. Yuk booking layanan pertama Anda!");
            empty.setFont(Theme.FONT_BODY);
            empty.setForeground(Theme.TEXT_GRAY);
            listPanel.add(empty);
        } else {
            int max = Math.min(3, list.size());
            for (int i = 0; i < max; i++) {
                listPanel.add(bookingRow(list.get(i)));
                if (i < max - 1) listPanel.add(Box.createVerticalStrut(10));
            }
        }

        panel.add(listPanel, BorderLayout.CENTER);
        upcomingWrap.add(panel, BorderLayout.CENTER);
        upcomingWrap.revalidate();
        upcomingWrap.repaint();
    }

    private JPanel bookingRow(Booking b) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(true);
        row.setBackground(Theme.BG_LIGHT);
        row.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        JLabel left = new JLabel(b.getNamaLayanan() + "  •  " + b.getTanggal() + " " + b.getJam());
        left.setFont(Theme.FONT_BODY_BOLD);
        left.setForeground(Theme.TEXT_DARK);

        JLabel status = new JLabel(b.getStatus());
        status.setOpaque(true);
        status.setBackground(Theme.statusColor(b.getStatus()));
        status.setForeground(Color.WHITE);
        status.setFont(Theme.FONT_SMALL);
        status.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        row.add(left, BorderLayout.WEST);
        row.add(status, BorderLayout.EAST);
        return row;
    }
}
