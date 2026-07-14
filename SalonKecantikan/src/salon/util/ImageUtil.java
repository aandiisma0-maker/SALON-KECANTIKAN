package salon.util;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;

public class ImageUtil {

    /** Ambil logo hair.png dari classpath resources dan skalakan halus. */
    public static ImageIcon getLogo(int size) {
        try {
            URL url = ImageUtil.class.getResource("/salon/resources/logo.png");
            if (url == null) return null;
            ImageIcon raw = new ImageIcon(url);
            Image scaled = raw.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
            return new ImageIcon(scaled);
        } catch (Exception e) {
            return null;
        }
    }

    /** Buat lingkaran ungu-pink berisi logo, dipakai di header login. */
    public static JPanel createLogoBadge(int diameter) {
        JPanel panel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.PRIMARY_PURPLE, diameter, diameter, Theme.ACCENT_PINK);
                g2.setPaint(gp);
                g2.fillOval(0, 0, diameter - 1, diameter - 1);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(diameter, diameter));
        ImageIcon icon = getLogo((int) (diameter * 0.62));
        JLabel label;
        if (icon != null) {
            label = new JLabel(icon);
        } else {
            label = new JLabel("S");
            label.setFont(new Font(Theme.FONT_FAMILY, Font.BOLD, diameter / 2));
            label.setForeground(Color.WHITE);
        }
        panel.add(label);
        return panel;
    }
}
