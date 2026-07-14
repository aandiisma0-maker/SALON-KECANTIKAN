package salon.ui.customer;

import salon.dao.BookingDAO;
import salon.dao.TerapisDAO;
import salon.model.Booking;
import salon.model.Layanan;
import salon.model.Terapis;
import salon.util.*;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class BookingDialog extends JDialog {

    private final Layanan layanan;
    private JComboBox<String> comboTanggalHari, comboTanggalBulan, comboTanggalTahun;
    private JComboBox<String> comboJam;
    private JComboBox<Terapis> comboTerapis;
    private JLabel labelTotal;

    public BookingDialog(Frame owner, Layanan layanan) {
        super(owner, "Detail Booking", true);
        this.layanan = layanan;
        setSize(430, 560);
        setLocationRelativeTo(owner);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        RoundedPanel card = new RoundedPanel();
        card.setBgColor(Color.WHITE);
        card.setWithShadow(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(26, 30, 26, 30));

        JLabel title = new JLabel("DETAIL BOOKING");
        title.setFont(Theme.FONT_HEADING);
        title.setForeground(Theme.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(title);
        card.add(Box.createVerticalStrut(18));

        card.add(sectionLabel("Layanan"));
        JLabel namaLayanan = new JLabel(layanan.getNama());
        namaLayanan.setFont(Theme.FONT_SUBTITLE);
        namaLayanan.setForeground(Theme.PRIMARY_PURPLE);
        namaLayanan.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(namaLayanan);
        card.add(Box.createVerticalStrut(16));

        card.add(sectionLabel("Tanggal"));
        JPanel tanggalRow = new JPanel();
        tanggalRow.setOpaque(false);
        tanggalRow.setLayout(new BoxLayout(tanggalRow, BoxLayout.X_AXIS));
        tanggalRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        tanggalRow.setMaximumSize(new Dimension(1000, 36));

        String[] hariArr = new String[31];
        for (int i = 0; i < 31; i++) hariArr[i] = String.format("%02d", i + 1);
        comboTanggalHari = new JComboBox<>(hariArr);

        String[] bulanArr = {"01-Jan","02-Feb","03-Mar","04-Apr","05-Mei","06-Jun","07-Jul","08-Agu","09-Sep","10-Okt","11-Nov","12-Des"};
        comboTanggalBulan = new JComboBox<>(bulanArr);

        int tahunNow = LocalDate.now().getYear();
        String[] tahunArr = {String.valueOf(tahunNow), String.valueOf(tahunNow + 1)};
        comboTanggalTahun = new JComboBox<>(tahunArr);

        LocalDate now = LocalDate.now();
        comboTanggalHari.setSelectedIndex(now.getDayOfMonth() - 1);
        comboTanggalBulan.setSelectedIndex(now.getMonthValue() - 1);

        tanggalRow.add(comboTanggalHari);
        tanggalRow.add(Box.createHorizontalStrut(6));
        tanggalRow.add(comboTanggalBulan);
        tanggalRow.add(Box.createHorizontalStrut(6));
        tanggalRow.add(comboTanggalTahun);
        card.add(tanggalRow);
        card.add(Box.createVerticalStrut(16));

        card.add(sectionLabel("Jam"));
        String[] jamArr = {"09:00","10:00","11:00","12:00","13:00","14:00","15:00","16:00","17:00","18:00"};
        comboJam = new JComboBox<>(jamArr);
        comboJam.setAlignmentX(Component.LEFT_ALIGNMENT);
        comboJam.setMaximumSize(new Dimension(1000, 36));
        card.add(comboJam);
        card.add(Box.createVerticalStrut(16));

        card.add(sectionLabel("Terapis"));
        List<Terapis> terapisList = new TerapisDAO().getAll();
        Terapis any = new Terapis(0, "Any (Bebas)");
        comboTerapis = new JComboBox<>();
        comboTerapis.addItem(any);
        for (Terapis t : terapisList) comboTerapis.addItem(t);
        comboTerapis.setAlignmentX(Component.LEFT_ALIGNMENT);
        comboTerapis.setMaximumSize(new Dimension(1000, 36));
        card.add(comboTerapis);
        card.add(Box.createVerticalStrut(20));

        RoundedPanel totalCard = new RoundedPanel(new BorderLayout());
        totalCard.setBgColor(Theme.ACCENT_PINK_LIGHT);
        totalCard.setWithShadow(false);
        totalCard.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
        totalCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        totalCard.setMaximumSize(new Dimension(1000, 60));
        JLabel totalTitle = new JLabel("Total Pembayaran");
        totalTitle.setFont(Theme.FONT_SMALL);
        totalTitle.setForeground(Theme.TEXT_GRAY);
        labelTotal = new JLabel(FormatUtil.rupiah(layanan.getHarga()));
        labelTotal.setFont(Theme.FONT_SUBTITLE);
        labelTotal.setForeground(Theme.ACCENT_PINK);
        JPanel totalTextWrap = new JPanel();
        totalTextWrap.setOpaque(false);
        totalTextWrap.setLayout(new BoxLayout(totalTextWrap, BoxLayout.Y_AXIS));
        totalTextWrap.add(totalTitle);
        totalTextWrap.add(labelTotal);
        totalCard.add(totalTextWrap, BorderLayout.WEST);
        card.add(totalCard);
        card.add(Box.createVerticalStrut(22));

        RoundedButton pesan = new RoundedButton("PESAN SEKARANG", Theme.PRIMARY_PURPLE);
        pesan.setAlignmentX(Component.LEFT_ALIGNMENT);
        pesan.setMaximumSize(new Dimension(1000, 46));
        pesan.addActionListener(e -> doPesan());
        card.add(pesan);
        card.add(Box.createVerticalStrut(10));

        RoundedButton batal = new RoundedButton("BATAL", Theme.TEXT_GRAY);
        batal.setAlignmentX(Component.LEFT_ALIGNMENT);
        batal.setMaximumSize(new Dimension(1000, 40));
        batal.addActionListener(e -> dispose());
        card.add(batal);

        setContentPane(card);
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_BODY_BOLD);
        l.setForeground(Theme.TEXT_DARK);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        return l;
    }

    private void doPesan() {
        if (Session.getPelanggan() == null) {
            JOptionPane.showMessageDialog(this, "Sesi login tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String hari = (String) comboTanggalHari.getSelectedItem();
        String bulanLabel = (String) comboTanggalBulan.getSelectedItem();
        String bulan = bulanLabel.substring(0, 2);
        String tahun = (String) comboTanggalTahun.getSelectedItem();
        String tanggal = tahun + "-" + bulan + "-" + hari;

        String jam = (String) comboJam.getSelectedItem();
        Terapis terapis = (Terapis) comboTerapis.getSelectedItem();

        Booking b = new Booking();
        b.setUserId(Session.getPelanggan().getId());
        b.setLayananId(layanan.getId());
        b.setTanggal(tanggal);
        b.setJam(jam);
        b.setTerapis(terapis.getId() == 0 ? "Any" : terapis.getNama());
        b.setStatus("Menunggu Konfirmasi");
        b.setTotal(layanan.getHarga());

        BookingDAO dao = new BookingDAO();
        if (dao.insert(b)) {
            JOptionPane.showMessageDialog(this,
                    "Booking berhasil dibuat!\nStatus: Menunggu Konfirmasi dari admin salon.",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal membuat booking. Coba lagi.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
