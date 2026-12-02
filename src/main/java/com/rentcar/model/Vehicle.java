package com.rentcar.model;

import java.math.BigDecimal;

/** Abstraction dan inheritance: kendaraan dasar memiliki aturan biaya abstrak. */
public abstract class Vehicle {
    private int id;
    private String nama;
    private String jenis;
    private String platNomor;
    private BigDecimal hargaPerHari;
    private String status;

    protected Vehicle() {
    }

    protected Vehicle(int id, String nama, String jenis, String platNomor, BigDecimal hargaPerHari, String status) {
        this.id = id;
        this.nama = nama;
        this.jenis = jenis;
        this.platNomor = platNomor;
        this.hargaPerHari = hargaPerHari;
        this.status = status;
    }

    public abstract BigDecimal hitungBiaya(int hari);
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public String getPlatNomor() { return platNomor; }
    public void setPlatNomor(String platNomor) { this.platNomor = platNomor; }
    public BigDecimal getHargaPerHari() { return hargaPerHari; }
    public void setHargaPerHari(BigDecimal hargaPerHari) { this.hargaPerHari = hargaPerHari; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
