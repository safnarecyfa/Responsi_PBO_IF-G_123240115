/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author Lab Informatika
 */

import dao.UserDAO;

public class LoginController {
    UserDAO dao = new UserDAO();
    
    public boolean login(String username, String password){
        return dao.login(username, password);
    }
}
