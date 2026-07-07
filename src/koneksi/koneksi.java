/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package koneksi;
import java.sql.*;

public class koneksi {
    private Connection conn;
    
    public Connection connect(){
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Koneksi Berhasil");
        } catch (ClassNotFoundException e) {
            System.out.println("Koneksi Gagal " + e);
        }
        String url = "jdbc:mysql://localhost/penjualan";
        try {
            conn = DriverManager.getConnection(url, "root", "");
            System.out.println("Koneksi Database Berhasil");
        } catch (SQLException e) {
            System.out.println("Koneksi Database Gagal " + e);
        }
        return conn;
    }
}
