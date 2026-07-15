/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.ConnectionDB;
import model.Book;
import model.Author;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jainer Acosta
 */
public class BookDAO {

    public String addBook(Book book){

    int idAuthor = book.getAuthor().getIdAuthor();

    if(!authorValido(idAuthor)){
        return "Autor no existe o está inactivo";
    }

    try{
        Connection conn = ConnectionDB.connect();
        String sql = "INSERT INTO books(title, isbn, year, id_author, estado, imagen) VALUES(?,?,?,?, 'Disponible',?)";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, book.getTitle());
        ps.setString(2, book.getIsbn());
        ps.setInt(3, book.getYear());
        ps.setInt(4, idAuthor);
        ps.setString(5, book.getImagen());

        ps.executeUpdate();

        return "OK";

    } catch(Exception e){
        return "Error al insertar libro";
    }
}

    public List<Book> getAllBooks(){
        List<Book> list = new ArrayList<>();

        String sql = "SELECT b.*, a.id_author, a.name, a.lastname FROM books b INNER JOIN authors a ON b.id_author = a.id_author WHERE b.estado = 'Disponible'";
        
        try(Connection conn = ConnectionDB.connect();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){
            
            System.out.println("Conexión: " + conn);
            while(rs.next()){
                Author author = new Author();
                author.setIdAuthor(rs.getInt("id_author"));
                author.setName(rs.getString("name"));
                author.setLastname(rs.getString("lastname"));

                Book book = new Book();
                book.setIdBook(rs.getInt("id_book"));
                book.setTitle(rs.getString("title"));
                book.setIsbn(rs.getString("isbn"));
                book.setYear(rs.getInt("year"));
                book.setAuthor(author);
                book.setImagen(rs.getString("imagen"));
                book.setEstado(rs.getString("estado"));
                
                list.add(book);
                
            }System.out.println("Filas encontradas en DAO: " + list.size());

        } catch(Exception e){
            System.out.println("Error al listar libros: " + e);
        }

        return list;
    }
    
    public void deleteBook(int id){
    
        try{
            Connection conn = ConnectionDB.connect();
            String sql = "UPDATE books SET estado=? WHERE id_book=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "No esta disponible");
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0){
                System.out.println("Libro marcado como no disponible");
            } else {
                System.out.println("Libro no encontrado");
            }

        } catch(Exception e){
            System.out.println("Error: " + e);
        }
    }
    public List<Book> getAllBooksAdmin(){
       List<Book> list = new ArrayList<>();

       String sql = "SELECT b.*, a.id_author, a.name, a.lastname FROM books b INNER JOIN authors a ON b.id_author = a.id_author;";

        try(Connection conn = ConnectionDB.connect();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){
                Author author = new Author();
                author.setIdAuthor(rs.getInt("id_author"));
                author.setName(rs.getString("name"));
                author.setLastname(rs.getString("lastname"));

                Book book = new Book();
                book.setIdBook(rs.getInt("id_book"));
                book.setTitle(rs.getString("title"));
                book.setIsbn(rs.getString("isbn"));
                book.setYear(rs.getInt("year"));
                book.setAuthor(author);
                book.setImagen(rs.getString("imagen"));
                book.setEstado(rs.getString("estado"));

                list.add(book);
            }

        } catch(Exception e){
            System.out.println("Error admin libros: " + e);
        }

        return list;
    }
    
    public void toggleBook(int id){

        String sql = "UPDATE books SET estado = IF(estado='Disponible','No esta disponible','Disponible') WHERE id_book=?";

        try(Connection conn = ConnectionDB.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Estado del libro actualizado");

        } catch(Exception e){
            System.out.println("Error: " + e);
        }
    }
    
    private boolean authorValido(int idAuthor){

        String sql = "SELECT estado FROM authors WHERE id_author=?";

        try(Connection conn = ConnectionDB.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, idAuthor);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getString("estado").equalsIgnoreCase("Disponible");
            }

        } catch(Exception e){
            System.out.println("Error validando autor: " + e);
        }

        return false;
    }

    public int countBooks(){

    int total = 0;

    try(Connection conn = ConnectionDB.connect()){

        String sql = "SELECT COUNT(*) FROM books";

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

public int countAvailableBooks(){

    int total = 0;

    try(Connection conn = ConnectionDB.connect()){

        String sql = "SELECT COUNT(*) FROM books WHERE estado='Disponible'";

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

    public int countBorrowedBooks(){

        int total = 0;

        try(Connection conn = ConnectionDB.connect()){

            String sql = "SELECT COUNT(*) FROM books WHERE estado='No esta disponible'";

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
    public List<String[]> getTopBooks(){

    List<String[]> list = new ArrayList<>();

    String sql = """
        SELECT b.title, COUNT(*) as total
        FROM loans l
        JOIN books b ON l.id_book = b.id_book
        GROUP BY b.title
        ORDER BY total DESC
        LIMIT 5
    """;

    try(Connection conn = ConnectionDB.connect()){

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while(rs.next()){

            String title = rs.getString("title");
            String total = rs.getString("total");

            list.add(new String[]{title, total});
        }

    }catch(Exception e){
        System.out.println(e);
    }

    return list;
}
}