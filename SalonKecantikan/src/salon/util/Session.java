package salon.util;

import salon.model.Admin;
import salon.model.Pelanggan;

/** Menyimpan data user/admin yang sedang login (single-session, aplikasi desktop). */
public class Session {
    private static Pelanggan pelangganLogin;
    private static Admin adminLogin;

    public static Pelanggan getPelanggan() { return pelangganLogin; }
    public static void setPelanggan(Pelanggan p) { pelangganLogin = p; }

    public static Admin getAdmin() { return adminLogin; }
    public static void setAdmin(Admin a) { adminLogin = a; }

    public static void clear() {
        pelangganLogin = null;
        adminLogin = null;
    }
}
