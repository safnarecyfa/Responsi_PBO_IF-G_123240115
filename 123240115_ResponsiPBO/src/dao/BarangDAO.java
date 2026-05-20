/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Lab Informatika
 */

import connector.Connector;
import model.Barang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class BarangDAO {
    Connection connection = Connector.getConnection();
    
    public List<Barang> getAllData(){
        List<Barang> list = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM barang";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Barang b = new Barang();
                
                b.setId(rs.getInt("id"));
                b.setNama(rs.getString("nama"));
                b.setKategori(rs.getString("kategori"));
                b.setStok(rs.getString("stok"));
                b.setStatus(rs.getString("status"));
                
                list.add(b);
            }
        }catch (Exception e){
            System.out.println("Error:" + e.getMessage());
        }
        return list;
    }
    
    public void insert(Barang b){
        try{
            String sql = "INSERT INTO barang (nama, kategori, stok, status) VALUES (?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString(1, b.getNama());
            ps.setString(2, b.getKategori());
            ps.setString(3, b.getStok());
            ps.setString(4, b.getStatus());
            
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }
    
    public void delete(int id){
        try{
            String sql = "DELETE FROM barang WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setInt(1, id);
            ps.executeUpdate();
        }catch(Exception e){
            System.out.println("Delete Error: " +e.getMessage());
        }
    }
    
    public void update(Barang b){
        try {
            String sql = "UPDATE barang SET nama=?, kategori=?, stok=?, status=? WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString(1, b.getNama());
            ps.setString(2, b.getKategori());
            ps.setString(3, b.getStok());
            ps.setString(4, b.getStatus());
            ps.setInt(5, b.getId());
            
        }catch (Exception e){
           System.out.println("Update Error: " +e.getMessage()); 
        }
    }
    
    public List<Barang> search(String keyword){
        List<Barang> list = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM barang WHERE nama LIKE ? OR kategori LIKE ? OR stok LIKE ? OR status LIKE?";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
            ps.setString(4, "%" + keyword + "%");
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {                
                Barang b = new Barang();
                
                b.setId(rs.getInt("id"));
                b.setNama(rs.getString("nama"));
                b.setKategori(rs.getString("kategori"));
                b.setStok(rs.getString("stok"));
                b.setStatus(rs.getString("status"));
                
                list.add(b);
            }
            
        }catch (Exception e){
           System.out.println("Search Error: " +e.getMessage()); 
        }
        return list;
    }
}
