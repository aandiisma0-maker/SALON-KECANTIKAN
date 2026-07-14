package salon.util;

import javax.swing.*;
import java.awt.*;

/**
 * Panel dengan sudut membulat + shadow tipis, dipakai sebagai kartu (card).
 */
public class RoundedPanel extends JPanel {

    private int radius = 18;
    private Color bgColor = Color.WHITE;
    private boolean withShadow = true;

    public RoundedPanel() {
        setOpaque(false);
    }

    public RoundedPanel(LayoutManager layout) {
        super(layout);
        setOpaque(false);
    }

    public void setRadius(int r) { this.radius = r; }
    public void setBgColor(Color c) { this.bgColor = c; }
    public void setWithShadow(boolean s) { this.withShadow = s; }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth(), h = getHeight();
        if (withShadow) {
            g2.setColor(new Color(0, 0, 0, 18));
            g2.fillRoundRect(3, 5, w - 6, h - 6, radius, radius);
        }
        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, w - (withShadow ? 4 : 0), h - (withShadow ? 6 : 0), radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
