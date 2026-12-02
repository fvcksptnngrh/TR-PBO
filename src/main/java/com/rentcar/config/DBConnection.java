package com.rentcar.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Encapsulation: konfigurasi koneksi disembunyikan dalam field private. */
public final class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/db_rentcar?useSSL=false&serverTimezone=Asia/Jakarta";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException exception) {
            throw new SQLException("Koneksi database gagal. Pastikan MySQL sudah dijalankan dan database.sql sudah di-import.", exception);
        }
    }
}
