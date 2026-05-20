/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connector;

/**
 *
 * @author Lab Informatika
 */

import java.sql.Connection;
import java.sql.DriverManager;

public class Connector {
    private static Connection connection;
    public static Connection getConnection(){
        try {
            String url = "jdbc:mysql://localhost:3306/inventory_db";
            String user = "root";
            String password = "";
            
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected!");
        } catch (Exception e) {
            System.out.println("Connection failed : " + e.getMessage());
        }
        return connection;
    }
}
