package salon;

/**
 * Menyimpan data sesi berjalan (user login, layanan dipilih, booking dipilih)
 * agar bisa diakses antar panel dalam satu aplikasi (CardLayout).
 */
public class Session {
    // data pelanggan yang login
    public static int userId = -1;
    public static String userNama = "";
    public static String userEmail = "";

    // data admin yang login
    public static boolean adminLogin = false;
    public static String adminNama = "";

    // layanan yang sedang dipilih pelanggan untuk booking
    public static int layananId = -1;
    public static String layananNama = "";
    public static double layananHarga = 0;

    // booking yang sedang dilihat detailnya (sisi admin)
    public static int bookingId = -1;

    public static void resetUser() {
        userId = -1;
        userNama = "";
        userEmail = "";
    }

    public static void resetAdmin() {
        adminLogin = false;
        adminNama = "";
    }
}
