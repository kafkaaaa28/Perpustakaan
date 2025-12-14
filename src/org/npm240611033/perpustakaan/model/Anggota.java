/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.npm240611033.perpustakaan.model;

import org.npm240611033.perpustakaan.controller.db.ConnectDB;

/**
 *
 * @author PCL-B00-00
 */
public class Anggota {

    private String idAnggota;   
    private String nama;
    private String gender;
    private String alamat;
    private String noTelepon;
    private String email;

    public Anggota() {}

        public Anggota(String nama, String gender,String alamat, String noTelepon, String email) {
        this.nama = nama;
        this.gender = gender;
        this.alamat = alamat;
        this.noTelepon = noTelepon;
        this.email = email;
    }
    
    public Anggota(String idAnggota, String nama, String gender,
                   String alamat, String noTelepon, String email) {
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.gender = gender;
        this.alamat = alamat;
        this.noTelepon = noTelepon;
        this.email = email;
    }

    // getter & setter ID
    public String getIdAnggota() {
        return idAnggota;
    }

    public void setIdAnggota(String idAnggota) {
        this.idAnggota = idAnggota;
    }

    // getter lainnya
    public String getNama() { return nama; }
    public String getGender() { return gender; }
    public String getAlamat() { return alamat; }
    public String getNoTelepon() { return noTelepon; }
    public String getEmail() { return email; }

    // setter lainnya
    public void setNama(String nama) { this.nama = nama; }
    public void setGender(String gender) { this.gender = gender; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }
    public void setEmail(String email) { this.email = email; }
         public String tampilkanDetail() {
    return 
        "Nama : " + nama + "\n" +
        "gender : " + gender + "\n" +
        "Alamat : " + alamat + "\n" +
        "Telepon : " + noTelepon + "\n" +
        "Email : " + email;
}
}

