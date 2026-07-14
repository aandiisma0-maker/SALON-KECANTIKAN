package salon;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelDataBooking extends JPanel implements MainApp.RefreshablePanel {

    private DefaultTableModel model;
    private JTable table;
    private String filterAktif = "Semua";
    private JTextField txtCari;

    public PanelDataBooking() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UIStyle.UNGU);
        JLabel judul = new JLabel("DATA BOOKING", SwingConstants.CENTER);
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 16));
        judul.setBorder(BorderFactory.createEmptyBorder(12, 10, 6, 10));
        top.add(judul, BorderLayout.NORTH);

        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(UIStyle.UNGU);
        bar.setBorder(BorderFactory.createEmptyBorder(0, 16, 10, 16));
        txtCari = UIStyle.textField();
        txtCari.putClientProperty("JTextField.placeholderText", "Cari booking...");
        txtCari.addActionListener(e -> muatData());
        JButton btnKembali = UIStyle.tombolOutline("‹ Dashboard");
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.DASHBOARD_ADMIN));
        bar.add(txtCari, BorderLayout.CENTER);
        bar.add(btnKembali, BorderLayout.EAST);
        top.add(bar, BorderLayout.CENTER);

        JPanel tabFilter = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        tabFilter.setBackground(UIStyle.UNGU);
        for (String status : new String[]{"Semua", "Menunggu Konfirmasi", "Dikonfirmasi", "Selesai", "Ditolak"}) {
            JButton b = UIStyle.tombolOutline(status);
            b.addActionListener(e -> { filterAktif = status; muatData(); });
            tabFilter.add(b);
        }
        top.add(tabFilter, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"No. Booking", "Pelanggan", "Layanan", "Tanggal", "Jam", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(28);
        table.getTableHeader().setBackground(UIStyle.PINK_MUDA);
        table.setFont(UIStyle.FONT_NORMAL);
        table.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        String noBooking = (String) model.getValueAt(row, 0);
                        int id = Integer.parseInt(noBooking.replace("#B", ""));
                        Session.bookingId = id;
                        MainApp.showPanel(MainApp.DETAIL_BOOKING_ADMIN);
                    }
                }
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        add(scroll, BorderLayout.CENTER);

        JLabel hint = new JLabel("  Klik dua kali pada baris untuk melihat & mengelola detail booking.");
        hint.setForeground(UIStyle.TEKS_ABU);
        hint.setBorder(BorderFactory.createEmptyBorder(0, 16, 12, 0));
        add(hint, BorderLayout.SOUTH);
    }

    private void muatData() {
        model.setRowCount(0);
        StringBuilder sql = new StringBuilder(
                "SELECT b.id, p.nama AS pelanggan, l.nama AS layanan, b.tanggal, b.jam, b.status "
                + "FROM booking b "
                + "JOIN pelanggan p ON b.user_id = p.id "
                + "JOIN layanan l ON b.layanan_id = l.id WHERE 1=1 ");
        if (!filterAktif.equals("Semua")) {
            sql.append("AND b.status = ? ");
        }
        if (!txtCari.getText().trim().isEmpty()) {
            sql.append("AND (p.nama LIKE ? OR l.nama LIKE ?) ");
        }
        sql.append("ORDER BY b.id DESC");

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int idx = 1;
            if (!filterAktif.equals("Semua")) {
                ps.setString(idx++, filterAktif);
            }
            if (!txtCari.getText().trim().isEmpty()) {
                String k = "%" + txtCari.getText().trim() + "%";
                ps.setString(idx++, k);
                ps.setString(idx++, k);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                            "#B" + String.format("%03d", rs.getInt("id")),
                            rs.getString("pelanggan"),
                            rs.getString("layanan"),
                            rs.getString("tanggal"),
                            rs.getString("jam"),
                            rs.getString("status")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data booking: " + e.getMessage());
        }
    }

    @Override
    public void refreshData() {
        muatData();
    }
}
