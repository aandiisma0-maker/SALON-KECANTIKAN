package salon;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Palet warna & helper styling supaya seluruh aplikasi konsisten
 * dengan tema wireframe (ungu - pink - putih).
 */
public class UIStyle {

    public static final Color UNGU_TUA   = new Color(0x2D, 0x2A, 0x4A); // tombol / header gelap
    public static final Color UNGU       = new Color(0x7E, 0x57, 0xC2); // ungu utama
    public static final Color UNGU_MUDA  = new Color(0xEA, 0xE0, 0xF8); // background section
    public static final Color PINK       = new Color(0xF8, 0xBB, 0xD0); // header pink
    public static final Color PINK_MUDA  = new Color(0xFC, 0xE4, 0xEC);
    public static final Color ABU        = new Color(0xF5, 0xF5, 0xFA);
    public static final Color ABU_BORDER = new Color(0xDD, 0xDD, 0xE6);
    public static final Color PUTIH      = Color.WHITE;
    public static final Color TEKS_ABU   = new Color(0x77, 0x77, 0x88);
    public static final Color HIJAU      = new Color(0x4C, 0xAF, 0x50);
    public static final Color MERAH      = new Color(0xE5, 0x39, 0x35);

    public static final Font FONT_JUDUL   = new Font("SansSerif", Font.BOLD, 20);
    public static final Font FONT_SUBJUDUL= new Font("SansSerif", Font.BOLD, 15);
    public static final Font FONT_NORMAL  = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font FONT_TOMBOL  = new Font("SansSerif", Font.BOLD, 13);

    public static JButton tombolGelap(String teks) {
        JButton b = new JButton(teks);
        b.setBackground(UNGU_TUA);
        b.setForeground(Color.WHITE);
        b.setFont(FONT_TOMBOL);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        efekHover(b, UNGU_TUA, UNGU);
        return b;
    }

    public static JButton tombolUngu(String teks) {
        JButton b = new JButton(teks);
        b.setBackground(UNGU);
        b.setForeground(Color.WHITE);
        b.setFont(FONT_TOMBOL);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        efekHover(b, UNGU, UNGU_TUA);
        return b;
    }

    public static JButton tombolHijau(String teks) {
        JButton b = new JButton(teks);
        b.setBackground(HIJAU);
        b.setForeground(Color.WHITE);
        b.setFont(FONT_TOMBOL);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        return b;
    }

    public static JButton tombolMerah(String teks) {
        JButton b = new JButton(teks);
        b.setBackground(MERAH);
        b.setForeground(Color.WHITE);
        b.setFont(FONT_TOMBOL);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        return b;
    }

    public static JButton tombolOutline(String teks) {
        JButton b = new JButton(teks);
        b.setBackground(Color.WHITE);
        b.setForeground(UNGU_TUA);
        b.setFont(FONT_TOMBOL);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createLineBorder(ABU_BORDER, 1, true));
        return b;
    }

    private static void efekHover(JButton b, Color normal, Color hover) {
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { b.setBackground(hover); }
            @Override public void mouseExited(MouseEvent e) { b.setBackground(normal); }
        });
    }

    public static JTextField textField() {
        JTextField t = new JTextField();
        t.setFont(FONT_NORMAL);
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ABU_BORDER, 1, true),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        return t;
    }

    public static JLabel headerBar(String teks) {
        JLabel l = new JLabel(teks, SwingConstants.CENTER);
        l.setOpaque(true);
        l.setBackground(UNGU);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("SansSerif", Font.BOLD, 16));
        l.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        return l;
    }

    public static JPanel kartu() {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ABU_BORDER, 1, true),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        return p;
    }

    public static String rupiah(double nilai) {
        return "Rp " + String.format("%,.0f", nilai).replace(',', '.');
    }

    /**
     * Memuat logo salon (resources/hair.png) dan mengubah ukurannya
     * secara halus (smooth scaling) ke ukuran persegi yang diminta.
     * Mengembalikan null jika gambar tidak ditemukan (agar UI tidak crash).
     */
    public static ImageIcon logoIcon(int ukuran) {
        java.net.URL url = UIStyle.class.getResource("/salon/resources/hair.png");
        if (url == null) return null;
        ImageIcon asli = new ImageIcon(url);
        Image scaled = asli.getImage().getScaledInstance(ukuran, ukuran, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }
}
