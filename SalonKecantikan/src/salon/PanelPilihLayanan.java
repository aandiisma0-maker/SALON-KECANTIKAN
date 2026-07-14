package salon;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class PanelPilihLayanan extends JPanel implements MainApp.RefreshablePanel {

    private JPanel daftarPanel;
    private JTextField txtCari;

    public PanelPilihLayanan() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UIStyle.UNGU);
        JLabel judul = new JLabel("PILIH LAYANAN", SwingConstants.CENTER);
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 16));
        judul.setBorder(BorderFactory.createEmptyBorder(12, 10, 6, 10));
        top.add(judul, BorderLayout.NORTH);

        JPanel pencarianWrap = new JPanel(new BorderLayout());
        pencarianWrap.setBackground(UIStyle.UNGU);
        pencarianWrap.setBorder(BorderFactory.createEmptyBorder(0, 16, 12, 16));
        txtCari = UIStyle.textField();
        txtCari.putClientProperty("JTextField.placeholderText", "Cari layanan...");
        JButton btnKembali = UIStyle.tombolOutline("‹ Dashboard");
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.DASHBOARD_USER));
        pencarianWrap.add(txtCari, BorderLayout.CENTER);
        pencarianWrap.add(btnKembali, BorderLayout.EAST);
        top.add(pencarianWrap, BorderLayout.SOUTH);

        add(top, BorderLayout.NORTH);

        daftarPanel = new JPanel();
        daftarPanel.setLayout(new BoxLayout(daftarPanel, BoxLayout.Y_AXIS));
        daftarPanel.setBackground(UIStyle.PUTIH);
        daftarPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JScrollPane scroll = new JScrollPane(daftarPanel);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        txtCari.addActionListener(e -> muatLayanan(txtCari.getText().trim()));
    }

    private void muatLayanan(String kataKunci) {
        daftarPanel.removeAll();
        String sql = "SELECT id, nama, harga FROM layanan WHERE nama LIKE ? ORDER BY nama";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kataKunci + "%");
            try (ResultSet rs = ps.executeQuery()) {
                boolean ada = false;
                while (rs.next()) {
                    ada = true;
                    int id = rs.getInt("id");
                    String nama = rs.getString("nama");
                    double harga = rs.getDouble("harga");
                    daftarPanel.add(kartuLayanan(id, nama, harga));
                    daftarPanel.add(Box.createVerticalStrut(10));
                }
                if (!ada) {
                    JLabel kosong = new JLabel("Tidak ada layanan ditemukan.");
                    kosong.setForeground(UIStyle.TEKS_ABU);
                    daftarPanel.add(kosong);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat layanan: " + e.getMessage());
        }
        daftarPanel.revalidate();
        daftarPanel.repaint();
    }

    private JPanel kartuLayanan(int id, String nama, double harga) {
        JPanel kartu = UIStyle.kartu();
        kartu.setLayout(new BorderLayout());
        kartu.setMaximumSize(new Dimension(700, 70));
        kartu.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel icon = new JLabel("🖼");
        icon.setFont(new Font("SansSerif", Font.PLAIN, 26));
        icon.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 14));
        kartu.add(icon, BorderLayout.WEST);

        JPanel teks = new JPanel(new GridLayout(2, 1));
        teks.setOpaque(false);
        JLabel lblNama = new JLabel(nama);
        lblNama.setFont(UIStyle.FONT_SUBJUDUL);
        JLabel lblHarga = new JLabel(UIStyle.rupiah(harga));
        lblHarga.setForeground(UIStyle.UNGU);
        lblHarga.setFont(UIStyle.FONT_NORMAL);
        teks.add(lblNama);
        teks.add(lblHarga);
        kartu.add(teks, BorderLayout.CENTER);

        JButton btnPilih = UIStyle.tombolUngu("Pilih");
        btnPilih.addActionListener(e -> {
            Session.layananId = id;
            Session.layananNama = nama;
            Session.layananHarga = harga;
            MainApp.showPanel(MainApp.DETAIL_BOOKING);
        });
        kartu.add(btnPilih, BorderLayout.EAST);

        return kartu;
    }

    @Override
    public void refreshData() {
        txtCari.setText("");
        muatLayanan("");
    }
}
