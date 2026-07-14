package salon.util;

import javax.swing.*;
import java.awt.*;

/** Tombol navigasi sidebar dengan indikator aktif. */
public class SidebarButton extends JButton {

    private boolean active = false;

    public SidebarButton(String text) {
        super("  " + text);
        setFont(Theme.FONT_BODY_BOLD);
        setForeground(Theme.SIDEBAR_TEXT);
        setHorizontalAlignment(SwingConstants.LEFT);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 10));
        setMaximumSize(new Dimension(1000, 46));
        setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    public void setActive(boolean active) {
        this.active = active;
        setForeground(active ? Color.WHITE : Theme.SIDEBAR_TEXT);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (active) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Theme.SIDEBAR_ACTIVE);
            g2.fillRoundRect(8, 2, getWidth() - 16, getHeight() - 4, 12, 12);
            g2.dispose();
        } else if (getModel().isRollover()) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, 255, 255, 25));
            g2.fillRoundRect(8, 2, getWidth() - 16, getHeight() - 4, 12, 12);
            g2.dispose();
        }
        super.paintComponent(g);
    }
}
