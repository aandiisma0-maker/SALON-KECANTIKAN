package salon;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelDataPelanggan extends JPanel implements MainApp.RefreshablePanel {

    private DefaultTableModel model;

    public PanelDataPelanggan() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UIStyle.UNGU);
        JLabel judul = new JLabel("DATA PELANGGAN", SwingConstants.CENTER);
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 16));
        judul.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        top.add(judul, BorderLayout.CENTER);
        JButton btnKembali = UIStyle.tombolOutline("‹ Dashboard");
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.DASHBOARD_ADMIN));
        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        wrap.setOpaque(false);
        wrap.add(btnKembali);
        top.add(wrap, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"ID", "Nama", "Email", "No. HP", "Total Booking"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.getTableHeader().setBackground(UIStyle.PINK_MUDA);
        table.setFont(UIStyle.FONT_NORMAL);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        add(scroll, BorderLayout.CENTER);
    }

    private void muatData() {
        model.setRowCount(0);
        String sql = "SELECT p.id, p.nama, p.email, p.no_hp, "
                + "(SELECT COUNT(*) FROM booking b WHERE b.user_id = p.id) AS total_booking "
                + "FROM pelanggan p ORDER BY p.nama";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"), rs.getString("nama"), rs.getString("email"),
                        rs.getString("no_hp"), rs.getInt("total_booking")});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data pelanggan: " + e.getMessage());
        }
    }

    @Override
    public void refreshData() {
        muatData();
    }
}
