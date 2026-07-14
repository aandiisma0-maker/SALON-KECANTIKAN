-- =====================================================
-- DATABASE: salon_db
-- Aplikasi Booking Salon Kecantikan (Java Swing - NetBeans)
-- =====================================================

CREATE DATABASE IF NOT EXISTS salon_db;
USE salon_db;

-- -----------------------------------------------------
-- Tabel admin (login sisi pengelola salon)
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS admin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

INSERT INTO admin (nama, username, password) VALUES
('Admin Salon', 'admin', 'admin123');

-- -----------------------------------------------------
-- Tabel pelanggan (login sisi pengguna)
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS pelanggan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    no_hp VARCHAR(20),
    password VARCHAR(100) NOT NULL,
    dibuat_pada TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO pelanggan (nama, email, no_hp, password) VALUES
('User A', 'usera@gmail.com', '081234567890', '123456'),
('User B', 'userb@gmail.com', '081234567891', '123456');

-- -----------------------------------------------------
-- Tabel layanan salon
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS layanan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    harga DOUBLE NOT NULL
);

INSERT INTO layanan (nama, harga) VALUES
('Hair Spa', 100000),
('Potong Rambut', 75000),
('Creambath', 85000),
('Manicure', 60000),
('Pedicure', 65000),
('Facial Wajah', 120000);

-- -----------------------------------------------------
-- Tabel terapis
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS terapis (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL
);

INSERT INTO terapis (nama) VALUES
('Sinta'), ('Rina'), ('Dewi');

-- -----------------------------------------------------
-- Tabel booking
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS booking (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    layanan_id INT NOT NULL,
    tanggal VARCHAR(20) NOT NULL,   -- format yyyy-MM-dd
    jam VARCHAR(10) NOT NULL,
    terapis VARCHAR(100),
    status VARCHAR(30) NOT NULL DEFAULT 'Menunggu Konfirmasi', -- Menunggu Konfirmasi / Dikonfirmasi / Selesai / Ditolak
    total DOUBLE NOT NULL DEFAULT 0,
    dibuat_pada TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES pelanggan(id) ON DELETE CASCADE,
    FOREIGN KEY (layanan_id) REFERENCES layanan(id)
);

-- contoh data booking
INSERT INTO booking (user_id, layanan_id, tanggal, jam, terapis, status, total) VALUES
(1, 1, CONCAT(YEAR(CURDATE()), '-', LPAD(MONTH(CURDATE()), 2, '0'), '-22'), '10:00', 'Sinta', 'Dikonfirmasi', 100000),
(2, 2, CONCAT(YEAR(CURDATE()), '-', LPAD(MONTH(CURDATE()), 2, '0'), '-22'), '13:00', 'Rina', 'Menunggu Konfirmasi', 75000),
(1, 3, CONCAT(YEAR(CURDATE()), '-', LPAD(MONTH(CURDATE()), 2, '0'), '-15'), '15:00', 'Dewi', 'Selesai', 85000);
