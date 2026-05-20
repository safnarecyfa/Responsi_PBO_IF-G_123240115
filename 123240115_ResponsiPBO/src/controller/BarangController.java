/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author Lab Informatika
 */

import dao.BarangDAO;
import model.Barang;

import java.util.List;

public class BarangController {
    BarangDAO dao = new BarangDAO();
    
    public List<Barang> getAllData(){
        return dao.getAllData();
    }
    
    public void tambahData(Barang b){
        dao.insert(b);
    }
    
    public void editData(Barang b){
        dao.update(b);
    }
    
    public void hapusData(int id){
        dao.delete(id);
    }
    
    public List<Barang> cariData(String keyword){
        return dao.search(keyword);
    }
}
