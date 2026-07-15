/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.ConnectionDB;
import model.Author;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jainer Acosta
 */
public class AuthorDAO {
    public boolean addAuthor(Author a){

    String sql = "INSERT INTO authors(name, lastname, nationality, estado) VALUES(?,?,?, 'Disponible')";

    try(Connection conn = ConnectionDB.connect();
        PreparedStatement ps = conn.prepareStatement(sql)){

        ps.setString(1, a.getName());
        ps.setString(2, a.getLastname());
        ps.setString(3, a.getNationality()); 

        ps.executeUpdate();
        return true;

    } catch(Exception e){
        System.out.println("Error: " + e);
        return false;
    }
}
    
    public List <Author> getAllAuthor(){
        
        List<Author>list = new ArrayList<>();
        String sql = "SELECT * FROM authors";
        
    try{
    
        Connection conn = ConnectionDB.connect();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        
        while (rs.next()){
            Author author = new Author();
            author.setIdAuthor(rs.getInt("Id_author"));
            author.setName(rs.getString("name"));
            author.setLastname(rs.getString("lastName"));
            author.setNationality(rs.getString("nationality"));
            author.setEstado(rs.getString("estado"));
            list.add(author);
            
        }
    }catch(Exception e){
        System.out.println("Error al listar los autores" + e);
    }
    return list;
    
    }
    
    public void updateAuthor (Author author){
    
        try(Connection conn = ConnectionDB.connect()){
        
            String sql ="UPDATE authors SET name=?,lastname=?, nationality=? WHERE id_author=?";
            PreparedStatement ps = conn.prepareStatement (sql);
            
            ps.setString(1, author.getName());
            ps.setString(2, author.getLastname());
            ps.setString(3, author.getNationality());
            ps.setInt(4, author.getIdAuthor());
            
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("Error en actualizar" + e);
        }
        
    }
    
    public void deleteAuthor(int id){
        try(Connection conn = ConnectionDB.connect()){
            
            String sql = "UPDATE authors set estado=? WHERE id_author=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, "No disponible");
            ps.setInt(2, id);
            
            int validar = ps.executeUpdate();
            
            if (validar >0){
                System.out.println("Autor desactivado");
            }else{
                System.out.println("Autor no encontrado");
            }
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
    public void toggleAuthor(int id){

        String getEstado = "SELECT estado FROM authors WHERE id_author=?";
        String updateAutor = "UPDATE authors SET estado=? WHERE id_author=?";

        String desactivarLibros = "UPDATE books SET estado='No esta disponible' WHERE id_author=?";
        String activarLibros = "UPDATE books SET estado='Disponible' WHERE id_author=? AND id_book NOT IN (SELECT id_book FROM loans WHERE estado='prestado')";

        try(Connection conn = ConnectionDB.connect()){

            //Obtener estado actual
            PreparedStatement ps1 = conn.prepareStatement(getEstado);
            ps1.setInt(1, id);
            ResultSet rs = ps1.executeQuery();

            if(rs.next()){

                String estadoActual = rs.getString("estado");

                //Cambiar estado correctamente
                String nuevoEstado = estadoActual.equalsIgnoreCase("Disponible")
                        ? "No disponible"
                        : "Disponible";

                PreparedStatement ps2 = conn.prepareStatement(updateAutor);
                ps2.setString(1, nuevoEstado);
                ps2.setInt(2, id);
                ps2.executeUpdate();

                // Propagar a libros
                if(nuevoEstado.equals("No disponible")){
                    PreparedStatement ps3 = conn.prepareStatement(desactivarLibros);
                    ps3.setInt(1, id);
                    ps3.executeUpdate();
                }else{
                    PreparedStatement ps4 = conn.prepareStatement(activarLibros);
                    ps4.setInt(1, id);
                    ps4.executeUpdate();
                }

                System.out.println("Autor y libros actualizados correctamente");
            }

        } catch(Exception e){
            System.out.println("Error: " + e);
        }
    }
    public int countAuthors(){

    int total = 0;

    try(Connection conn = ConnectionDB.connect()){

        String sql = "SELECT COUNT(*) FROM authors";

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            total = rs.getInt(1);
        }

    }catch(Exception e){
        System.out.println(e);
    }

    return total;
}
}
