# RentCar — Sistem Penyewaan Kendaraan

Aplikasi desktop Java 17 untuk tugas akhir Pemrograman Berorientasi Objek Kelompok 5. Teknologi yang digunakan adalah Swing, JDBC, MySQL, dan Maven.

## Menjalankan di VS Code

1. Pastikan JDK 17, Maven, dan MySQL sudah terpasang.
2. Jalankan MySQL, lalu buka `database.sql` di MySQL Workbench atau client MySQL. Script membuat database `db_rentcar` dan tiga tabel yang diperlukan.
3. Jika konfigurasi MySQL berbeda, ubah konstanta `USER`, `PASSWORD`, atau URL di `src/main/java/com/rentcar/config/DBConnection.java`.
4. Buka folder project ini di VS Code.
5. Di terminal VS Code jalankan:

```text
mvn clean compile
mvn exec:java
```

Alternatifnya, buka `src/main/java/com/rentcar/Main.java` dan jalankan melalui Java Extension Pack.

## Fitur

- Dashboard jumlah kendaraan, pelanggan, seluruh transaksi, dan transaksi aktif.
- CRUD kendaraan dan pelanggan.
- Validasi input wajib, harga, nomor HP, tanggal, dan plat nomor unik.
- Transaksi sewa dengan pengecekan kendaraan tersedia serta perhitungan biaya otomatis.
- Pengembalian kendaraan dalam transaksi database; status kendaraan kembali menjadi `Tersedia`.
- Riwayat transaksi dengan filter `Semua`, `Disewa`, dan `Dikembalikan`, serta total pendapatan transaksi yang sudah dikembalikan.
- Form edit kendaraan tidak mengizinkan perubahan status secara manual.

## Penerapan konsep OOP

- **Encapsulation:** `Vehicle`, `Car`, `Motorcycle`, `Customer`, dan `Rental` memakai field `private`, constructor, getter, dan setter.
- **Inheritance:** `Car extends Vehicle` dan `Motorcycle extends Vehicle`.
- **Polymorphism:** `Vehicle.hitungBiaya(int hari)` adalah method abstrak yang dioverride oleh `Car` dan `Motorcycle`. `RentalService` memanggil method ini tanpa bergantung pada jenis kendaraan. Motor mendapat diskon 10% untuk minimal 7 hari.
- **Abstraction:** `Vehicle` adalah abstract class dan `CrudDao<T>` adalah interface generik.
- **Factory method:** `VehicleDao.createVehicle(...)` membuat `Car` atau `Motorcycle` berdasarkan nilai kolom `jenis`.
- **Separation of concerns:** SQL berada di `dao`, aturan bisnis berada di `RentalService`, validasi berada di `Validator`, dan tampilan berada di `view`.

## Struktur tabel database

Database: `db_rentcar`.

- `kendaraan`: `id`, `nama`, `jenis`, `plat_nomor`, `harga_per_hari`, `status`.
- `pelanggan`: `id`, `nama`, `no_hp`, `alamat`.
- `penyewaan`: `id`, `kendaraan_id`, `pelanggan_id`, `tanggal_sewa`, `tanggal_rencana_kembali`, `tanggal_kembali`, `lama_hari`, `total_biaya`, `status`.

Skema tabel dan nama kolom dipertahankan sesuai `database.sql`.
