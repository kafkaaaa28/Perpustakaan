/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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
import org.npm240611033.perpustakaan.model.Anggota;

/**
 *
 * @author qiyas
 */
public class ControllerAnggota {
     public boolean simpan(Anggota a) {
        String sql = "INSERT INTO anggota (nama, gender, alamat, no_telepon, email) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getNama());
            ps.setString(2, a.getGender());
            ps.setString(3, a.getAlamat());
            ps.setString(4, a.getNoTelepon());
            ps.setString(5, a.getEmail());

                int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
  public DefaultTableModel loadDataAnggota() {

    DefaultTableModel model = new DefaultTableModel(
        new Object[]{"ID", "Nama", "Email", "Gender", "Alamat", "Telepon", "Pilih"}, 0
    ) {
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            return columnIndex == 6 ? Boolean.class : String.class;
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return columnIndex == 6; 
        }
    };

    String sql = "SELECT id_anggota, nama, email, gender, alamat, no_telepon FROM anggota";

    try (Connection conn = ConnectDB.getConnection();
         Statement stm = conn.createStatement();
         ResultSet rs = stm.executeQuery(sql)) {

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_anggota"),
                rs.getString("nama"),
                rs.getString("email"),
                rs.getString("gender"),
                rs.getString("alamat"),
                rs.getString("no_telepon"),
                false 
            });
        }

    } catch (Exception e) {
        System.out.println("Error (Controller loadDataAnggota): " + e.getMessage());
    }

    return model;
}


public boolean updateAnggota(Anggota a) {
    String sql = "UPDATE anggota SET nama=?, email=?, gender=?, alamat=?, no_telepon=? WHERE id_anggota=?";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, a.getNama());
        pst.setString(2, a.getEmail());
        pst.setString(3, a.getGender());
        pst.setString(4, a.getAlamat());
        pst.setString(5, a.getNoTelepon());
pst.setString(6, a.getIdAnggota());
        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error update anggota: " + e.getMessage());
        return false;
    }
}
public boolean deleteAnggota(String idAnggota) {
    String sql = "DELETE FROM anggota WHERE id_anggota = ?";

    try (Connection conn = ConnectDB.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, idAnggota);
        pst.executeUpdate();
        return true;

    } catch (Exception e) {
        System.out.println("Error delete anggota: " + e.getMessage());
        return false;
    }
}

}
