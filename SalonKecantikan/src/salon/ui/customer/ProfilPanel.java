package salon.ui.customer;

import salon.dao.PelangganDAO;
import salon.model.Pelanggan;
import salon.util.*;

import javax.swing.*;
import java.awt.*;

public class ProfilPanel extends JPanel {

    private RoundedField fieldNama, fieldEmail, fieldHp;
    private RoundedPasswordField fieldPasswordBaru;

    public ProfilPanel() {
        setOpaque(false);
        setLayout(new BorderLayout(0, 16));

        JLabel title = new JLabel("Profil Saya");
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

        card.add(label("Nama Lengkap"));
        card.add(Box.createVerticalStrut(6));
        fieldNama = new RoundedField();
        fieldNama.setMaximumSize(new Dimension(1000, 42));
        fieldNama.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldNama);
        card.add(Box.createVerticalStrut(14));

        card.add(label("Email"));
        card.add(Box.createVerticalStrut(6));
        fieldEmail = new RoundedField();
        fieldEmail.setEditable(false);
        fieldEmail.setMaximumSize(new Dimension(1000, 42));
        fieldEmail.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldEmail);
        card.add(Box.createVerticalStrut(14));

        card.add(label("No. HP"));
        card.add(Box.createVerticalStrut(6));
        fieldHp = new RoundedField();
        fieldHp.setMaximumSize(new Dimension(1000, 42));
        fieldHp.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldHp);
        card.add(Box.createVerticalStrut(14));

        card.add(label("Password Baru (kosongkan jika tidak diubah)"));
        card.add(Box.createVerticalStrut(6));
        fieldPasswordBaru = new RoundedPasswordField(10);
        fieldPasswordBaru.setMaximumSize(new Dimension(1000, 42));
        fieldPasswordBaru.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(fieldPasswordBaru);
        card.add(Box.createVerticalStrut(22));

        RoundedButton simpan = new RoundedButton("SIMPAN PERUBAHAN", Theme.PRIMARY_PURPLE);
        simpan.setAlignmentX(Component.LEFT_ALIGNMENT);
        simpan.setMaximumSize(new Dimension(1000, 46));
        simpan.addActionListener(e -> doSimpan());
        card.add(simpan);

        add(card, BorderLayout.CENTER);
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_BODY_BOLD);
        l.setForeground(Theme.TEXT_DARK);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    public void reload() {
        Pelanggan p = Session.getPelanggan();
        if (p == null) return;
        fieldNama.setText(p.getNama());
        fieldEmail.setText(p.getEmail());
        fieldHp.setText(p.getNoHp());
        fieldPasswordBaru.setText("");
    }

    private void doSimpan() {
        Pelanggan p = Session.getPelanggan();
        if (p == null) return;

        String nama = fieldNama.getText().trim();
        String hp = fieldHp.getText().trim();
        String passBaru = new String(fieldPasswordBaru.getPassword());

        if (nama.isEmpty() || hp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan No. HP wajib diisi.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        p.setNama(nama);
        p.setNoHp(hp);
        if (!passBaru.isEmpty()) {
            p.setPassword(passBaru);
        }

        PelangganDAO dao = new PelangganDAO();
        if (dao.update(p)) {
            Session.setPelanggan(p);
            JOptionPane.showMessageDialog(this, "Profil berhasil diperbarui.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            fieldPasswordBaru.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal memperbarui profil.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
