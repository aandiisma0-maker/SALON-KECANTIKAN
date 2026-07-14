package salon;

import salon.ui.login.LoginFrame;

import javax.swing.*;

/**
 * Titik masuk aplikasi Booking Salon Kecantikan.
 * Jalankan class ini untuk memulai aplikasi (Run File di NetBeans).
 */
public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // abaikan, gunakan default look and feel
        }

        SwingUtilities.invokeLater(() -> {
            LoginFrame frame = new LoginFrame();
            frame.setVisible(true);
        });
    }
}
