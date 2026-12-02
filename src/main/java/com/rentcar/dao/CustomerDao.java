package com.rentcar.dao;

import com.rentcar.config.DBConnection;
import com.rentcar.model.Customer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** DAO: operasi pelanggan memakai PreparedStatement dan resource otomatis. */
public class CustomerDao implements CrudDao<Customer> {
    private static final String BASE = "SELECT id,nama,no_hp,alamat FROM pelanggan";
    @Override public List<Customer> findAll() throws SQLException { List<Customer> list = new ArrayList<>(); try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(BASE + " ORDER BY id DESC"); ResultSet r = p.executeQuery()) { while (r.next()) list.add(map(r)); } return list; }
    @Override public Optional<Customer> findById(int id) throws SQLException { try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(BASE + " WHERE id=?")) { p.setInt(1, id); try (ResultSet r = p.executeQuery()) { return r.next() ? Optional.of(map(r)) : Optional.empty(); } } }
    @Override public void save(Customer x) throws SQLException { try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("INSERT INTO pelanggan(nama,no_hp,alamat) VALUES(?,?,?)")) { fill(p, x); p.executeUpdate(); } }
    @Override public void update(Customer x) throws SQLException { try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("UPDATE pelanggan SET nama=?,no_hp=?,alamat=? WHERE id=?")) { fill(p, x); p.setInt(4, x.getId()); p.executeUpdate(); } }
    @Override public void delete(int id) throws SQLException { try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("DELETE FROM pelanggan WHERE id=?")) { p.setInt(1, id); p.executeUpdate(); } }
    public int count() throws SQLException { try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("SELECT COUNT(*) FROM pelanggan"); ResultSet r = p.executeQuery()) { r.next(); return r.getInt(1); } }
    private void fill(PreparedStatement p, Customer x) throws SQLException { p.setString(1, x.getNama()); p.setString(2, x.getNoHp()); p.setString(3, x.getAlamat()); }
    private Customer map(ResultSet r) throws SQLException { return new Customer(r.getInt("id"), r.getString("nama"), r.getString("no_hp"), r.getString("alamat")); }
}
