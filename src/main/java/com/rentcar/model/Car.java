package com.rentcar.model;

import java.math.BigDecimal;

/** Inheritance dan polymorphism: mobil menghitung biaya tanpa diskon motor. */
public class Car extends Vehicle {
    public Car() { setJenis("Mobil"); }
    public Car(int id, String nama, String platNomor, BigDecimal harga, String status) {
        super(id, nama, "Mobil", platNomor, harga, status);
    }
    @Override public BigDecimal hitungBiaya(int hari) {
        return getHargaPerHari().multiply(BigDecimal.valueOf(Math.max(1, hari)));
    }
}
