/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaan.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.npm240611033.perpustakaan.controller.db.ConnectDB;
import org.npm240611033.perpustakaan.model.Buku;

/**
 *
 * @author PCL-B00-00
 */
public class ControllerBuku {

     public boolean simpan(Buku buku)  {
    String sql = "INSERT INTO buku (ISBN, judul, penulis, jmlHalaman, deskripsi) VALUES (?, ?, ?, ?, ?)";
   

   
    try(Connection conn = ConnectDB.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, buku.getISBN());
        ps.setString(2, buku.getJudul());
        ps.setString(3, buku.getPenulis());
        ps.setString(4, buku.getJmlHalaman());
        ps.setString(5, buku.getDeskripsi());

           int rows = ps.executeUpdate();
            return rows > 0;

      

    } catch (SQLException e) {
        System.out.println("Gagal menyimpan data: " + e.getMessage());
        return false;

    } 
}
      public DefaultTableModel loadDataBuku() {
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "ISBN", "Judul", "Penulis", "Halaman", "Deskripsi", "Pilih"}, 0){
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            return columnIndex == 6 ? Boolean.class : String.class;
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return columnIndex == 6; 
        }
    };;

            String sql = "SELECT * FROM buku";

        try (Connection conn = ConnectDB.getConnection();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(sql)){
           
           

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id_buku"),
                    rs.getString("ISBN"),                    
                    rs.getString("judul"),
                    rs.getString("penulis"),
                    rs.getString("jmlHalaman"),
                    rs.getString("deskripsi"),
                    false
                });
            }

        } catch (Exception e) {
    System.out.println("Error (Controller loadDataBuku): " + e.getMessage());
}


        return model;
    }
      public boolean updateBuku(Buku buku) {
    String sql = "UPDATE buku SET ISBN=?, judul=?, penulis=?, jmlHalaman=?, deskripsi=? WHERE id_buku=?";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, buku.getISBN());
        pst.setString(2, buku.getJudul());
        pst.setString(3, buku.getPenulis());
        pst.setString(4, buku.getJmlHalaman());
        pst.setString(5, buku.getDeskripsi());
        pst.setString(6, buku.getIdBuku());
        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error update Buku: " + e.getMessage());
        return false;
    }
}
public boolean deleteBuku(String idBuku) {
    String sql = "DELETE FROM buku WHERE id_buku = ?";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, idBuku);
        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error delete Buku: " + e.getMessage());
        return false;
    }
}
}
