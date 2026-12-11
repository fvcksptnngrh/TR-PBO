CREATE DATABASE IF NOT EXISTS db_hotel;
USE db_hotel;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  nama VARCHAR(100) NOT NULL,
  role ENUM('ADMIN','USER') NOT NULL DEFAULT 'USER'
);
CREATE TABLE IF NOT EXISTS kamar (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nomor VARCHAR(10) NOT NULL UNIQUE,
  tipe VARCHAR(40) NOT NULL,
  harga_per_malam DECIMAL(12,2) NOT NULL,
  status ENUM('Tersedia','Terisi','Perawatan') NOT NULL DEFAULT 'Tersedia'
);
CREATE TABLE IF NOT EXISTS tamu (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nama VARCHAR(100) NOT NULL,
  no_hp VARCHAR(20) NOT NULL,
  alamat TEXT
);
CREATE TABLE IF NOT EXISTS reservasi (
  id INT AUTO_INCREMENT PRIMARY KEY,
  kamar_id INT NOT NULL,
  tamu_id INT NOT NULL,
  check_in DATE NOT NULL,
  check_out_rencana DATE NOT NULL,
  check_out_aktual DATE NULL,
  malam INT NOT NULL,
  total_biaya DECIMAL(12,2) NOT NULL,
  status ENUM('Dipesan','Check-in','Selesai','Dibatalkan') NOT NULL DEFAULT 'Dipesan',
  FOREIGN KEY (kamar_id) REFERENCES kamar(id),
  FOREIGN KEY (tamu_id) REFERENCES tamu(id)
);
INSERT IGNORE INTO users(username,password,nama,role) VALUES
('admin','admin123','Administrator','ADMIN'),
('user','user123','Petugas Resepsionis','USER');
INSERT IGNORE INTO kamar(nomor,tipe,harga_per_malam,status) VALUES
('101','Standard',350000,'Tersedia'),('102','Deluxe',550000,'Tersedia'),('201','Suite',900000,'Tersedia');
INSERT INTO tamu(nama,no_hp,alamat)
SELECT 'Andi','081234567890','Salatiga'
WHERE NOT EXISTS (SELECT 1 FROM tamu WHERE no_hp='081234567890');
