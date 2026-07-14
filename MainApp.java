package salon;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Frame utama aplikasi "Salon Kecantikan".
 * Semua layar (login, dashboard, booking, admin, dll) berupa JPanel
 * yang ditukar-tukar menggunakan CardLayout supaya terasa seperti
 * satu aplikasi utuh, sesuai wireframe yang diberikan.
 */
public class MainApp extends JFrame {

    private final CardLayout cardLayout;
    private final javax.swing.JPanel container;

    // nama-nama panel (dipakai untuk showPanel)
    public static final String LOGIN_USER = "LOGIN_USER";
    public static final String REGISTER_USER = "REGISTER_USER";
    public static final String DASHBOARD_USER = "DASHBOARD_USER";
    public static final String PILIH_LAYANAN = "PILIH_LAYANAN";
    public static final String DETAIL_BOOKING = "DETAIL_BOOKING";
    public static final String RIWAYAT_BOOKING = "RIWAYAT_BOOKING";
    public static final String LOGIN_ADMIN = "LOGIN_ADMIN";
    public static final String DASHBOARD_ADMIN = "DASHBOARD_ADMIN";
    public static final String DATA_BOOKING = "DATA_BOOKING";
    public static final String DETAIL_BOOKING_ADMIN = "DETAIL_BOOKING_ADMIN";
    public static final String DATA_LAYANAN = "DATA_LAYANAN";
    public static final String DATA_PELANGGAN = "DATA_PELANGGAN";
    public static final String LAPORAN = "LAPORAN";

    private static MainApp instance;

    public MainApp() {
        instance = this;
        setTitle("Salon Kecantikan - Aplikasi Booking");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        setResizable(true);

        cardLayout = new CardLayout();
        container = new javax.swing.JPanel(cardLayout);

        container.add(new PanelLoginUser(), LOGIN_USER);
        container.add(new PanelRegisterUser(), REGISTER_USER);
        container.add(new PanelDashboardUser(), DASHBOARD_USER);
        container.add(new PanelPilihLayanan(), PILIH_LAYANAN);
        container.add(new PanelDetailBooking(), DETAIL_BOOKING);
        container.add(new PanelRiwayatBooking(), RIWAYAT_BOOKING);
        container.add(new PanelLoginAdmin(), LOGIN_ADMIN);
        container.add(new PanelDashboardAdmin(), DASHBOARD_ADMIN);
        container.add(new PanelDataBooking(), DATA_BOOKING);
        container.add(new PanelDetailBookingAdmin(), DETAIL_BOOKING_ADMIN);
        container.add(new PanelDataLayanan(), DATA_LAYANAN);
        container.add(new PanelDataPelanggan(), DATA_PELANGGAN);
        container.add(new PanelLaporan(), LAPORAN);

        add(container);
    }

    /** Berpindah ke panel tertentu berdasarkan nama konstanta di atas. */
    public static void showPanel(String nama) {
        instance.cardLayout.show(instance.container, nama);
        // beberapa panel perlu di-refresh datanya setiap kali ditampilkan
        for (java.awt.Component c : instance.container.getComponents()) {
            if (c.isVisible() && c instanceof RefreshablePanel) {
                ((RefreshablePanel) c).refreshData();
            }
        }
    }

    /** Interface opsional untuk panel yang perlu me-refresh data dari DB saat ditampilkan. */
    public interface RefreshablePanel {
        void refreshData();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }

        SwingUtilities.invokeLater(() -> {
            MainApp frame = new MainApp();
            frame.setVisible(true);
        });
    }
}
