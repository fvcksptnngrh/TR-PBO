package com.rentcar.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Encapsulation: model transaksi menyimpan seluruh data penyewaan secara private. */
public class Rental {
    private int id;
    private int kendaraanId;
    private int pelangganId;
    private String pelangganNama;
    private String kendaraanNama;
    private LocalDate tanggalSewa;
    private LocalDate tanggalRencanaKembali;
    private LocalDate tanggalKembali;
    private int lamaHari;
    private BigDecimal totalBiaya;
    private String status;

    public Rental() {
    }

    public Rental(int id, int kendaraanId, int pelangganId, LocalDate tanggalSewa,
                  LocalDate tanggalRencanaKembali, LocalDate tanggalKembali,
                  int lamaHari, BigDecimal totalBiaya, String status) {
        this.id = id;
        this.kendaraanId = kendaraanId;
        this.pelangganId = pelangganId;
        this.tanggalSewa = tanggalSewa;
        this.tanggalRencanaKembali = tanggalRencanaKembali;
        this.tanggalKembali = tanggalKembali;
        this.lamaHari = lamaHari;
        this.totalBiaya = totalBiaya;
        this.status = status;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getKendaraanId() { return kendaraanId; }
    public void setKendaraanId(int v) { kendaraanId = v; }
    public int getPelangganId() { return pelangganId; }
    public void setPelangganId(int v) { pelangganId = v; }
    public String getPelangganNama() { return pelangganNama; }
    public void setPelangganNama(String v) { pelangganNama = v; }
    public String getKendaraanNama() { return kendaraanNama; }
    public void setKendaraanNama(String v) { kendaraanNama = v; }
    public LocalDate getTanggalSewa() { return tanggalSewa; }
    public void setTanggalSewa(LocalDate v) { tanggalSewa = v; }
    public LocalDate getTanggalRencanaKembali() { return tanggalRencanaKembali; }
    public void setTanggalRencanaKembali(LocalDate v) { tanggalRencanaKembali = v; }
    public LocalDate getTanggalKembali() { return tanggalKembali; }
    public void setTanggalKembali(LocalDate v) { tanggalKembali = v; }
    public int getLamaHari() { return lamaHari; }
    public void setLamaHari(int v) { lamaHari = v; }
    public BigDecimal getTotalBiaya() { return totalBiaya; }
    public void setTotalBiaya(BigDecimal v) { totalBiaya = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { status = v; }
}
