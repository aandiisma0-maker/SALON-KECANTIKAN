 package salon.ui.admin;

import salon.dao.BookingDAO;
import salon.dao.LayananDAO;
import salon.dao.PelangganDAO;
import salon.model.Booking;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminHomePanel extends JPanel {

    private final AdminDashboardFrame parent;
    private JPanel statsRow;
    private JPanel recentWrap;

    public AdminHomePanel(AdminDashboardFrame parent) {
        this.parent = parent;
        setOpaque(false);
        setLayout(new BorderLayout(0, 20));

        JLabel title = new JLabel("Dashboard Admin");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        add(title, BorderLayout.NORTH);

        JPanel middle = new JPanel();
        middle.setOpaque(false);
        middle.setLayout(new BoxLayout(middle, BoxLayout.Y_AXIS));

        statsRow = new JPanel(new GridLayout(1, 4, 18, 0));
        statsRow.setOpaque(false);
        statsRow.setPreferredSize(new Dimension(100, 132));
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 132));
        middle.add(statsRow);
        middle.add(Box.createVerticalStrut(20));

        recentWrap = new JPanel(new BorderLayout());
        recentWrap.setOpaque(false);
        middle.add(recentWrap);

        add(middle, BorderLayout.CENTER);
    }

    public void reload() {
        statsRow.removeAll();
        BookingDAO bookingDAO = new BookingDAO();
        LayananDAO layananDAO = new LayananDAO();
        PelangganDAO pelangganDAO = new PelangganDAO();

        int totalBooking = bookingDAO.countAll();
        int totalLayanan = layananDAO.getAll().size();
        int totalPelanggan = pelangganDAO.getAll().size();
        double totalPendapatan = bookingDAO.totalPendapatan();

        statsRow.add(statCard("Total Booking", String.valueOf(totalBooking), Theme.PRIMARY_PURPLE, "\uD83D\uDCC5"));
        statsRow.add(statCard("Total Layanan", String.valueOf(totalLayanan), Theme.ACCENT_TEAL, "\uD83D\uDC87"));
        statsRow.add(statCard("Total Pelanggan", String.valueOf(totalPelanggan), Theme.ACCENT_ORANGE, "\uD83D\uDC65"));
        statsRow.add(statCard("Total Pendapatan", FormatUtil.rupiah(totalPendapatan), Theme.ACCENT_PINK, "\uD83D\uDCB0"));

        recentWrap.removeAll();
        RoundedPanel panel = new RoundedPanel(new BorderLayout(0, 12));
        panel.setBgColor(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setOpaque(false);
        JLabel recentTitle = new JLabel("Booking Terbaru");
        recentTitle.setFont(Theme.FONT_SUBTITLE);
        recentTitle.setForeground(Theme.TEXT_DARK);
        headerRow.add(recentTitle, BorderLayout.WEST);

        RoundedButton lihatSemua = new RoundedButton("Lihat Semua", Theme.PRIMARY_PURPLE);
        lihatSemua.addActionListener(e -> parent.showPage("Data Booking"));
        JPanel btnWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        btnWrap.setOpaque(false);
        btnWrap.add(lihatSemua);
        headerRow.add(btnWrap, BorderLayout.EAST);

        panel.add(headerRow, BorderLayout.NORTH);

        JPanel listPanel = new JPanel();
        listPanel.setOpaque(false);
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        List<Booking> list = bookingDAO.getAll();
        if (list.isEmpty()) {
            JLabel empty = new JLabel("Belum ada booking masuk.");
            empty.setFont(Theme.FONT_BODY);
            empty.setForeground(Theme.TEXT_GRAY);
            listPanel.add(empty);
        } else {
            int max = Math.min(5, list.size());
            for (int i = 0; i < max; i++) {
                listPanel.add(Box.createVerticalStrut(i == 0 ? 6 : 10));
                listPanel.add(bookingRow(list.get(i)));
            }
        }
        panel.add(listPanel, BorderLayout.CENTER);
        recentWrap.add(panel, BorderLayout.CENTER);

        statsRow.revalidate();
        statsRow.repaint();
        recentWrap.revalidate();
        recentWrap.repaint();
    }

    private JPanel statCard(String label, String value, Color color, String icon) {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 6));
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        RoundedPanel iconWrap = new RoundedPanel(new BorderLayout());
        iconWrap.setBgColor(color);
        iconWrap.setWithShadow(false);
        iconWrap.setPreferredSize(new Dimension(42, 42));
        iconWrap.setMaximumSize(new Dimension(42, 42));
        JLabel iconLbl = new JLabel(icon, SwingConstants.CENTER);
        iconLbl.setFont(new Font(Theme.FONT_FAMILY, Font.PLAIN, 20));
        iconWrap.add(iconLbl);
        JPanel iconRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        iconRow.setOpaque(false);
        iconRow.add(iconWrap);

        JLabel valueL = new JLabel(value);
        valueL.setFont(new Font(Theme.FONT_FAMILY, Font.BOLD, 22));
        valueL.setForeground(Theme.TEXT_DARK);

        JLabel labelL = new JLabel(label);
        labelL.setFont(Theme.FONT_SMALL);
        labelL.setForeground(Theme.TEXT_GRAY);

        JPanel textWrap = new JPanel();
        textWrap.setOpaque(false);
        textWrap.setLayout(new BoxLayout(textWrap, BoxLayout.Y_AXIS));
        textWrap.add(valueL);
        textWrap.add(labelL);

        card.add(iconRow, BorderLayout.NORTH);
        card.add(textWrap, BorderLayout.CENTER);
        return card;
    }

    private JPanel bookingRow(Booking b) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(true);
        row.setBackground(Theme.BG_LIGHT);
        row.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        JLabel left = new JLabel(b.getNamaUser() + "  •  " + b.getNamaLayanan() + "  •  " + b.getTanggal() + " " + b.getJam());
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
