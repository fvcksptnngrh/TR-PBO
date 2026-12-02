package com.rentcar.dao;

import com.rentcar.config.DBConnection;
import com.rentcar.model.Car;
import com.rentcar.model.Motorcycle;
import com.rentcar.model.Vehicle;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** DAO: seluruh SQL kendaraan terpusat dan model dibuat lewat factory method. */
public class VehicleDao implements CrudDao<Vehicle> {
    private static final String BASE = "SELECT id,nama,jenis,plat_nomor,harga_per_hari,status FROM kendaraan";

    @Override public List<Vehicle> findAll() throws SQLException {
        List<Vehicle> result = new ArrayList<>();
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(BASE + " ORDER BY id DESC"); ResultSet r = p.executeQuery()) {
            while (r.next()) result.add(map(r));
        }
        return result;
    }
    @Override public Optional<Vehicle> findById(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(BASE + " WHERE id=?")) {
            p.setInt(1, id);
            try (ResultSet r = p.executeQuery()) { return r.next() ? Optional.of(map(r)) : Optional.empty(); }
        }
    }
    public Optional<Vehicle> findById(Connection c, int id, boolean lock) throws SQLException {
        String sql = BASE + " WHERE id=?" + (lock ? " FOR UPDATE" : "");
        try (PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            try (ResultSet r = p.executeQuery()) { return r.next() ? Optional.of(map(r)) : Optional.empty(); }
        }
    }
    @Override public void save(Vehicle v) throws SQLException {
        String sql = "INSERT INTO kendaraan(nama,jenis,plat_nomor,harga_per_hari,status) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            fill(p, v, true);
            p.executeUpdate();
        }
    }
    @Override public void update(Vehicle v) throws SQLException {
        String sql = "UPDATE kendaraan SET nama=?,jenis=?,plat_nomor=?,harga_per_hari=? WHERE id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, v.getNama()); p.setString(2, v.getJenis()); p.setString(3, v.getPlatNomor()); p.setBigDecimal(4, v.getHargaPerHari()); p.setInt(5, v.getId()); p.executeUpdate();
        }
    }
    @Override public void delete(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("DELETE FROM kendaraan WHERE id=?")) { p.setInt(1, id); p.executeUpdate(); }
    }
    public void updateStatus(Connection c, int id, String status) throws SQLException {
        try (PreparedStatement p = c.prepareStatement("UPDATE kendaraan SET status=? WHERE id=?")) { p.setString(1, status); p.setInt(2, id); p.executeUpdate(); }
    }
    public int count() throws SQLException { return count(null); }
    public int count(Connection c) throws SQLException {
        boolean close = c == null;
        if (close) c = DBConnection.getConnection();
        try (PreparedStatement p = c.prepareStatement("SELECT COUNT(*) FROM kendaraan"); ResultSet r = p.executeQuery()) { r.next(); return r.getInt(1); }
        finally { if (close) c.close(); }
    }
    private void fill(PreparedStatement p, Vehicle v, boolean insert) throws SQLException { p.setString(1, v.getNama()); p.setString(2, v.getJenis()); p.setString(3, v.getPlatNomor()); p.setBigDecimal(4, v.getHargaPerHari()); if (insert) p.setString(5, "Tersedia"); }
    private Vehicle map(ResultSet r) throws SQLException { return createVehicle(r.getString("jenis"), r.getInt("id"), r.getString("nama"), r.getString("plat_nomor"), r.getBigDecimal("harga_per_hari"), r.getString("status")); }
    private Vehicle createVehicle(String jenis, int id, String nama, String plat, java.math.BigDecimal harga, String status) {
        if ("Motor".equalsIgnoreCase(jenis)) return new Motorcycle(id, nama, plat, harga, status);
        return new Car(id, nama, plat, harga, status);
    }
}
