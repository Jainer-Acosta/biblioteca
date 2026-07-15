/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.ConnectionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Jainer Acosta
 */
public class StatsDAO {

    private int getCount(String sql){

        int total = 0;

        try(Connection conn = ConnectionDB.connect()){

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                total = rs.getInt(1);
            }

        }catch(Exception e){
            System.out.println("Error stats: " + e);
        }

        return total;
    }

    // 📚 TOTAL LIBROS
    public int totalBooks(){
        return getCount("SELECT COUNT(*) FROM books");
    }

    // 📕 LIBROS PRESTADOS
    public int borrowedBooks(){
        return getCount(
            "SELECT COUNT(*) FROM loans WHERE estado='prestado'"
        );
    }

    // ✅ LIBROS DEVUELTOS
    public int returnedBooks(){
        return getCount(
            "SELECT COUNT(*) FROM loans WHERE estado='devuelto'"
        );
    }

    // 👤 TOTAL USUARIOS
    public int totalUsers(){
        return getCount("SELECT COUNT(*) FROM users");
    }

    // 🔄 USUARIOS CON PRÉSTAMOS
    public int usersWithLoans(){
        return getCount(
            "SELECT COUNT(DISTINCT id_user) FROM loans WHERE estado='prestado'"
        );
    }

    // ✍️ TOTAL AUTORES
    public int totalAuthors(){
        return getCount("SELECT COUNT(*) FROM authors");
    }
}
