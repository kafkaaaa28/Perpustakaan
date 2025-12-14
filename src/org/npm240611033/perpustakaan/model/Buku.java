/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.npm240611033.perpustakaan.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.npm240611033.perpustakaan.controller.db.ConnectDB;

/**
 *
 * @author PCL-B00-00
 */
public class Buku {
    private String idBuku;
    private String ISBN;
    private String judul;
    private String penulis;
    private String jmlHalaman;
    private String Deskripsi;

    public Buku() {}

    public Buku(String idBuku, String ISBN, String judul, String penulis, String jmlHalaman, String Deskripsi) {
        this.idBuku = idBuku;
        this.ISBN = ISBN;
        this.judul = judul;
        this.penulis = penulis;
        this.jmlHalaman = jmlHalaman;
        this.Deskripsi = Deskripsi;
    }
    
    
    public Buku( String ISBN, String judul, String penulis, String jmlHalaman, String Deskripsi) {
        this.ISBN = ISBN;
        this.judul = judul;
        this.penulis = penulis;
        this.jmlHalaman = jmlHalaman;
        this.Deskripsi = Deskripsi;
    }

    public String getIdBuku() {
        return idBuku;
    }




    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getJmlHalaman() {
        return jmlHalaman;
    }

    public void setJmlHalaman(String jmlHalaman) {
        this.jmlHalaman = jmlHalaman;
    }

    public String getDeskripsi() {
        return Deskripsi;
    }

    public void setIdBuku(String idBuku) {
        this.idBuku = idBuku;
    }

    public void setDeskripsi(String Deskripsi) {
        this.Deskripsi = Deskripsi;
    }
     
 public String tampilkanDetail() {
    return 
        "ISBN : " + ISBN + "\n" +
        "Judul : " + judul + "\n" +
        "Penulis : " + penulis + "\n" +
        "Jumlah Halaman : " + jmlHalaman + "\n" +
        "Deskripsi : " + Deskripsi;
}

    
}
