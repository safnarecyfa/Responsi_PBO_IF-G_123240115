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
import model.Supplier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class SupplierDAO {
        Connection connection = Connector.getConnection();
    
    public List<Supplier> getAllData(){
        List<Supplier> list = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM supplier";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Supplier s = new Supplier();
                
                s.setId(rs.getInt("id"));
                s.setNama(rs.getString("nama"));
                s.setKontak(rs.getString("kontak"));
                s.setAlamat(rs.getString("alamat"));
                
                list.add(s);
            }
        }catch (Exception e){
            System.out.println("Error:" + e.getMessage());
        }
    return list;
    }    
    
    public void insert(Supplier s){
        try{
            String sql = "INSERT INTO supplier (nama, kontak, alamat) VALUES (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString(1, s.getNama());
            ps.setString(2, s.getKontak());
            ps.setString(3, s.getAlamat());
            
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }
    
    public void delete(int id){
        try{
            String sql = "DELETE FROM supplier WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setInt(1, id);
            ps.executeUpdate();
        }catch(Exception e){
            System.out.println("Delete Error: " +e.getMessage());
        }
    }
    
    public void update(Supplier s){
        try {
            String sql = "UPDATE supplier SET nama=?, kontak=?, alamat=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString(1, s.getNama());
            ps.setString(2, s.getKontak());
            ps.setString(3, s.getAlamat());
            ps.setInt(4, s.getId());
            
        }catch (Exception e){
           System.out.println("Update Error: " +e.getMessage()); 
        }
    }
    
    public List<Supplier> search(String keyword){
        List<Supplier> list = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM supplier WHERE nama LIKE ? OR kontak LIKE ? OR alamat LIKE ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ps.setString(3, "%" + keyword + "%");
          
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {                
                Supplier s = new Supplier();
                
                s.setId(rs.getInt("id"));
                s.setNama(rs.getString("nama"));
                s.setKontak(rs.getString("kontak"));
                s.setAlamat(rs.getString("alamat"));
                
                list.add(s);
            }
            
        }catch (Exception e){
           System.out.println("Search Error: " +e.getMessage()); 
        }
        return list;
    }
}