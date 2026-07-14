package salon;

import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PanelDataLayanan extends JPanel implements MainApp.RefreshablePanel {

    private DefaultTableModel model;
    private JTable table;

    public PanelDataLayanan() {
        setLayout(new BorderLayout());
        setBackground(UIStyle.ABU);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UIStyle.UNGU);
        JLabel judul = new JLabel("DATA LAYANAN", SwingConstants.CENTER);
        judul.setForeground(Color.WHITE);
        judul.setFont(new Font("SansSerif", Font.BOLD, 16));
        judul.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        top.add(judul, BorderLayout.CENTER);

        JPanel kanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        kanan.setOpaque(false);
        JButton btnTambah = UIStyle.tombolOutline("+ Tambah Layanan");
        btnTambah.addActionListener(e -> formLayanan(null, -1));
        JButton btnKembali = UIStyle.tombolOutline("‹ Dashboard");
        btnKembali.addActionListener(e -> MainApp.showPanel(MainApp.DASHBOARD_ADMIN));
        kanan.add(btnTambah);
        kanan.add(btnKembali);
        top.add(kanan, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Nama Layanan", "Harga", "Aksi"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return c == 3; }
        };
        table = new JTable(model);
        table.setRowHeight(30);
        table.getTableHeader().setBackground(UIStyle.UNGU_MUDA);
        table.setFont(UIStyle.FONT_NORMAL);
        table.getColumnModel().getColumn(3).setCellRenderer(new AksiRenderer());
        table.getColumnModel().getColumn(3).setCellEditor(new AksiEditor());
        table.getColumnModel().getColumn(0).setMaxWidth(50);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        add(scroll, BorderLayout.CENTER);
    }

    private void muatData() {
        model.setRowCount(0);
        String sql = "SELECT id, nama, harga FROM layanan ORDER BY nama";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"), rs.getString("nama"),
                        UIStyle.rupiah(rs.getDouble("harga")), "Edit / Hapus"});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat layanan: " + e.getMessage());
        }
    }

    private void formLayanan(String namaLama, int id) {
        JTextField txtNama = new JTextField(namaLama == null ? "" : namaLama);
        JTextField txtHarga = new JTextField();
        if (id != -1) {
            try (Connection conn = Koneksi.getConnection();
                 PreparedStatement ps = conn.prepareStatement("SELECT harga FROM layanan WHERE id=?")) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) txtHarga.setText(String.valueOf((long) rs.getDouble("harga")));
                }
            } catch (SQLException ignored) { }
        }

        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        panel.add(new JLabel("Nama Layanan:"));
        panel.add(txtNama);
        panel.add(new JLabel("Harga (Rp):"));
        panel.add(txtHarga);

        int hasil = JOptionPane.showConfirmDialog(this, panel,
                id == -1 ? "Tambah Layanan" : "Edit Layanan",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (hasil == JOptionPane.OK_OPTION) {
            String nama = txtNama.getText().trim();
            String hargaStr = txtHarga.getText().trim();
            if (nama.isEmpty() || hargaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama dan harga wajib diisi.");
                return;
            }
            double harga;
            try {
                harga = Double.parseDouble(hargaStr);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Harga harus berupa angka.");
                return;
            }
            try (Connection conn = Koneksi.getConnection()) {
                if (id == -1) {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO layanan (nama, harga) VALUES (?, ?)")) {
                        ps.setString(1, nama);
                        ps.setDouble(2, harga);
                        ps.executeUpdate();
                    }
                } else {
                    try (PreparedStatement ps = conn.prepareStatement(
                            "UPDATE layanan SET nama = ?, harga = ? WHERE id = ?")) {
                        ps.setString(1, nama);
                        ps.setDouble(2, harga);
                        ps.setInt(3, id);
                        ps.executeUpdate();
                    }
                }
                muatData();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan layanan: " + e.getMessage());
            }
        }
    }

    private void hapusLayanan(int id) {
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus layanan ini?", "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) return;

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM layanan WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
            muatData();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus (mungkin masih dipakai pada data booking): " + e.getMessage());
        }
    }

    /** Renderer tombol Edit/Hapus pada kolom Aksi. */
    private class AksiRenderer extends JPanel implements javax.swing.table.TableCellRenderer {
        AksiRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 4, 2));
            setOpaque(true);
        }
        @Override
        public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int row, int col) {
            removeAll();
            JButton edit = UIStyle.tombolOutline("Edit");
            JButton hapus = UIStyle.tombolMerah("Hapus");
            add(edit);
            add(hapus);
            return this;
        }
    }

    /** Editor tombol Edit/Hapus pada kolom Aksi. */
    private class AksiEditor extends javax.swing.AbstractCellEditor implements javax.swing.table.TableCellEditor {
        private final JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 2));
        private int idBaris = -1;

        AksiEditor() {
            JButton edit = UIStyle.tombolOutline("Edit");
            JButton hapus = UIStyle.tombolMerah("Hapus");
            edit.addActionListener(e -> {
                fireEditingStopped();
                String nama = (String) model.getValueAt(table.getSelectedRow(), 1);
                formLayanan(nama, idBaris);
            });
            hapus.addActionListener(e -> {
                fireEditingStopped();
                hapusLayanan(idBaris);
            });
            panel.add(edit);
            panel.add(hapus);
        }

        @Override
        public Component getTableCellEditorComponent(JTable t, Object v, boolean sel, int row, int col) {
            idBaris = (int) model.getValueAt(row, 0);
            return panel;
        }

        @Override
        public Object getCellEditorValue() { return "Edit / Hapus"; }
    }

    @Override
    public void refreshData() {
        muatData();
    }
}
