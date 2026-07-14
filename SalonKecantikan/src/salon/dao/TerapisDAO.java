package salon.dao;

import salon.db.DBConnection;
import salon.model.Terapis;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TerapisDAO {

    public List<Terapis> getAll() {
        List<Terapis> list = new ArrayList<>();
        String sql = "SELECT * FROM terapis ORDER BY nama ASC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Terapis(rs.getInt("id"), rs.getString("nama")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
