package salon.ui.customer;

import salon.dao.LayananDAO;
import salon.model.Layanan;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class BookingLayananPanel extends JPanel {

    private final CustomerDashboardFrame parent;
    private JPanel gridPanel;
    private RoundedField searchField;
    private static final Color[] PALETTE = {
        Theme.PRIMARY_PURPLE, Theme.ACCENT_PINK, Theme.ACCENT_TEAL, Theme.ACCENT_ORANGE, Theme.ACCENT_YELLOW, Theme.INFO
    };
    private static final String[] ICONS = {"\uD83D\uDC87", "\u2702", "\uD83D\uDC84", "\uD83D\uDC85", "\uD83E\uDDB6", "\u2728"};

    public BookingLayananPanel(CustomerDashboardFrame parent) {
        this.parent = parent;
        setOpaque(false);
        setLayout(new BorderLayout(0, 18));

        JLabel title = new JLabel("Pilih Layanan");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);

        searchField = new RoundedField();
        searchField.setMaximumSize(new Dimension(320, 40));
        searchField.setPreferredSize(new Dimension(320, 40));
        searchField.setToolTipText("Cari layanan...");
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadData(searchField.getText()); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadData(searchField.getText()); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { loadData(searchField.getText()); }
        });

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(title, BorderLayout.WEST);

        JPanel searchWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchWrap.setOpaque(false);
        JLabel searchIcon = new JLabel("\uD83D\uDD0D  Cari layanan...  ");
        searchWrap.add(searchField);
        header.add(searchWrap, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        gridPanel = new JPanel(new GridLayout(0, 3, 18, 18));
        gridPanel.setOpaque(false);
        add(gridPanel, BorderLayout.CENTER);

        loadData("");
    }

    private void loadData(String keyword) {
        gridPanel.removeAll();
        LayananDAO dao = new LayananDAO();
        List<Layanan> list = keyword.isEmpty() ? dao.getAll() : dao.search(keyword);

        int i = 0;
        for (Layanan l : list) {
            gridPanel.add(buildCard(l, PALETTE[i % PALETTE.length], ICONS[i % ICONS.length]));
            i++;
        }
        if (list.isEmpty()) {
            JLabel empty = new JLabel("Layanan tidak ditemukan.");
            empty.setFont(Theme.FONT_BODY);
            empty.setForeground(Theme.TEXT_GRAY);
            gridPanel.add(empty);
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private JPanel buildCard(Layanan layanan, Color color, String icon) {
        RoundedPanel card = new RoundedPanel(new BorderLayout(0, 10));
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setPreferredSize(new Dimension(100, 190));

        RoundedPanel iconWrap = new RoundedPanel(new BorderLayout());
        iconWrap.setBgColor(color);
        iconWrap.setWithShadow(false);
        iconWrap.setPreferredSize(new Dimension(52, 52));
        iconWrap.setMaximumSize(new Dimension(52, 52));
        JLabel iconLbl = new JLabel(icon, SwingConstants.CENTER);
        iconLbl.setFont(new Font(Theme.FONT_FAMILY, Font.PLAIN, 24));
        iconWrap.add(iconLbl);
        JPanel iconRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        iconRow.setOpaque(false);
        iconRow.add(iconWrap);

        JLabel nama = new JLabel(layanan.getNama());
        nama.setFont(Theme.FONT_SUBTITLE);
        nama.setForeground(Theme.TEXT_DARK);

        JLabel harga = new JLabel(FormatUtil.rupiah(layanan.getHarga()));
        harga.setFont(Theme.FONT_BODY_BOLD);
        harga.setForeground(color.darker());

        JPanel textWrap = new JPanel();
        textWrap.setOpaque(false);
        textWrap.setLayout(new BoxLayout(textWrap, BoxLayout.Y_AXIS));
        textWrap.add(nama);
        textWrap.add(Box.createVerticalStrut(6));
        textWrap.add(harga);

        RoundedButton pilih = new RoundedButton("Pilih Layanan", color);
        pilih.setMaximumSize(new Dimension(1000, 40));
        pilih.addActionListener(e -> {
            BookingDialog dialog = new BookingDialog(parent, layanan);
            dialog.setVisible(true);
        });

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(iconRow, BorderLayout.NORTH);
        top.add(textWrap, BorderLayout.CENTER);

        card.add(top, BorderLayout.CENTER);
        card.add(pilih, BorderLayout.SOUTH);
        return card;
    }
}
