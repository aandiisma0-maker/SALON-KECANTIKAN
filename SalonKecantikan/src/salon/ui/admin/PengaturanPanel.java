package salon.ui.admin;

import salon.dao.AdminDAO;
import salon.model.Admin;
import salon.util.*;

import javax.swing.*;
import java.awt.*;

public class PengaturanPanel extends JPanel {

    private RoundedField fieldNama, fieldUsername;
    private RoundedPasswordField fieldPasswordBaru, fieldKonfirmasi;

    public PengaturanPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JLabel title = new JLabel("Pengaturan Akun Admin");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.TEXT_DARK);
        add(title, BorderLayout.NORTH);

        RoundedPanel card = new RoundedPanel();
        card.setBgColor(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(28, 30, 28, 30));
        card.setPreferredSize(new Dimension(480, 420));
        card.setMaximumSize(new Dimension(480, 420));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel avatarRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        avatarRow.setOpaque(false);
        avatarRow.add(ImageUtil.createLogoBadge(72));
        card.add(avatarRow);
        card.add(Box.createVerticalStrut(14));

        card.add(label("Nama"));
        card.add(Box.createVerticalStrut(6));
        fieldNama = new RoundedField();
        fieldNama.setEditable(false);
        fieldNama.setMaximumSize(new Dimension(1000, 42));
        fieldNama.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldNama);
        card.add(Box.createVerticalStrut(14));

        card.add(label("Username"));
        card.add(Box.createVerticalStrut(6));
        fieldUsername = new RoundedField();
        fieldUsername.setEditable(false);
        fieldUsername.setMaximumSize(new Dimension(1000, 42));
        fieldUsername.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldUsername);
        card.add(Box.createVerticalStrut(14));

        card.add(label("Password Baru"));
        card.add(Box.createVerticalStrut(6));
        fieldPasswordBaru = new RoundedPasswordField(10);
        fieldPasswordBaru.setMaximumSize(new Dimension(1000, 42));
        fieldPasswordBaru.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldPasswordBaru);
        card.add(Box.createVerticalStrut(14));

        card.add(label("Konfirmasi Password Baru"));
        card.add(Box.createVerticalStrut(6));
        fieldKonfirmasi = new RoundedPasswordField(10);
        fieldKonfirmasi.setMaximumSize(new Dimension(1000, 42));
        fieldKonfirmasi.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldKonfirmasi);
        card.add(Box.createVerticalStrut(22));

        RoundedButton simpan = new RoundedButton("UBAH PASSWORD", Theme.PRIMARY_PURPLE);
        simpan.setAlignmentX(Component.LEFT_ALIGNMENT);
        simpan.setMaximumSize(new Dimension(1000, 46));
        simpan.addActionListener(e -> doSimpan());
        card.add(simpan);

        add(card, BorderLayout.CENTER);

        reload();
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_BODY_BOLD);
        l.setForeground(Theme.TEXT_DARK);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    public void reload() {
        Admin a = Session.getAdmin();
        if (a == null) return;
        fieldNama.setText(a.getNama());
        fieldUsername.setText(a.getUsername());
        fieldPasswordBaru.setText("");
        fieldKonfirmasi.setText("");
    }

    private void doSimpan() {
        Admin a = Session.getAdmin();
        if (a == null) return;

        String passBaru = new String(fieldPasswordBaru.getPassword());
        String konfirmasi = new String(fieldKonfirmasi.getPassword());

        if (passBaru.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Password baru wajib diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!passBaru.equals(konfirmasi)) {
            JOptionPane.showMessageDialog(this, "Konfirmasi password tidak sama.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        AdminDAO dao = new AdminDAO();
        if (dao.updatePassword(a.getId(), passBaru)) {
            a.setPassword(passBaru);
            Session.setAdmin(a);
            JOptionPane.showMessageDialog(this, "Password berhasil diubah.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            reload();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah password.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
