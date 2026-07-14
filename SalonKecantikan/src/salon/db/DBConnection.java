package salon.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Kelas koneksi ke database MySQL (salon_db).
 * Sesuaikan HOST, PORT, USER, PASSWORD jika konfigurasi MySQL Anda berbeda.
 *
 * PENTING: Tambahkan library "MySQL Connector/J" (mysql-connector-j-x.x.x.jar)
 * ke project NetBeans Anda:
 *   Klik kanan project -> Properties -> Libraries -> Add JAR/Folder
 * Download di: https://dev.mysql.com/downloads/connector/j/
 */
public class DBConnection {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DB_NAME = "salon_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // sesuaikan dengan password MySQL Anda

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
            + "?useSSL=false&serverTimezone=Asia/Jakarta&allowPublicKeyRetrieval=true";

    private static Connection connection;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL tidak ditemukan. Tambahkan mysql-connector-j ke library project.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Gagal konek ke database: " + e.getMessage());
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
