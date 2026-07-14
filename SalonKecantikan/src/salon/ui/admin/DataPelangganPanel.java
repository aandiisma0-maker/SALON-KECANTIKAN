package salon.ui.admin;

import salon.dao.PelangganDAO;
import salon.model.Pelanggan;
import salon.util.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DataPelangganPanel extends JPanel {

    private DefaultTableModel model;
    private JTable table;

    public DataPelangganPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JLabel title = new JLabel("Data Pelanggan");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        add(title, BorderLayout.NORTH);

        RoundedPanel card = new RoundedPanel(new BorderLayout());
        card.setBgColor(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        String[] cols = {"ID", "Nama", "Email", "No. HP"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(38);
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
        RoundedButton hapusBtn = new RoundedButton("Hapus Terpilih", Theme.DANGER);
        hapusBtn.addActionListener(e -> hapusSelected());
        actionRow.add(hapusBtn);
        card.add(actionRow, BorderLayout.SOUTH);

        add(card, BorderLayout.CENTER);
    }

    public void reload() {
        model.setRowCount(0);
        PelangganDAO dao = new PelangganDAO();
        List<Pelanggan> list = dao.getAll();
        for (Pelanggan p : list) {
            model.addRow(new Object[]{p.getId(), p.getNama(), p.getEmail(), p.getNoHp()});
        }
    }

    private void hapusSelected() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pelanggan terlebih dahulu.", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int id = (int) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus pelanggan \"" + model.getValueAt(row, 1) + "\"?\n" +
                        "Semua riwayat booking pelanggan ini juga akan terhapus.",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            PelangganDAO dao = new PelangganDAO();
            if (dao.delete(id)) {
                reload();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus pelanggan.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
