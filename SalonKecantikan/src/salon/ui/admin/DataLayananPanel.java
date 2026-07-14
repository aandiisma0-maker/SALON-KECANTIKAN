package salon.ui.admin;

import salon.dao.LayananDAO;
import salon.model.Layanan;
import salon.util.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DataLayananPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;

    public DataLayananPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setOpaque(false);
        JLabel title = new JLabel("Data Layanan");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        headerRow.add(title, BorderLayout.WEST);

        RoundedButton tambah = new RoundedButton("+ Tambah Layanan", Theme.ACCENT_PINK);
        tambah.addActionListener(e -> showForm(null));
        JPanel btnWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        btnWrap.setOpaque(false);
        btnWrap.add(tambah);
        headerRow.add(btnWrap, BorderLayout.EAST);

        add(headerRow, BorderLayout.NORTH);

        RoundedPanel card = new RoundedPanel(new BorderLayout());
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        String[] cols = {"ID", "Nama Layanan", "Harga", "Aksi"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(42);
        table.setFont(Theme.FONT_BODY);
        table.setGridColor(Theme.BORDER_LIGHT);
        table.getTableHeader().setFont(Theme.FONT_BODY_BOLD);
        table.getTableHeader().setBackground(Theme.BG_LIGHT);
        table.setSelectionBackground(Theme.ACCENT_PINK_LIGHT);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(null);
        card.add(scroll, BorderLayout.CENTER);

        JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        actionRow.setOpaque(false);
        RoundedButton editBtn = new RoundedButton("Edit Terpilih", Theme.PRIMARY_PURPLE);
        editBtn.addActionListener(e -> editSelected());
        RoundedButton hapusBtn = new RoundedButton("Hapus Terpilih", Theme.DANGER);
        hapusBtn.addActionListener(e -> hapusSelected());
        actionRow.add(editBtn);
        actionRow.add(hapusBtn);
        card.add(actionRow, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    public void reload() {
        model.setRowCount(0);
        LayananDAO dao = new LayananDAO();
        List<Layanan> list = dao.getAll();
        for (Layanan l : list) {
            model.addRow(new Object[]{l.getId(), l.getNama(), FormatUtil.rupiah(l.getHarga()), ""});
        }
    }

    private void editSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih layanan terlebih dahulu.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        Layanan l = new Layanan();
        l.setId(id);
        l.setNama((String) model.getValueAt(row, 1));
        String hargaStr = ((String) model.getValueAt(row, 2)).replace("Rp ", "").replace(".", "").replace(",", "");
        l.setHarga(Double.parseDouble(hargaStr));
        showForm(l);
    }

    private void hapusSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih layanan terlebih dahulu.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus layanan \"" + model.getValueAt(row, 1) + "\"?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            LayananDAO dao = new LayananDAO();
            if (dao.delete(id)) {
                reload();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus. Layanan mungkin masih dipakai di booking.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showForm(Layanan existing) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this),
                existing == null ? "Tambah Layanan" : "Edit Layanan", true);
        dialog.setSize(380, 300);
        dialog.setLocationRelativeTo(this);

        RoundedPanel card = new RoundedPanel();
        card.setBgColor(Color.WHITE);
        card.setWithShadow(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(24, 26, 24, 26));

        JLabel title = new JLabel(existing == null ? "Tambah Layanan" : "Edit Layanan");
        title.setFont(Theme.FONT_HEADING);
        title.setForeground(Theme.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(title);
        card.add(Box.createVerticalStrut(18));

        JLabel labelNama = new JLabel("Nama Layanan");
        labelNama.setFont(Theme.FONT_BODY_BOLD);
        labelNama.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(labelNama);
        card.add(Box.createVerticalStrut(6));
        RoundedField fieldNama = new RoundedField();
        fieldNama.setMaximumSize(new Dimension(1000, 40));
        fieldNama.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (existing != null) fieldNama.setText(existing.getNama());
        card.add(fieldNama);
        card.add(Box.createVerticalStrut(14));

        JLabel labelHarga = new JLabel("Harga (Rp)");
        labelHarga.setFont(Theme.FONT_BODY_BOLD);
        labelHarga.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(labelHarga);
        card.add(Box.createVerticalStrut(6));
        RoundedField fieldHarga = new RoundedField();
        fieldHarga.setMaximumSize(new Dimension(1000, 40));
        fieldHarga.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (existing != null) fieldHarga.setText(String.valueOf((long) existing.getHarga()));
        card.add(fieldHarga);
        card.add(Box.createVerticalStrut(20));

        RoundedButton simpan = new RoundedButton("SIMPAN", Theme.PRIMARY_PURPLE);
        simpan.setAlignmentX(Component.LEFT_ALIGNMENT);
        simpan.setMaximumSize(new Dimension(1000, 42));
        simpan.addActionListener(e -> {
            String nama = fieldNama.getText().trim();
            String hargaStr = fieldHarga.getText().trim();
            if (nama.isEmpty() || hargaStr.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Semua field wajib diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            double harga;
            try {
                harga = Double.parseDouble(hargaStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Harga harus berupa angka.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            LayananDAO dao = new LayananDAO();
            Layanan l = existing == null ? new Layanan() : existing;
            l.setNama(nama);
            l.setHarga(harga);
            boolean ok = existing == null ? dao.insert(l) : dao.update(l);
            if (ok) {
                reload();
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Gagal menyimpan data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        card.add(simpan);

        dialog.setContentPane(card);
        dialog.setVisible(true);
    }
}
