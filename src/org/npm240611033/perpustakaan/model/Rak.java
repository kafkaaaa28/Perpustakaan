/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.npm240611033.perpustakaan.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.npm240611033.perpustakaan.controller.db.ConnectDB;

/**
 *
 * @author ASUS
 */
public class Rak {
    private String idRak;
    private String namaRak;
    private String lokasi;
    private String kategori;
    private int kapasitas;

    public Rak() {};
    
    public Rak(String namaRak, String lokasi, String kategori, int kapasitas) {
        this.namaRak = namaRak;
        this.lokasi = lokasi;
        this.kategori = kategori;
        this.kapasitas = kapasitas;
    }

    public Rak(String idRak, String namaRak, String lokasi, String kategori, int kapasitas) {
        this.idRak = idRak;
        this.namaRak = namaRak;
        this.lokasi = lokasi;
        this.kategori = kategori;
        this.kapasitas = kapasitas;
    }

    public void setIdRak(String idRak) {
        this.idRak = idRak;
    }

    public void setNamaRak(String namaRak) {
        this.namaRak = namaRak;
    }

    public void setLokasi(String lokasi) {
        this.lokasi = lokasi;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setKapasitas(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public String getIdRak() {
        return idRak;
    }

    public String getNamaRak() {
        return namaRak;
    }

    public String getLokasi() {
        return lokasi;
    }

    public String getKategori() {
        return kategori;
    }

    public int getKapasitas() {
        return kapasitas;
    }

  

    public String tampilkanDetail() {
        return 
            "Nama Rak : " + namaRak + "\n" +
            "Lokasi : " + lokasi + "\n" +
            "Kategori : " + kategori + "\n" +
            "Kapasitas : " + kapasitas;
    }
}
