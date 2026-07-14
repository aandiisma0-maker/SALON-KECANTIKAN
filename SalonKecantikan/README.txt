========================================================
APLIKASI BOOKING SALON KECANTIKAN (Java Swing + MySQL)
Project NetBeans siap dibuka & dijalankan langsung
========================================================

Struktur project ini sudah dalam format project NetBeans (Ant/J2SE),
jadi Anda TIDAK perlu membuat project baru atau copy-paste file satu
per satu. Cukup buka folder ini langsung dari NetBeans.

--------------------------------------------------------
LANGKAH 1 - SIAPKAN DATABASE
--------------------------------------------------------
1. Nyalakan MySQL (XAMPP / Laragon / MySQL Server, dll).
2. Import file database/salon_db.sql lewat phpMyAdmin, MySQL
   Workbench, atau terminal:
       mysql -u root -p < database/salon_db.sql
   Ini otomatis membuat database "salon_db" beserta tabel & data contoh.

--------------------------------------------------------
LANGKAH 2 - TAMBAHKAN DRIVER MYSQL (SATU-SATUNYA FILE MANUAL)
--------------------------------------------------------
Karena driver MySQL adalah file pihak ketiga yang harus diunduh dari
situs resmi MySQL, file ini tidak bisa disertakan otomatis dalam paket.
Ikuti folder "lib/BACA_INI.txt" untuk instruksi lengkap, ringkasnya:

1. Download driver di: https://dev.mysql.com/downloads/connector/j/
   (pilih "Platform Independent")
2. Ekstrak, cari file seperti "mysql-connector-j-9.x.x.jar"
3. Copy ke folder lib/ pada project ini, lalu UBAH NAMA filenya
   menjadi persis:  mysql-connector-j.jar

Setelah ini, classpath project SUDAH otomatis mengarah ke file
tersebut (sudah dikonfigurasi di nbproject/project.properties),
tidak perlu setting apapun lagi di NetBeans.

--------------------------------------------------------
LANGKAH 3 - BUKA & JALANKAN DI NETBEANS
--------------------------------------------------------
1. Buka NetBeans -> File -> Open Project -> pilih folder
   "SalonKecantikan" ini (folder yang berisi file build.xml).
2. Klik kanan project -> Clean and Build (agar build-impl.xml
   dan referensi library dibuat ulang oleh NetBeans).
3. Tekan F6 (Run Project), atau klik tombol Run (▶) hijau.
4. Aplikasi langsung terbuka di layar Login Pelanggan dengan logo
   salon.

--------------------------------------------------------
KONFIGURASI KONEKSI DATABASE (jika perlu diubah)
--------------------------------------------------------
Buka file src/salon/Koneksi.java, sesuaikan bila MySQL Anda berbeda:
   - USER      : root                (default XAMPP)
   - PASSWORD  : ""                  (kosong, default XAMPP)
   - HOST/PORT : localhost:3306

--------------------------------------------------------
AKUN CONTOH UNTUK LOGIN
--------------------------------------------------------
  PELANGGAN
    Email    : usera@gmail.com
    Password : 123456

  ADMIN
    Username : admin
    Password : admin123

--------------------------------------------------------
ALUR APLIKASI (sesuai wireframe)
--------------------------------------------------------
A. Sisi Pelanggan:
   Login -> Dashboard -> Pilih Layanan -> Detail Booking (pesan) ->
   Riwayat Booking

B. Sisi Admin:
   Login Admin -> Dashboard Admin -> Data Booking (klik 2x baris)
   -> Detail Booking (Konfirmasi/Selesai/Tolak)
   Dashboard Admin juga punya menu Data Layanan (tambah/edit/hapus),
   Data Pelanggan, dan Laporan (grafik & total pendapatan per bulan).

--------------------------------------------------------
STRUKTUR FOLDER PROJECT
--------------------------------------------------------
SalonKecantikan/
 |- build.xml                  <- script build NetBeans
 |- manifest.mf
 |- nbproject/                 <- konfigurasi project NetBeans
 |    |- project.xml
 |    |- project.properties
 |- lib/
 |    |- BACA_INI.txt          <- instruksi driver MySQL
 |    |- mysql-connector-j.jar <- (Anda tambahkan sendiri, lihat Langkah 2)
 |- src/salon/                 <- seluruh source code aplikasi
 |    |- resources/hair.png    <- logo salon
 |    |- *.java
 |- database/salon_db.sql      <- skrip database
 |- README.txt                 <- panduan ini

--------------------------------------------------------
Tema warna: ungu (#7E57C2), ungu tua (#2D2A4A), pink (#F8BBD0),
logo salon menggunakan gambar hair.png sesuai permintaan.
========================================================
