package salon.ui.admin;

import salon.dao.BookingDAO;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class LaporanPanel extends JPanel {

    private JComboBox<String> comboTahun;
    private JLabel labelTotalBooking, labelTotalPendapatan;
    private BarChartPanel chartPanel;

    public LaporanPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setOpaque(false);
        JLabel title = new JLabel("Laporan");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        headerRow.add(title, BorderLayout.WEST);

        int tahunNow = LocalDate.now().getYear();
        comboTahun = new JComboBox<>(new String[]{String.valueOf(tahunNow - 1), String.valueOf(tahunNow), String.valueOf(tahunNow + 1)});
        comboTahun.setSelectedItem(String.valueOf(tahunNow));
        comboTahun.addActionListener(e -> reload());
        JPanel comboWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        comboWrap.setOpaque(false);
        comboWrap.add(new JLabel("Periode Tahun: "));
        comboWrap.add(comboTahun);
        headerRow.add(comboWrap, BorderLayout.EAST);

        add(headerRow, BorderLayout.NORTH);

        JPanel middle = new JPanel();
        middle.setOpaque(false);
        middle.setLayout(new BoxLayout(middle, BoxLayout.Y_AXIS));

        JPanel statsRow = new JPanel(new GridLayout(1, 2, 18, 0));
        statsRow.setOpaque(false);
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        statsRow.setPreferredSize(new Dimension(100, 110));

        labelTotalBooking = new JLabel("0");
        RoundedPanel card1 = statCard("Total Booking", labelTotalBooking, Theme.PRIMARY_PURPLE);
        labelTotalPendapatan = new JLabel(FormatUtil.rupiah(0));
        RoundedPanel card2 = statCard("Total Pendapatan", labelTotalPendapatan, Theme.ACCENT_PINK);

        statsRow.add(card1);
        statsRow.add(card2);
        middle.add(statsRow);
        middle.add(Box.createVerticalStrut(20));

        RoundedPanel chartCard = new RoundedPanel(new BorderLayout());
        chartCard.setBgColor(Color.WHITE);
        chartCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        chartCard.setPreferredSize(new Dimension(100, 340));
        chartCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 340));

        JLabel chartTitle = new JLabel("Pendapatan per Bulan");
        chartTitle.setFont(Theme.FONT_SUBTITLE);
        chartTitle.setForeground(Theme.TEXT_DARK);
        chartCard.add(chartTitle, BorderLayout.NORTH);

        chartPanel = new BarChartPanel();
        chartCard.add(chartPanel, BorderLayout.CENTER);
        middle.add(chartCard);

        add(middle, BorderLayout.CENTER);
    }

    private RoundedPanel statCard(String label, JLabel valueLabel, Color color) {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 6));
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        valueLabel.setFont(new Font(Theme.FONT_FAMILY, Font.BOLD, 26));
        valueLabel.setForeground(color);

        JLabel labelL = new JLabel(label);
        labelL.setFont(Theme.FONT_BODY);
        labelL.setForeground(Theme.TEXT_GRAY);

        card.add(valueLabel, BorderLayout.NORTH);
        card.add(labelL, BorderLayout.SOUTH);
        return card;
    }

    public void reload() {
        BookingDAO dao = new BookingDAO();
        labelTotalBooking.setText(String.valueOf(dao.countAll()));
        labelTotalPendapatan.setText(FormatUtil.rupiah(dao.totalPendapatan()));

        int tahun = Integer.parseInt((String) comboTahun.getSelectedItem());
        double[] data = dao.pendapatanPerBulan(tahun);
        chartPanel.setData(data);
    }

    /** Panel grafik batang sederhana (custom painted, tanpa library eksternal). */
    private static class BarChartPanel extends JPanel {
        private double[] data = new double[12];
        private final String[] labels = {"Jan","Feb","Mar","Apr","Mei","Jun","Jul","Agu","Sep","Okt","Nov","Des"};
        private final Color[] colors = {
            Theme.PRIMARY_PURPLE, Theme.ACCENT_PINK, Theme.ACCENT_TEAL, Theme.ACCENT_ORANGE,
            Theme.INFO, Theme.SUCCESS, Theme.PRIMARY_PURPLE, Theme.ACCENT_PINK,
            Theme.ACCENT_TEAL, Theme.ACCENT_ORANGE, Theme.INFO, Theme.SUCCESS
        };

        public BarChartPanel() {
            setOpaque(false);
        }

        public void setData(double[] data) {
            this.data = data;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();
            int bottomPad = 30, topPad = 10;
            int chartH = h - bottomPad - topPad;

            double max = 1;
            for (double v : data) max = Math.max(max, v);

            int n = data.length;
            int gap = 14;
            int barW = Math.max(14, (w - gap * (n + 1)) / n);

            int x = gap;
            for (int i = 0; i < n; i++) {
                int barH = (int) (data[i] / max * chartH);
                int y = topPad + (chartH - barH);
                g2.setColor(colors[i % colors.length]);
                g2.fillRoundRect(x, y, barW, barH, 6, 6);

                g2.setColor(Theme.TEXT_GRAY);
                g2.setFont(Theme.FONT_SMALL);
                FontMetrics fm = g2.getFontMetrics();
                String lbl = labels[i];
                int lblW = fm.stringWidth(lbl);
                g2.drawString(lbl, x + (barW - lblW) / 2, h - 10);

                x += barW + gap;
            }
            g2.dispose();
        }
    }
}
