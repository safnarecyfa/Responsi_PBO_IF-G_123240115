/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author Lab Informatika
 */
import dao.SupplierDAO;
import model.Supplier;

import java.util.List;

public class SupplierController {
    SupplierDAO dao = new SupplierDAO();
    
    public List<Supplier> getAllData(){
        return dao.getAllData();
    }
    
    public void tambahData(Supplier s){
        dao.insert(s);
    }
    
    public void editData(Supplier s){
        dao.update(s);
    }
    
    public void hapusData(int id){
        dao.delete(id);
    }
    
    public List<Supplier> cariData(String keyword){
        return dao.search(keyword);
    }
}
