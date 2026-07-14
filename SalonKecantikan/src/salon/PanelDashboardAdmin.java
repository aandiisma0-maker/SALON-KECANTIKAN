package salon;

import java.awt.*;
import javax.swing.*;

public class PanelDashboardAdmin extends JPanel implements MainApp.RefreshablePanel {

    private JLabel lblSambutan;

    public PanelDashboardAdmin() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);
        add(UIStyle.headerBar("DASHBOARD ADMIN"), BorderLayout.NORTH);

        JPanel isi = new JPanel();
        isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));
        isi.setBackground(UIStyle.PUTIH);
        isi.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        lblSambutan = new JLabel("Selamat Datang, Admin");
        lblSambutan.setFont(UIStyle.FONT_JUDUL);
        lblSambutan.setForeground(UIStyle.UNGU_TUA);
        lblSambutan.setAlignmentX(Component.LEFT_ALIGNMENT);
        isi.add(lblSambutan);
        isi.add(Box.createVerticalStrut(24));

        isi.add(menuItem("📋  Data Booking", "Kelola konfirmasi booking pelanggan",
                e -> MainApp.showPanel(MainApp.DATA_BOOKING)));
        isi.add(Box.createVerticalStrut(12));
        isi.add(menuItem("💇  Data Layanan", "Kelola daftar layanan salon",
                e -> MainApp.showPanel(MainApp.DATA_LAYANAN)));
        isi.add(Box.createVerticalStrut(12));
        isi.add(menuItem("👥  Data Pelanggan", "Lihat daftar pelanggan terdaftar",
                e -> MainApp.showPanel(MainApp.DATA_PELANGGAN)));
        isi.add(Box.createVerticalStrut(12));
        isi.add(menuItem("📊  Laporan", "Laporan booking dan pendapatan bulanan",
                e -> MainApp.showPanel(MainApp.LAPORAN)));
        isi.add(Box.createVerticalStrut(24));

        JButton btnLogout = UIStyle.tombolMerah("KELUAR");
        btnLogout.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogout.addActionListener(e -> {
            Session.resetAdmin();
            MainApp.showPanel(MainApp.LOGIN_ADMIN);
        });
        isi.add(btnLogout);

        JScrollPane scroll = new JScrollPane(isi);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel menuItem(String judul, String sub, java.awt.event.ActionListener aksi) {
        JPanel kartu = UIStyle.kartu();
        kartu.setLayout(new BorderLayout());
        kartu.setMaximumSize(new Dimension(600, 70));
        kartu.setAlignmentX(Component.LEFT_ALIGNMENT);
        kartu.setBackground(UIStyle.PINK_MUDA);

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(UIStyle.FONT_SUBJUDUL);
        JLabel lblSub = new JLabel(sub);
        lblSub.setFont(UIStyle.FONT_NORMAL);
        lblSub.setForeground(UIStyle.TEKS_ABU);

        JPanel teks = new JPanel(new GridLayout(2, 1));
        teks.setOpaque(false);
        teks.add(lblJudul);
        teks.add(lblSub);
        kartu.add(teks, BorderLayout.CENTER);

        JButton btn = UIStyle.tombolUngu("Buka »");
        kartu.add(btn, BorderLayout.EAST);
        btn.addActionListener(aksi);

        return kartu;
    }

    @Override
    public void refreshData() {
        lblSambutan.setText("Selamat Datang, " + (Session.adminNama.isEmpty() ? "Admin" : Session.adminNama));
    }
}
