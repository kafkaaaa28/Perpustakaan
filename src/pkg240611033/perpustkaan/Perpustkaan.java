/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pkg240611033.perpustkaan;

import java.sql.Connection;
import org.npm240611033.perpustakaan.controller.db.ConnectDB;
import org.npm240611033.perpustakaan.model.Anggota;
import org.npm240611033.perpustakaan.model.Buku;
import org.npm240611033.perpustakaan.model.Rak;

/**
 *
 * @author PCL-B00-00
 */
public class Perpustkaan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
             System.out.println("--- Percobaan Koneksi Database ---");
        ConnectDB db = new ConnectDB();
 
        Connection conn = ConnectDB.getConnection(); 
        
        // Cek apakah koneksi berhasil (conn tidak null)
        if (conn != null) {
            System.out.println("Status:terhubung ke database!");
        
        } else {
            System.err.println("Status:TIDAK terhubung ke database.");
        }
        
    }
    
}
