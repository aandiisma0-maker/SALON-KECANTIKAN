package salon.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;

/**
 * Pusat pengaturan warna & font aplikasi (tema colorful).
 */
public class Theme {

    // ===== Palet Warna Utama (colorful, terinspirasi ungu-pink salon) =====
    public static final Color PRIMARY_PURPLE   = new Color(0x7C3AED); // ungu utama
    public static final Color PRIMARY_PURPLE_DARK = new Color(0x5B21B6);
    public static final Color ACCENT_PINK      = new Color(0xEC4899); // pink aksen
    public static final Color ACCENT_PINK_LIGHT= new Color(0xFDE7F3);
    public static final Color ACCENT_ORANGE    = new Color(0xFB923C);
    public static final Color ACCENT_TEAL      = new Color(0x14B8A6);
    public static final Color ACCENT_YELLOW    = new Color(0xFBBF24);

    public static final Color BG_LIGHT         = new Color(0xF7F3FB);
    public static final Color BG_CARD          = Color.WHITE;
    public static final Color SIDEBAR_BG       = new Color(0x3B0764);
    public static final Color SIDEBAR_BG_LIGHT = new Color(0x581C87);
    public static final Color SIDEBAR_TEXT     = new Color(0xE9D5FF);
    public static final Color SIDEBAR_ACTIVE   = new Color(0xEC4899);

    public static final Color TEXT_DARK        = new Color(0x2D1B3D);
    public static final Color TEXT_GRAY        = new Color(0x6B7280);
    public static final Color BORDER_LIGHT     = new Color(0xE5D8F0);

    public static final Color SUCCESS          = new Color(0x22C55E);
    public static final Color WARNING          = new Color(0xF59E0B);
    public static final Color DANGER           = new Color(0xEF4444);
    public static final Color INFO             = new Color(0x3B82F6);

    // ===== Font =====
    public static final String FONT_FAMILY = "Segoe UI";
    public static final Font FONT_TITLE       = new Font(FONT_FAMILY, Font.BOLD, 26);
    public static final Font FONT_SUBTITLE    = new Font(FONT_FAMILY, Font.BOLD, 16);
    public static final Font FONT_HEADING     = new Font(FONT_FAMILY, Font.BOLD, 20);
    public static final Font FONT_BODY        = new Font(FONT_FAMILY, Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD   = new Font(FONT_FAMILY, Font.BOLD, 14);
    public static final Font FONT_SMALL       = new Font(FONT_FAMILY, Font.PLAIN, 12);
    public static final Font FONT_BUTTON      = new Font(FONT_FAMILY, Font.BOLD, 14);

    public static GradientPaint headerGradient(int w, int h) {
        return new GradientPaint(0, 0, PRIMARY_PURPLE, w, h, ACCENT_PINK);
    }

    public static Color statusColor(String status) {
        if (status == null) return TEXT_GRAY;
        switch (status) {
            case "Dikonfirmasi": return INFO;
            case "Selesai": return SUCCESS;
            case "Ditolak": return DANGER;
            default: return WARNING; // Menunggu Konfirmasi
        }
    }
}
