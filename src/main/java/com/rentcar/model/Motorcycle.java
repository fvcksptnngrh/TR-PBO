package com.rentcar.model;

import java.math.BigDecimal;

/** Inheritance dan polymorphism: motor mendapat diskon 10% untuk minimal 7 hari. */
public class Motorcycle extends Vehicle {
    public Motorcycle() { setJenis("Motor"); }
    public Motorcycle(int id, String nama, String platNomor, BigDecimal harga, String status) {
        super(id, nama, "Motor", platNomor, harga, status);
    }
    @Override public BigDecimal hitungBiaya(int hari) {
        int validDays = Math.max(1, hari);
        BigDecimal total = getHargaPerHari().multiply(BigDecimal.valueOf(validDays));
        return validDays >= 7 ? total.multiply(new BigDecimal("0.90")) : total;
    }
}
