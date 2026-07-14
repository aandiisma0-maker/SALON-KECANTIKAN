package salon;

import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class PanelLaporan extends JPanel implements MainApp.RefreshablePanel {

    private JComboBox<String> cbPeriode;
    private JLabel lblTotalBooking, lblTotalPendapatan;
    private GrafikPanel grafikPanel;

    public PanelLaporan() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UIStyle.UNGU);
        JLabel judul = new JLabel("LAPORAN", SwingConstants.CENTER);
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 16));
        judul.setBorder(BorderFactory.createEmptyBorder(12, 10, 6, 10));
        top.add(judul, BorderLayout.NORTH);

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        bar.setBackground(UIStyle.UNGU);
        JLabel lblPeriode = new JLabel("Periode:");
        lblPeriode.setForeground(Color.WHITE);
        cbPeriode = new JComboBox<>(new String[]{
                "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});
        cbPeriode.setSelectedIndex(java.time.LocalDate.now().getMonthValue() - 1);
        JButton btnTampil = UIStyle.tombolOutline("Tampilkan");
        btnTampil.addActionListener(e -> muatLaporan());
        JButton btnKembali = UIStyle.tombolOutline("‹ Dashboard");
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.DASHBOARD_ADMIN));
        bar.add(lblPeriode);
        bar.add(cbPeriode);
        bar.add(new JLabel("  Bulan " + java.time.Year.now().getValue()));
        bar.add(Box.createHorizontalStrut(4));
        bar.add(btnTampil);
        bar.add(btnKembali);
        top.add(bar, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);

        JPanel isi = new JPanel();
        isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));
        isi.setBackground(UIStyle.PUTIH);
        isi.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel kartuAtas = new JPanel(new GridLayout(1, 2, 16, 0));
        kartuAtas.setOpaque(false);
        kartuAtas.setAlignmentX(Component.LEFT_ALIGNMENT);
        kartuAtas.setMaximumSize(new Dimension(600, 90));

        JPanel kartuBooking = UIStyle.kartu();
        kartuBooking.setLayout(new BorderLayout());
        kartuBooking.setBackground(UIStyle.UNGU_MUDA);
        JLabel judulBooking = new JLabel("📅 Total Booking");
        lblTotalBooking = new JLabel("0");
        lblTotalBooking.setFont(new Font("SansSerif", Font.BOLD, 22));
        kartuBooking.add(judulBooking, BorderLayout.NORTH);
        kartuBooking.add(lblTotalBooking, BorderLayout.CENTER);

        JPanel kartuPendapatan = UIStyle.kartu();
        kartuPendapatan.setLayout(new BorderLayout());
        kartuPendapatan.setBackground(UIStyle.PINK_MUDA);
        JLabel judulPendapatan = new JLabel("💰 Total Pendapatan");
        lblTotalPendapatan = new JLabel("Rp 0");
        lblTotalPendapatan.setFont(new Font("SansSerif", Font.BOLD, 22));
        kartuPendapatan.add(judulPendapatan, BorderLayout.NORTH);
        kartuPendapatan.add(lblTotalPendapatan, BorderLayout.CENTER);

        kartuAtas.add(kartuBooking);
        kartuAtas.add(kartuPendapatan);
        isi.add(kartuAtas);
        isi.add(Box.createVerticalStrut(24));

        JLabel judulGrafik = new JLabel("Grafik Booking per Layanan");
        judulGrafik.setFont(UIStyle.FONT_SUBJUDUL);
        judulGrafik.setAlignmentX(Component.LEFT_ALIGNMENT);
        isi.add(judulGrafik);
        isi.add(Box.createVerticalStrut(10));

        grafikPanel = new GrafikPanel();
        grafikPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        grafikPanel.setPreferredSize(new Dimension(600, 260));
        grafikPanel.setMaximumSize(new Dimension(700, 260));
        isi.add(grafikPanel);

        add(isi, BorderLayout.CENTER);
    }

    private void muatLaporan() {
        String bulan = (String) cbPeriode.getSelectedItem();
        String tahun = String.valueOf(java.time.Year.now().getValue());
        String prefix = tahun + "-" + bulan;

        int totalBooking = 0;
        double totalPendapatan = 0;
        List<String> namaLayanan = new ArrayList<>();
        List<Integer> jumlahLayanan = new ArrayList<>();

        String sqlTotal = "SELECT COUNT(*) AS jml, COALESCE(SUM(total),0) AS jumlah FROM booking "
                + "WHERE tanggal LIKE ? AND status <> 'Ditolak'";
        String sqlPerLayanan = "SELECT l.nama, COUNT(*) AS jml FROM booking b "
                + "JOIN layanan l ON b.layanan_id = l.id "
                + "WHERE b.tanggal LIKE ? AND b.status <> 'Ditolak' "
                + "GROUP BY l.nama ORDER BY jml DESC";

        try (Connection conn = Koneksi.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(sqlTotal)) {
                ps.setString(1, prefix + "%");
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        totalBooking = rs.getInt("jml");
                        totalPendapatan = rs.getDouble("jumlah");
                    }
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(sqlPerLayanan)) {
                ps.setString(1, prefix + "%");
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        namaLayanan.add(rs.getString("nama"));
                        jumlahLayanan.add(rs.getInt("jml"));
                    }
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat laporan: " + e.getMessage());
        }

        lblTotalBooking.setText(String.valueOf(totalBooking));
        lblTotalPendapatan.setText(UIStyle.rupiah(totalPendapatan));
        grafikPanel.setData(namaLayanan, jumlahLayanan);
    }

    /** Panel sederhana untuk menggambar grafik batang jumlah booking per layanan. */
    private static class GrafikPanel extends JPanel {
        private List<String> label = new ArrayList<>();
        private List<Integer> nilai = new ArrayList<>();

        void setData(List<String> label, List<Integer> nilai) {
            this.label = label;
            this.nilai = nilai;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            g2.setColor(UIStyle.ABU);
            g2.fillRect(0, 0, w, h);

            if (label.isEmpty()) {
                g2.setColor(UIStyle.TEKS_ABU);
                g2.drawString("Belum ada data booking pada periode ini.", 20, h / 2);
                return;
            }

            int maks = 1;
            for (int n : nilai) maks = Math.max(maks, n);

            int marginBawah = 40, marginAtas = 20;
            int tinggiGrafik = h - marginBawah - marginAtas;
            int lebarBatang = Math.max(30, (w - 40) / (label.size() * 2));
            int x = 30;

            for (int i = 0; i < label.size(); i++) {
                int nilaiBar = nilai.get(i);
                int tinggiBar = (int) ((double) nilaiBar / maks * tinggiGrafik);
                int y = h - marginBawah - tinggiBar;

                g2.setColor(UIStyle.UNGU);
                g2.fillRoundRect(x, y, lebarBatang, tinggiBar, 8, 8);

                g2.setColor(UIStyle.UNGU_TUA);
                g2.drawString(String.valueOf(nilaiBar), x + lebarBatang / 2 - 4, y - 6);

                g2.setColor(UIStyle.TEKS_ABU);
                String namaSingkat = label.get(i).length() > 10
                        ? label.get(i).substring(0, 10) + "." : label.get(i);
                g2.drawString(namaSingkat, x, h - marginBawah + 16);

                x += lebarBatang * 2;
            }
        }
    }

    @Override
    public void refreshData() {
        muatLaporan();
    }
}
