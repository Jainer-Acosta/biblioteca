package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
    public static void main(String[] args) {
        
        try {
            Connection conn = ConnectionDB.connect();
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");

            while (rs.next()) {
                System.out.println("Usuario: " + rs.getString("name"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}