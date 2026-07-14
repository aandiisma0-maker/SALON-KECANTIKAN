package salon.dao;

import salon.db.DBConnection;
import salon.model.Booking;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    private static final String BASE_SELECT =
        "SELECT b.*, p.nama AS nama_user, l.nama AS nama_layanan " +
        "FROM booking b " +
        "JOIN pelanggan p ON b.user_id = p.id " +
        "JOIN layanan l ON b.layanan_id = l.id ";

    public boolean insert(Booking b) {
        String sql = "INSERT INTO booking (user_id, layanan_id, tanggal, jam, terapis, status, total) " +
                     "VALUES (?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, b.getUserId());
            ps.setInt(2, b.getLayananId());
            ps.setString(3, b.getTanggal());
            ps.setString(4, b.getJam());
            ps.setString(5, b.getTerapis());
            ps.setString(6, b.getStatus());
            ps.setDouble(7, b.getTotal());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Booking> getByUser(int userId) {
        List<Booking> list = new ArrayList<>();
        String sql = BASE_SELECT + " WHERE b.user_id = ? ORDER BY b.id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Booking> getAll() {
        List<Booking> list = new ArrayList<>();
        String sql = BASE_SELECT + " ORDER BY b.id DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Booking> getByStatus(String status) {
        List<Booking> list = new ArrayList<>();
        String sql = BASE_SELECT + " WHERE b.status = ? ORDER BY b.id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE booking SET status = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int countAll() {
        String sql = "SELECT COUNT(*) FROM booking";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double totalPendapatan() {
        String sql = "SELECT COALESCE(SUM(total),0) FROM booking WHERE status = 'Selesai' OR status = 'Dikonfirmasi'";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /** Total pendapatan per bulan (12 bulan terakhir), untuk grafik laporan. */
    public double[] pendapatanPerBulan(int tahun) {
        double[] hasil = new double[12];
        String sql = "SELECT MONTH(STR_TO_DATE(tanggal, '%Y-%m-%d')) AS bln, COALESCE(SUM(total),0) AS jml " +
                     "FROM booking WHERE YEAR(STR_TO_DATE(tanggal, '%Y-%m-%d')) = ? " +
                     "AND (status = 'Selesai' OR status = 'Dikonfirmasi') GROUP BY bln";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, tahun);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int bln = rs.getInt("bln");
                    if (bln >= 1 && bln <= 12) hasil[bln - 1] = rs.getDouble("jml");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }

    private Booking map(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setId(rs.getInt("id"));
        b.setUserId(rs.getInt("user_id"));
        b.setNamaUser(rs.getString("nama_user"));
        b.setLayananId(rs.getInt("layanan_id"));
        b.setNamaLayanan(rs.getString("nama_layanan"));
        b.setTanggal(rs.getString("tanggal"));
        b.setJam(rs.getString("jam"));
        b.setTerapis(rs.getString("terapis"));
        b.setStatus(rs.getString("status"));
        b.setTotal(rs.getDouble("total"));
        b.setDibuatPada(rs.getString("dibuat_pada"));
        return b;
    }
}
