package com.rentcar.model;
import java.math.BigDecimal;
public class Room {
    private int id; private String nomor, tipe, status; private BigDecimal harga;
    public Room() {}
    public Room(int id,String nomor,String tipe,BigDecimal harga,String status){this.id=id;this.nomor=nomor;this.tipe=tipe;this.harga=harga;this.status=status;}
    public int getId(){return id;} public void setId(int v){id=v;} public String getNomor(){return nomor;} public void setNomor(String v){nomor=v;}
    public String getTipe(){return tipe;} public void setTipe(String v){tipe=v;} public BigDecimal getHarga(){return harga;} public void setHarga(BigDecimal v){harga=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public String toString(){return nomor+" - "+tipe+" (Rp "+harga+")";}
}
