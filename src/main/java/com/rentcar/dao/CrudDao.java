package com.rentcar.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/** Abstraction: kontrak CRUD generik untuk DAO aplikasi. */
public interface CrudDao<T> {
    List<T> findAll() throws SQLException;
    Optional<T> findById(int id) throws SQLException;
    void save(T data) throws SQLException;
    void update(T data) throws SQLException;
    void delete(int id) throws SQLException;
}
