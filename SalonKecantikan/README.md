# Aplikasi Booking Salon Kecantikan
Java Swing (JFrame/JPanel) — Project NetBeans — Database MySQL

Aplikasi desktop untuk booking layanan salon kecantikan, terdiri dari 2 sisi:
- **Sisi Pelanggan**: Login, Daftar Akun, Dashboard, Booking Layanan, Riwayat Booking, Pembayaran, Profil.
- **Sisi Admin**: Login Admin, Dashboard Admin, Data Booking (konfirmasi/tolak), Data Layanan (CRUD), Data Pelanggan, Laporan (grafik pendapatan), Pengaturan.

Desain mengikuti wireframe yang diberikan, dengan tema warna **colorful** (ungu `#7C3AED` & pink `#EC4899`) dan logo rambut (`hair.png`) ditampilkan di halaman login.

---

## 1. Persiapan Database

1. Buka **XAMPP / phpMyAdmin / MySQL Workbench**, pastikan service MySQL berjalan.
2. Import file `salon_db.sql` yang sudah disediakan di folder project ini. File ini akan otomatis:
   - Membuat database `salon_db`
   - Membuat semua tabel (`admin`, `pelanggan`, `layanan`, `terapis`, `booking`)
   - Mengisi data contoh (akun admin, 2 akun pelanggan, 6 layanan, 3 terapis, 3 booking contoh)

   Cara cepat lewat terminal:
   ```
   mysql -u root -p < salon_db.sql
   ```

3. Akun default untuk uji coba:
   - **Admin** → username: `admin` / password: `admin123`
   - **Pelanggan** → email: `usera@gmail.com` / password: `123456`

---

## 2. Membuka Project di NetBeans

1. Buka **NetBeans IDE** (disarankan versi 12+ dengan JDK 17 atau lebih baru).
2. Pilih **File → Open Project**, arahkan ke folder `SalonKecantikan` (folder yang berisi `build.xml` dan `nbproject`).
3. NetBeans akan otomatis mengenali ini sebagai **Java Application Project**.

### Tambahkan Driver MySQL Connector/J (WAJIB)
Aplikasi ini butuh driver JDBC untuk konek ke MySQL:

1. Download **MySQL Connector/J** (`mysql-connector-j-8.x.x.jar`) di:
   https://dev.mysql.com/downloads/connector/j/
2. Klik kanan project **SalonKecantikan → Properties → Libraries → Compile tab → Add JAR/Folder**.
3. Pilih file `.jar` yang sudah didownload.
4. (Opsional) Anda juga bisa meletakkan file jar tersebut ke folder `lib/` pada project ini — file `nbproject/project.properties` sudah menyiapkan referensi ke `lib/mysql-connector-j-8.4.0.jar`. Sesuaikan nama file jika versi berbeda.

### Sesuaikan Konfigurasi Koneksi Database
Buka file:
```
src/salon/db/DBConnection.java
```
Sesuaikan `HOST`, `PORT`, `USER`, dan `PASSWORD` dengan konfigurasi MySQL Anda (default: `root` tanpa password, `localhost:3306`).

---

## 3. Menjalankan Aplikasi

- Klik kanan project → **Run**, atau tekan **F6**.
- NetBeans akan menjalankan class `salon.Main` (sudah diatur sebagai Main Class di project properties).
- Halaman **Login Pelanggan** akan muncul pertama kali. Ada tautan untuk **Daftar Akun** dan **Login sebagai Admin Salon**.

---

## 4. Struktur Project

```
SalonKecantikan/
├── build.xml                  # Ant build script (dipakai NetBeans)
├── manifest.mf
├── salon_db.sql                # Script database
├── nbproject/                  # Konfigurasi project NetBeans
├── lib/                        # Taruh mysql-connector-j-x.x.x.jar di sini (opsional)
└── src/salon/
    ├── Main.java                # Entry point aplikasi
    ├── db/DBConnection.java     # Koneksi JDBC ke MySQL
    ├── model/                   # Pelanggan, Admin, Layanan, Terapis, Booking
    ├── dao/                     # PelangganDAO, AdminDAO, LayananDAO, TerapisDAO, BookingDAO
    ├── util/                    # Theme, RoundedButton/Panel/Field, Session, FormatUtil, dll
    ├── resources/logo.png       # Logo rambut (dipakai di layar login)
    └── ui/
        ├── login/                # LoginFrame, RegisterFrame, AdminLoginFrame
        ├── customer/             # CustomerDashboardFrame + panel-panel pelanggan
        └── admin/                # AdminDashboardFrame + panel-panel admin
```

---

## 5. Catatan

- Semua kode sudah dikompilasi & diuji sintaksnya dengan JDK 21 tanpa error, sehingga siap dibuka dan dijalankan langsung di NetBeans (setelah driver MySQL ditambahkan).
- Tampilan menggunakan **pure Java Swing** (JFrame, JPanel, custom-painted rounded components) — tidak memakai NetBeans GUI Builder (`.form`), sehingga kode lebih mudah dibaca/dimodifikasi dan tetap 100% kompatibel dibuka & dijalankan di NetBeans.
- Warna dapat diubah secara terpusat lewat file `src/salon/util/Theme.java`.
- Fitur laporan menampilkan grafik batang pendapatan per bulan (digambar manual dengan Java2D, tanpa library chart eksternal).
