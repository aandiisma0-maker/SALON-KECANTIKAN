package salon;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelRiwayatBooking extends JPanel implements MainApp.RefreshablePanel {

    private DefaultTableModel model;
    private JTable table;

    public PanelRiwayatBooking() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UIStyle.UNGU);
        JLabel judul = new JLabel("RIWAYAT BOOKING", SwingConstants.CENTER);
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 16));
        judul.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        top.add(judul, BorderLayout.CENTER);
        JButton btnKembali = UIStyle.tombolOutline("‹ Dashboard");
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.DASHBOARD_USER));
        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        wrap.setOpaque(false);
        wrap.add(btnKembali);
        top.add(wrap, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"No. Booking", "Layanan", "Tanggal", "Jam", "Terapis", "Total", "Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(28);
        table.getTableHeader().setBackground(UIStyle.UNGU_MUDA);
        table.setFont(UIStyle.FONT_NORMAL);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        add(scroll, BorderLayout.CENTER);
    }

    private void muatData() {
        model.setRowCount(0);
        String sql = "SELECT b.id, l.nama AS layanan, b.tanggal, b.jam, b.terapis, b.total, b.status "
                + "FROM booking b JOIN layanan l ON b.layanan_id = l.id "
                + "WHERE b.user_id = ? ORDER BY b.id DESC";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Session.userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                            "#B" + String.format("%03d", rs.getInt("id")),
                            rs.getString("layanan"),
                            rs.getString("tanggal"),
                            rs.getString("jam"),
                            rs.getString("terapis"),
                            UIStyle.rupiah(rs.getDouble("total")),
                            rs.getString("status")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat riwayat: " + e.getMessage());
        }
    }

    @Override
    public void refreshData() {
        muatData();
    }
}
