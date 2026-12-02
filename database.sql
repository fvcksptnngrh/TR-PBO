CREATE DATABASE IF NOT EXISTS db_rentcar;
USE db_rentcar;

CREATE TABLE IF NOT EXISTS kendaraan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nama VARCHAR(100) NOT NULL,
  jenis VARCHAR(30) NOT NULL,
  plat_nomor VARCHAR(20) NOT NULL UNIQUE,
  harga_per_hari DECIMAL(12,2) NOT NULL,
  status ENUM('Tersedia','Disewa') NOT NULL DEFAULT 'Tersedia'
);

CREATE TABLE IF NOT EXISTS pelanggan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nama VARCHAR(100) NOT NULL,
  no_hp VARCHAR(20) NOT NULL,
  alamat TEXT
);

CREATE TABLE IF NOT EXISTS penyewaan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  kendaraan_id INT NOT NULL,
  pelanggan_id INT NOT NULL,
  tanggal_sewa DATE NOT NULL,
  tanggal_rencana_kembali DATE NOT NULL,
  tanggal_kembali DATE NULL,
  lama_hari INT NOT NULL,
  total_biaya DECIMAL(12,2) NOT NULL,
  status ENUM('Disewa','Dikembalikan') NOT NULL DEFAULT 'Disewa',
  FOREIGN KEY (kendaraan_id) REFERENCES kendaraan(id),
  FOREIGN KEY (pelanggan_id) REFERENCES pelanggan(id)
);

INSERT IGNORE INTO kendaraan (nama,jenis,plat_nomor,harga_per_hari,status) VALUES
('Toyota Avanza','Mobil','H 1234 AB',350000,'Tersedia'),
('Honda Brio','Mobil','H 2345 CD',300000,'Tersedia'),
('Honda Vario 160','Motor','H 3456 EF',100000,'Tersedia');
INSERT INTO pelanggan (nama,no_hp,alamat)
SELECT 'Andi','081234567890','Salatiga'
WHERE NOT EXISTS (SELECT 1 FROM pelanggan WHERE no_hp='081234567890');
