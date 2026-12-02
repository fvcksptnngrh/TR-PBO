package com.rentcar.dao;

import com.rentcar.config.DBConnection;
import com.rentcar.model.Rental;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** DAO: query transaksi, riwayat, dan operasi yang dipakai service. */
public class RentalDao implements CrudDao<Rental> {
    private static final String JOIN = "SELECT p.id,p.kendaraan_id,p.pelanggan_id,pl.nama pelanggan,k.nama kendaraan,p.tanggal_sewa,p.tanggal_rencana_kembali,p.tanggal_kembali,p.lama_hari,p.total_biaya,p.status FROM penyewaan p JOIN pelanggan pl ON p.pelanggan_id=pl.id JOIN kendaraan k ON p.kendaraan_id=k.id";
    @Override public List<Rental> findAll() throws SQLException { List<Rental> list = new ArrayList<>(); try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(JOIN + " ORDER BY p.id DESC"); ResultSet r = p.executeQuery()) { while (r.next()) list.add(map(r)); } return list; }
    public List<Rental> findByStatus(String status) throws SQLException { List<Rental> list = new ArrayList<>(); try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(JOIN + " WHERE p.status=? ORDER BY p.id DESC")) { p.setString(1, status); try (ResultSet r = p.executeQuery()) { while (r.next()) list.add(map(r)); } } return list; }
    @Override public Optional<Rental> findById(int id) throws SQLException { try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(JOIN + " WHERE p.id=?")) { p.setInt(1, id); try (ResultSet r = p.executeQuery()) { return r.next() ? Optional.of(map(r)) : Optional.empty(); } } }
    public Optional<Rental> findById(Connection c, int id, boolean lock) throws SQLException { try (PreparedStatement p = c.prepareStatement(JOIN + " WHERE p.id=?" + (lock ? " FOR UPDATE" : ""))) { p.setInt(1, id); try (ResultSet r = p.executeQuery()) { return r.next() ? Optional.of(map(r)) : Optional.empty(); } } }
    @Override public void save(Rental r) throws SQLException { try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("INSERT INTO penyewaan(kendaraan_id,pelanggan_id,tanggal_sewa,tanggal_rencana_kembali,lama_hari,total_biaya,status) VALUES(?,?,?,?,?,?,'Disewa')")) { p.setInt(1,r.getKendaraanId()); p.setInt(2,r.getPelangganId()); p.setDate(3,Date.valueOf(r.getTanggalSewa())); p.setDate(4,Date.valueOf(r.getTanggalRencanaKembali())); p.setInt(5,r.getLamaHari()); p.setBigDecimal(6,r.getTotalBiaya()); p.executeUpdate(); } }
    public void save(Connection c, Rental r) throws SQLException { try (PreparedStatement p = c.prepareStatement("INSERT INTO penyewaan(kendaraan_id,pelanggan_id,tanggal_sewa,tanggal_rencana_kembali,lama_hari,total_biaya,status) VALUES(?,?,?,?,?,?,'Disewa')")) { p.setInt(1,r.getKendaraanId()); p.setInt(2,r.getPelangganId()); p.setDate(3,Date.valueOf(r.getTanggalSewa())); p.setDate(4,Date.valueOf(r.getTanggalRencanaKembali())); p.setInt(5,r.getLamaHari()); p.setBigDecimal(6,r.getTotalBiaya()); p.executeUpdate(); } }
    public void markReturned(Connection c, int id, LocalDate date) throws SQLException { try (PreparedStatement p = c.prepareStatement("UPDATE penyewaan SET status='Dikembalikan',tanggal_kembali=? WHERE id=? AND status='Disewa'")) { p.setDate(1,Date.valueOf(date)); p.setInt(2,id); if (p.executeUpdate() == 0) throw new SQLException("Transaksi tidak ditemukan atau sudah dikembalikan."); } }
    @Override public void update(Rental r) throws SQLException { throw new UnsupportedOperationException("Transaksi dikelola oleh RentalService."); }
    @Override public void delete(int id) throws SQLException { throw new UnsupportedOperationException("Transaksi tidak dihapus dari aplikasi."); }
    public int count() throws SQLException { try (Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM penyewaan"); ResultSet r=p.executeQuery()) { r.next(); return r.getInt(1); } }
    public int countActive() throws SQLException { try (Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM penyewaan WHERE status='Disewa'"); ResultSet r=p.executeQuery()) { r.next(); return r.getInt(1); } }
    public java.math.BigDecimal returnedIncome() throws SQLException { try (Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT COALESCE(SUM(total_biaya),0) FROM penyewaan WHERE status='Dikembalikan'"); ResultSet r=p.executeQuery()) { r.next(); return r.getBigDecimal(1); } }
    private Rental map(ResultSet r) throws SQLException { Rental x=new Rental(); x.setId(r.getInt("id")); x.setKendaraanId(r.getInt("kendaraan_id")); x.setPelangganId(r.getInt("pelanggan_id")); x.setPelangganNama(r.getString("pelanggan")); x.setKendaraanNama(r.getString("kendaraan")); x.setTanggalSewa(r.getDate("tanggal_sewa").toLocalDate()); x.setTanggalRencanaKembali(r.getDate("tanggal_rencana_kembali").toLocalDate()); Date back=r.getDate("tanggal_kembali"); x.setTanggalKembali(back == null ? null : back.toLocalDate()); x.setLamaHari(r.getInt("lama_hari")); x.setTotalBiaya(r.getBigDecimal("total_biaya")); x.setStatus(r.getString("status")); return x; }
}
