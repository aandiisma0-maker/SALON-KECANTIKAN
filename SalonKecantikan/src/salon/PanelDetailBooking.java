package salon;

import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class PanelDetailBooking extends JPanel implements MainApp.RefreshablePanel {

    private JLabel lblLayanan, lblHarga;
    private JSpinner spTanggal;
    private JComboBox<String> cbJam;
    private JComboBox<String> cbTerapis;

    public PanelDetailBooking() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);
        add(UIStyle.headerBar("DETAIL BOOKING"), BorderLayout.NORTH);

        JPanel tengah = new JPanel(new GridBagLayout());
        tengah.setBackground(UIStyle.ABU);

        JPanel kartu = UIStyle.kartu();
        kartu.setLayout(new BoxLayout(kartu, BoxLayout.Y_AXIS));
        kartu.setPreferredSize(new Dimension(420, 460));

        kartu.add(labelKecil("Layanan"));
        lblLayanan = new JLabel("-");
        lblLayanan.setFont(UIStyle.FONT_JUDUL);
        lblLayanan.setForeground(UIStyle.UNGU_TUA);
        lblLayanan.setAlignmentX(Component.LEFT_ALIGNMENT);
        kartu.add(lblLayanan);
        lblHarga = new JLabel("-");
        lblHarga.setForeground(UIStyle.UNGU);
        lblHarga.setAlignmentX(Component.LEFT_ALIGNMENT);
        kartu.add(lblHarga);
        kartu.add(Box.createVerticalStrut(20));

        kartu.add(labelKecil("Tanggal"));
        spTanggal = new JSpinner(new SpinnerDateModel());
        spTanggal.setEditor(new JSpinner.DateEditor(spTanggal, "dd/MM/yyyy"));
        spTanggal.setAlignmentX(Component.LEFT_ALIGNMENT);
        spTanggal.setMaximumSize(new Dimension(300, 36));
        kartu.add(spTanggal);
        kartu.add(Box.createVerticalStrut(16));

        kartu.add(labelKecil("Jam"));
        cbJam = new JComboBox<>(new String[]{
                "09:00", "10:00", "11:00", "13:00", "14:00", "15:00", "16:00", "17:00"});
        cbJam.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbJam.setMaximumSize(new Dimension(300, 36));
        kartu.add(cbJam);
        kartu.add(Box.createVerticalStrut(16));

        kartu.add(labelKecil("Terapis"));
        cbTerapis = new JComboBox<>();
        cbTerapis.setAlignmentX(Component.LEFT_ALIGNMENT);
        cbTerapis.setMaximumSize(new Dimension(300, 36));
        kartu.add(cbTerapis);
        kartu.add(Box.createVerticalStrut(24));

        JButton btnPesan = UIStyle.tombolGelap("PESAN SEKARANG");
        btnPesan.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnPesan.setMaximumSize(new Dimension(300, 42));
        btnPesan.addActionListener(e -> simpanBooking());
        kartu.add(btnPesan);
        kartu.add(Box.createVerticalStrut(10));

        JButton btnBatal = UIStyle.tombolOutline("Batal");
        btnBatal.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnBatal.addActionListener(e -> MainApp.showPanel(MainApp.PILIH_LAYANAN));
        kartu.add(btnBatal);

        tengah.add(kartu);
        add(tengah, BorderLayout.CENTER);
    }

    private JLabel labelKecil(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(UIStyle.FONT_NORMAL);
        l.setForeground(UIStyle.TEKS_ABU);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private void muatTerapis() {
        cbTerapis.removeAllItems();
        cbTerapis.addItem("Any (bebas dipilihkan)");
        String sql = "SELECT nama FROM terapis ORDER BY nama";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cbTerapis.addItem(rs.getString("nama"));
            }
        } catch (SQLException e) {
            // biarkan hanya opsi "Any" bila gagal
        }
    }

    private void simpanBooking() {
        if (Session.userId == -1) {
            JOptionPane.showMessageDialog(this, "Silakan login terlebih dahulu.");
            MainApp.showPanel(MainApp.LOGIN_USER);
            return;
        }
        if (Session.layananId == -1) {
            JOptionPane.showMessageDialog(this, "Silakan pilih layanan terlebih dahulu.");
            MainApp.showPanel(MainApp.PILIH_LAYANAN);
            return;
        }

        Date tanggalDate = (Date) spTanggal.getValue();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String tanggal = sdf.format(tanggalDate);
        String jam = (String) cbJam.getSelectedItem();
        String terapis = (String) cbTerapis.getSelectedItem();

        String sql = "INSERT INTO booking (user_id, layanan_id, tanggal, jam, terapis, status, total) "
                + "VALUES (?, ?, ?, ?, ?, 'Menunggu Konfirmasi', ?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Session.userId);
            ps.setInt(2, Session.layananId);
            ps.setString(3, tanggal);
            ps.setString(4, jam);
            ps.setString(5, terapis);
            ps.setDouble(6, Session.layananHarga);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this,
                    "Booking berhasil dibuat!\nStatus: Menunggu Konfirmasi",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            MainApp.showPanel(MainApp.RIWAYAT_BOOKING);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan booking: " + e.getMessage());
        }
    }

    @Override
    public void refreshData() {
        lblLayanan.setText(Session.layananNama.isEmpty() ? "-" : Session.layananNama);
        lblHarga.setText(Session.layananHarga > 0 ? UIStyle.rupiah(Session.layananHarga) : "-");
        muatTerapis();
    }
}
