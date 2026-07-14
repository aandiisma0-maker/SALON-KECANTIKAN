package salon;

import java.awt.*;
import javax.swing.*;

public class PanelDashboardUser extends JPanel implements MainApp.RefreshablePanel {

    private JLabel lblHalo;

    public PanelDashboardUser() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);
        add(UIStyle.headerBar("DASHBOARD PELANGGAN"), BorderLayout.NORTH);

        JPanel isi = new JPanel();
        isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));
        isi.setBackground(UIStyle.PUTIH);
        isi.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel profil = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        profil.setBackground(UIStyle.PUTIH);
        profil.setMaximumSize(new Dimension(400, 60));
        JLabel avatar = new JLabel("🙍");
        avatar.setFont(new Font("SansSerif", Font.PLAIN, 30));
        lblHalo = new JLabel("Halo, User");
        lblHalo.setFont(UIStyle.FONT_JUDUL);
        lblHalo.setForeground(UIStyle.UNGU_TUA);
        profil.add(avatar);
        profil.add(lblHalo);
        isi.add(profil);
        isi.add(Box.createVerticalStrut(24));

        isi.add(menuItem("📅  Booking Layanan", "Pilih layanan dan buat jadwal booking baru",
                e -> MainApp.showPanel(MainApp.PILIH_LAYANAN)));
        isi.add(Box.createVerticalStrut(12));
        isi.add(menuItem("🕘  Riwayat Booking", "Lihat status dan riwayat booking Anda",
                e -> MainApp.showPanel(MainApp.RIWAYAT_BOOKING)));
        isi.add(Box.createVerticalStrut(12));
        isi.add(menuItem("👤  Profil Saya", "Nama: " + "" , e -> {
            JOptionPane.showMessageDialog(this,
                    "Nama : " + Session.userNama + "\nEmail: " + Session.userEmail);
        }));
        isi.add(Box.createVerticalStrut(24));

        JButton btnLogout = UIStyle.tombolMerah("KELUAR");
        btnLogout.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnLogout.addActionListener(e -> {
            Session.resetUser();
            MainApp.showPanel(MainApp.LOGIN_USER);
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
        kartu.setBackground(UIStyle.UNGU_MUDA);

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
        lblHalo.setText("Halo, " + (Session.userNama.isEmpty() ? "User" : Session.userNama));
    }
}
