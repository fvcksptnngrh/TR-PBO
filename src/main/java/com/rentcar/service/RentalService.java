package com.rentcar.service;

import com.rentcar.config.DBConnection;
import com.rentcar.dao.RentalDao;
import com.rentcar.dao.VehicleDao;
import com.rentcar.model.Rental;
import com.rentcar.model.Vehicle;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** Abstraction layanan bisnis: sewa dan kembali dijalankan dalam satu transaksi. */
public class RentalService {
    private final VehicleDao vehicleDao;
    private final RentalDao rentalDao;
    public RentalService(VehicleDao vehicleDao, RentalDao rentalDao) { this.vehicleDao = vehicleDao; this.rentalDao = rentalDao; }
    public int hitungHari(LocalDate mulai, LocalDate kembali) { return (int) Math.max(1, ChronoUnit.DAYS.between(mulai, kembali)); }
    public java.math.BigDecimal hitungBiaya(Vehicle vehicle, int hari) { return vehicle.hitungBiaya(hari); }
    public void prosesSewa(int vehicleId, int customerId, LocalDate mulai, LocalDate kembali) throws Exception {
        int hari = hitungHari(mulai, kembali);
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                Vehicle vehicle = vehicleDao.findById(c, vehicleId, true).orElseThrow(() -> new IllegalArgumentException("Kendaraan tidak ditemukan."));
                if (!"Tersedia".equals(vehicle.getStatus())) throw new IllegalArgumentException("Kendaraan sedang disewa.");
                Rental rental = new Rental(); rental.setKendaraanId(vehicleId); rental.setPelangganId(customerId); rental.setTanggalSewa(mulai); rental.setTanggalRencanaKembali(kembali); rental.setLamaHari(hari); rental.setTotalBiaya(vehicle.hitungBiaya(hari));
                rentalDao.save(c, rental);
                vehicleDao.updateStatus(c, vehicleId, "Disewa");
                c.commit();
            } catch (Exception exception) { c.rollback(); throw exception; }
        }
    }
    public void prosesPengembalian(int rentalId) throws Exception {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                Rental rental = rentalDao.findById(c, rentalId, true).orElseThrow(() -> new IllegalArgumentException("Transaksi tidak ditemukan."));
                rentalDao.markReturned(c, rentalId, LocalDate.now());
                vehicleDao.updateStatus(c, rental.getKendaraanId(), "Tersedia");
                c.commit();
            } catch (Exception exception) { c.rollback(); throw exception; }
        }
    }
}
