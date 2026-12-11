# HotelStay — Sistem Manajemen Hotel

Aplikasi desktop Java 17 berbasis Swing, JDBC, MySQL, dan Maven untuk mengelola operasional hotel.

## Menjalankan

1. Pastikan JDK 17, Maven, dan MySQL tersedia.
2. Jalankan seluruh isi `database.sql` pada MySQL. Script membuat database `db_hotel` dan data awal.
3. Sesuaikan koneksi di `src/main/java/com/rentcar/config/DBConnection.java` bila password MySQL berbeda.
4. Jalankan `mvn clean compile`, lalu `mvn exec:java`.

## Akun awal

- Admin: `admin` / `admin123`
- User: `user` / `user123`

## Hak akses

- `ADMIN`: CRUD kamar, tamu, reservasi, dan user; dapat check-in/check-out.
- `USER`: hanya membaca dashboard, kamar, tamu, reservasi, dan riwayat.

## Fitur

- Login dan autentikasi role.
- Dashboard total kamar, kamar tersedia, reservasi aktif, dan pendapatan.
- CRUD kamar dan tamu.
- Reservasi dengan perhitungan biaya otomatis berdasarkan jumlah malam.
- Check-in dan check-out dengan pembaruan status kamar.
- CRUD akun pengguna khusus admin.
- Riwayat reservasi.
