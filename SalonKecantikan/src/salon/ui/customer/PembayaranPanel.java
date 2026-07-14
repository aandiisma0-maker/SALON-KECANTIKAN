package salon.ui.customer;

import salon.dao.BookingDAO;
import salon.model.Booking;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PembayaranPanel extends JPanel {

    private JPanel listWrap;

    public PembayaranPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JLabel title = new JLabel("Pembayaran");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        add(title, BorderLayout.NORTH);

        listWrap = new JPanel();
        listWrap.setOpaque(false);
        listWrap.setLayout(new BoxLayout(listWrap, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listWrap);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    public void reload() {
        listWrap.removeAll();
        if (Session.getPelanggan() == null) return;

        BookingDAO dao = new BookingDAO();
        List<Booking> list = dao.getByUser(Session.getPelanggan().getId());

        if (list.isEmpty()) {
            JLabel empty = new JLabel("Belum ada data pembayaran.");
            empty.setFont(Theme.FONT_BODY);
            empty.setForeground(Theme.TEXT_GRAY);
            listWrap.add(empty);
        }

        for (Booking b : list) {
            listWrap.add(buildRow(b));
            listWrap.add(Box.createVerticalStrut(12));
        }
        listWrap.revalidate();
        listWrap.repaint();
    }

    private JPanel buildRow(Booking b) {
        RoundedPanel row = new RoundedPanel(new BorderLayout());
        row.setBgColor(Color.WHITE);
        row.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        row.setMaximumSize(new Dimension(2000, 90));
        row.setPreferredSize(new Dimension(100, 90));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        JLabel noBooking = new JLabel("No. Booking  #B" + String.format("%03d", b.getId()));
        noBooking.setFont(Theme.FONT_SMALL);
        noBooking.setForeground(Theme.TEXT_GRAY);
        JLabel layanan = new JLabel(b.getNamaLayanan() + " • " + b.getTanggal());
        layanan.setFont(Theme.FONT_BODY_BOLD);
        layanan.setForeground(Theme.TEXT_DARK);
        left.add(noBooking);
        left.add(layanan);

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel total = new JLabel(FormatUtil.rupiah(b.getTotal()));
        total.setFont(Theme.FONT_SUBTITLE);
        total.setForeground(Theme.PRIMARY_PURPLE);
        total.setAlignmentX(Component.RIGHT_ALIGNMENT);

        String metodeBayar = b.getStatus().equals("Selesai") ? "Lunas (Tunai)" :
                b.getStatus().equals("Dikonfirmasi") ? "Menunggu Pembayaran di Tempat" :
                b.getStatus().equals("Ditolak") ? "Dibatalkan" : "Menunggu Konfirmasi";
        JLabel status = new JLabel(metodeBayar);
        status.setFont(Theme.FONT_SMALL);
        status.setForeground(Theme.statusColor(b.getStatus()));
        status.setAlignmentX(Component.RIGHT_ALIGNMENT);

        right.add(total);
        right.add(status);

        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);
        return row;
    }
}
