package salon.util;

import javax.swing.*;
import java.awt.*;

/**
 * Tombol dengan sudut membulat dan warna solid, bergaya modern.
 */
public class RoundedButton extends JButton {

    private Color bgColor;
    private Color hoverColor;
    private Color pressedColor;
    private int radius = 14;

    public RoundedButton(String text, Color bgColor) {
        super(text);
        this.bgColor = bgColor;
        this.hoverColor = bgColor.darker();
        this.pressedColor = bgColor.darker().darker();
        setFont(Theme.FONT_BUTTON);
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
    }

    public void setRadius(int r) { this.radius = r; }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color c = bgColor;
        if (getModel().isPressed()) c = pressedColor;
        else if (getModel().isRollover()) c = hoverColor;
        g2.setColor(isEnabled() ? c : new Color(0xBFBFBF));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
