package salon.ui.admin;

import salon.dao.BookingDAO;
import salon.model.Booking;
import salon.util.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DataBookingPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;
    private String currentFilter = "Semua";
    private JPanel tabRow;
    private RoundedButton btnKonfirmasi, btnTolak, btnSelesai;
    private JLabel detailInfo;

    public DataBookingPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JLabel title = new JLabel("Data Booking");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        add(title, BorderLayout.NORTH);

        JPanel centerWrap = new JPanel();
        centerWrap.setOpaque(false);
        centerWrap.setLayout(new BoxLayout(centerWrap, BoxLayout.Y_AXIS));

        tabRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        tabRow.setOpaque(false);
        tabRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        buildTabs();
        centerWrap.add(tabRow);
        centerWrap.add(Box.createVerticalStrut(14));

        RoundedPanel card = new RoundedPanel(new BorderLayout());
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setPreferredSize(new Dimension(100, 420));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 420));

        String[] cols = {"ID", "Pelanggan", "Layanan", "Tanggal", "Jam", "Terapis", "Total", "Status"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(36);
        table.setFont(Theme.FONT_BODY);
        table.setGridColor(Theme.BORDER_LIGHT);
        table.getTableHeader().setFont(Theme.FONT_BODY_BOLD);
        table.getTableHeader().setBackground(Theme.BG_LIGHT);
        table.setSelectionBackground(Theme.ACCENT_PINK_LIGHT);
        table.setSelectionForeground(Theme.TEXT_DARK);
        table.getSelectionModel().addListSelectionListener(e -> updateDetailButtons());

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(null);
        card.add(scroll, BorderLayout.CENTER);
        centerWrap.add(card);
        centerWrap.add(Box.createVerticalStrut(14));

        RoundedPanel actionCard = new RoundedPanel(new BorderLayout());
        actionCard.setBgColor(Color.WHITE);
        actionCard.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        actionCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        actionCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 76));

        detailInfo = new JLabel("Pilih booking pada tabel untuk mengelola status.");
        detailInfo.setFont(Theme.FONT_BODY);
        detailInfo.setForeground(Theme.TEXT_GRAY);
        actionCard.add(detailInfo, BorderLayout.WEST);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnRow.setOpaque(false);
        btnKonfirmasi = new RoundedButton("Konfirmasi", Theme.SUCCESS);
        btnKonfirmasi.addActionListener(e -> updateStatus("Dikonfirmasi"));
        btnSelesai = new RoundedButton("Tandai Selesai", Theme.INFO);
        btnSelesai.addActionListener(e -> updateStatus("Selesai"));
        btnTolak = new RoundedButton("Tolak", Theme.DANGER);
        btnTolak.addActionListener(e -> updateStatus("Ditolak"));
        btnRow.add(btnKonfirmasi);
        btnRow.add(btnSelesai);
        btnRow.add(btnTolak);
        actionCard.add(btnRow, BorderLayout.EAST);

        centerWrap.add(actionCard);
        add(centerWrap, BorderLayout.CENTER);

        updateDetailButtons();
    }

    private void buildTabs() {
        String[] tabs = {"Semua", "Menunggu Konfirmasi", "Dikonfirmasi", "Selesai", "Ditolak"};
        for (String t : tabs) {
            RoundedButton btn = new RoundedButton(t, currentFilter.equals(t) ? Theme.PRIMARY_PURPLE : Theme.TEXT_GRAY);
            btn.addActionListener(e -> {
                currentFilter = t;
                reload();
            });
            tabRow.add(btn);
        }
    }

    public void reload() {
        tabRow.removeAll();
        buildTabs();
        tabRow.revalidate();
        tabRow.repaint();

        model.setRowCount(0);
        BookingDAO dao = new BookingDAO();
        List<Booking> list = currentFilter.equals("Semua") ? dao.getAll() : dao.getByStatus(currentFilter);
        for (Booking b : list) {
            model.addRow(new Object[]{
                b.getId(), b.getNamaUser(), b.getNamaLayanan(), b.getTanggal(), b.getJam(),
                b.getTerapis(), FormatUtil.rupiah(b.getTotal()), b.getStatus()
            });
        }
        updateDetailButtons();
    }

    private void updateDetailButtons() {
        int row = table.getSelectedRow();
        boolean hasSelection = row >= 0;
        btnKonfirmasi.setEnabled(hasSelection);
        btnSelesai.setEnabled(hasSelection);
        btnTolak.setEnabled(hasSelection);
        if (hasSelection) {
            String status = (String) model.getValueAt(row, 7);
            detailInfo.setText("Booking #" + model.getValueAt(row, 0) + " - " + model.getValueAt(row, 1)
                    + " (" + model.getValueAt(row, 2) + ") - Status saat ini: " + status);
        } else {
            detailInfo.setText("Pilih booking pada tabel untuk mengelola status.");
        }
    }

    private void updateStatus(String status) {
        int row = table.getSelectedRow();
        if (row < 0) return;
        int id = (int) model.getValueAt(row, 0);
        BookingDAO dao = new BookingDAO();
        if (dao.updateStatus(id, status)) {
            JOptionPane.showMessageDialog(this, "Status booking #" + id + " diubah menjadi \"" + status + "\".",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            reload();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah status.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
