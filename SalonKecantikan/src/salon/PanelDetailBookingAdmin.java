package salon;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class PanelDetailBookingAdmin extends JPanel implements MainApp.RefreshablePanel {

    private JLabel lblNoBooking, lblPelanggan, lblLayanan, lblTanggal, lblJam, lblTerapis, lblTotal, lblStatus;

    public PanelDetailBookingAdmin() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);
        add(UIStyle.headerBar("DETAIL BOOKING (ADMIN)"), BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setBackground(UIStyle.ABU);

        JPanel kartu = UIStyle.kartu();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setPreferredSize(new Dimension(420, 480));

        lblNoBooking = new JLabel("No. Booking: -");
        lblNoBooking.setFont(UIStyle.FONT_SUBJUDUL);
        lblNoBooking.setAlignmentX(Component.LEFT_ALIGNMENT);
        kartu.add(lblNoBooking);
        kartu.add(Box.createVerticalStrut(6));

        lblPelanggan = new JLabel();
        lblPelanggan.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblPelanggan.setForeground(UIStyle.UNGU_TUA);
        lblPelanggan.setAlignmentX(Component.LEFT_ALIGNMENT);
        kartu.add(lblPelanggan);
        kartu.add(Box.createVerticalStrut(18));

        kartu.add(baris("Layanan", lblLayanan = new JLabel()));
        kartu.add(baris("Tanggal", lblTanggal = new JLabel()));
        kartu.add(baris("Jam", lblJam = new JLabel()));
        kartu.add(baris("Terapis", lblTerapis = new JLabel()));
        kartu.add(baris("Total", lblTotal = new JLabel()));
        kartu.add(baris("Status", lblStatus = new JLabel()));
        kartu.add(Box.createVerticalStrut(24));

        JPanel tombolWrap = new JPanel(new GridLayout(1, 2, 10, 0));
        tombolWrap.setOpaque(false);
        tombolWrap.setAlignmentX(Component.LEFT_ALIGNMENT);
        tombolWrap.setMaximumSize(new Dimension(320, 44));
        JButton btnKonfirmasi = UIStyle.tombolHijau("KONFIRMASI");
        JButton btnSelesai = UIStyle.tombolUngu("SELESAI");
        btnKonfirmasi.addActionListener(e -> ubahStatus("Dikonfirmasi"));
        btnSelesai.addActionListener(e -> ubahStatus("Selesai"));
        tombolWrap.add(btnKonfirmasi);
        tombolWrap.add(btnSelesai);
        kartu.add(tombolWrap);
        kartu.add(Box.createVerticalStrut(10));

        JButton btnTolak = UIStyle.tombolMerah("TOLAK");
        btnTolak.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnTolak.setMaximumSize(new Dimension(320, 40));
        btnTolak.addActionListener(e -> ubahStatus("Ditolak"));
        kartu.add(btnTolak);
        kartu.add(Box.createVerticalStrut(10));

        JButton btnKembali = UIStyle.tombolOutline("‹ Kembali ke Data Booking");
        btnKembali.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.DATA_BOOKING));
        kartu.add(btnKembali);

        tengah.add(kartu);
        add(tengah, BorderLayout.CENTER);
    }

    private JPanel baris(String label, JLabel nilai) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.setMaximumSize(new Dimension(380, 26));
        JLabel l = new JLabel(label);
        l.setForeground(UIStyle.TEKS_ABU);
        l.setPreferredSize(new Dimension(90, 20));
        nilai.setFont(UIStyle.FONT_NORMAL);
        p.add(l, BorderLayout.WEST);
        p.add(nilai, BorderLayout.CENTER);
        return p;
    }

    private void muatDetail() {
        if (Session.bookingId == -1) return;
        String sql = "SELECT b.id, p.nama AS pelanggan, l.nama AS layanan, b.tanggal, b.jam, "
                + "b.terapis, b.total, b.status FROM booking b "
                + "JOIN pelanggan p ON b.user_id = p.id "
                + "JOIN layanan l ON b.layanan_id = l.id WHERE b.id = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Session.bookingId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    lblNoBooking.setText("No. Booking: #B" + String.format("%03d", rs.getInt("id")));
                    lblPelanggan.setText(rs.getString("pelanggan"));
                    lblLayanan.setText(rs.getString("layanan"));
                    lblTanggal.setText(rs.getString("tanggal"));
                    lblJam.setText(rs.getString("jam"));
                    lblTerapis.setText(rs.getString("terapis"));
                    lblTotal.setText(UIStyle.rupiah(rs.getDouble("total")));
                    lblStatus.setText(rs.getString("status"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat detail booking: " + e.getMessage());
        }
    }

    private void ubahStatus(String statusBaru) {
        if (Session.bookingId == -1) return;
        String sql = "UPDATE booking SET status = ? WHERE id = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, statusBaru);
            ps.setInt(2, Session.bookingId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Status booking diperbarui menjadi: " + statusBaru);
            muatDetail();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memperbarui status: " + e.getMessage());
        }
    }

    @Override
    public void refreshData() {
        muatDetail();
    }
}
