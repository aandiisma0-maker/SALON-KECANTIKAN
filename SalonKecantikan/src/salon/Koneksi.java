package salon;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Kelas untuk mengelola koneksi ke database MySQL "salon_db".
 * Pastikan MySQL Connector/J (mysql-connector-j-x.x.x.jar) sudah
 * ditambahkan ke Libraries project NetBeans.
 */
public class Koneksi {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB_NAME = "salon_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // sesuaikan dengan password MySQL Anda

    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
            + "?useSSL=false&serverTimezone=Asia/Makassar&allowPublicKeyRetrieval=true";

    private static Connection connection;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Driver MySQL tidak ditemukan.\n"
                    + "Tambahkan mysql-connector-j.jar ke Libraries project NetBeans.",
                    "Kesalahan Driver", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Gagal terhubung ke database salon_db.\n"
                    + "Pastikan MySQL sudah menyala dan database sudah dibuat.\n\n"
                    + "Detail: " + e.getMessage(),
                    "Kesalahan Koneksi", JOptionPane.ERROR_MESSAGE);
        }
        return connection;
    }
}
