package salon.ui.customer;

import salon.dao.BookingDAO;
import salon.model.Booking;
import salon.util.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RiwayatBookingPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;

    public RiwayatBookingPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JLabel title = new JLabel("Riwayat Booking");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        add(title, BorderLayout.NORTH);

        RoundedPanel card = new RoundedPanel(new BorderLayout());
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        String[] cols = {"ID", "Layanan", "Tanggal", "Jam", "Terapis", "Total", "Status"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(Theme.FONT_BODY);
        table.setGridColor(Theme.BORDER_LIGHT);
        table.getTableHeader().setFont(Theme.FONT_BODY_BOLD);
        table.getTableHeader().setBackground(Theme.BG_LIGHT);
        table.setSelectionBackground(Theme.ACCENT_PINK_LIGHT);
        table.setSelectionForeground(Theme.TEXT_DARK);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(null);
        card.add(scroll, BorderLayout.CENTER);

        add(card, BorderLayout.CENTER);
    }

    public void reload() {
        model.setRowCount(0);
        if (Session.getPelanggan() == null) return;
        BookingDAO dao = new BookingDAO();
        List<Booking> list = dao.getByUser(Session.getPelanggan().getId());
        for (Booking b : list) {
            model.addRow(new Object[]{
                b.getId(), b.getNamaLayanan(), b.getTanggal(), b.getJam(),
                b.getTerapis(), FormatUtil.rupiah(b.getTotal()), b.getStatus()
            });
        }
    }
}
