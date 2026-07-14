package salon.util;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/** JTextField dengan sudut membulat & border lembut. */
public class RoundedField extends JTextField {
    private int radius = 12;

    public RoundedField(int columns) {
        super(columns);
        init();
    }

    public RoundedField() {
        super();
        init();
    }

    private void init() {
        setOpaque(false);
        setFont(Theme.FONT_BODY);
        setBorder(new EmptyBorder(10, 14, 10, 14));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(hasFocus() ? Theme.PRIMARY_PURPLE : Theme.BORDER_LIGHT);
        g2.setStroke(new BasicStroke(1.6f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
    }
}
