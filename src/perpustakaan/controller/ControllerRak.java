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
import org.npm240611033.perpustakaan.model.Rak;

/**
 *
 * @author PCL-B00-00
 */
public class ControllerRak {
   public boolean simpan(Rak rak)  {
    String sql = "INSERT INTO rak (namaRak, lokasi, kategori, kapasitas) VALUES (?, ?, ?, ?)";
   

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, rak.getNamaRak());
        ps.setString(2, rak.getLokasi());
        ps.setString(3, rak.getKategori());
        ps.setInt(4, rak.getKapasitas());

       int rows = ps.executeUpdate();
            return rows > 0;


    } catch (SQLException e) {
        System.out.println("Gagal menyimpan data: " + e.getMessage());
        return false;

    } 
}
   public DefaultTableModel loadDataRak() {
        DefaultTableModel model = new DefaultTableModel(new Object[]{"ID", "Nama_Rak", "Lokasi", "Kategori", "Kapasitas", "Pilih"}, 0)
                {
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            return columnIndex == 5 ? Boolean.class : String.class;
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return columnIndex == 5; 
        }
    };;
            String sql = "SELECT * FROM rak";

        try (Connection conn = ConnectDB.getConnection();
             Statement stm = conn.createStatement();
             ResultSet rs = stm.executeQuery(sql)){
           
           

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id_rak"),
                    rs.getString("namaRak"),                    
                    rs.getString("lokasi"),
                    rs.getString("kategori"),
                    rs.getInt("kapasitas"),
                    false
                });
            }

        } catch (Exception e) {
            System.out.println("Error (Controller loadDataRak)");
        }

        return model;
    }
   public boolean updateRak(Rak rak) {
    String sql = "UPDATE rak SET namaRak=?, lokasi=?, kategori=?, kapasitas=? WHERE id_rak=?";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, rak.getNamaRak());
        pst.setString(2, rak.getLokasi());
        pst.setString(3, rak.getKategori());        
        pst.setInt(4, rak.getKapasitas());
        pst.setString(5, rak.getIdRak());
        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error update Rak: " + e.getMessage());
        return false;
    }
}
   public boolean deleteRak(String idRak) {
    String sql = "DELETE FROM rak WHERE id_rak= ?";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, idRak);
        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error delete Rak: " + e.getMessage());
        return false;
    }
}
}
