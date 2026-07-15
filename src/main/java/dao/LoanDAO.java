/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.ConnectionDB;
import model.Loan;
import model.User;
import model.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jainer Acosta
 */

public class LoanDAO {

    private boolean Disponibiliadad_Libro(int idBook){
        boolean Disponible = false;


        try{
            Connection conn = ConnectionDB.connect();
            String sql = "SELECT estado FROM books WHERE id_book=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, idBook);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                if(rs.getString("estado").equalsIgnoreCase("Disponible")){
                    Disponible = true;
                }
            }

        } catch(Exception e){
            System.out.println("Error al verificar disponibilidad: " + e);
        }

        return Disponible;
    }
    
    //CREAR PRÉSTAMO
    public void addLoan(Loan loan){

        int idBook = loan.getBook().getIdBook();

        if(!Disponibiliadad_Libro(idBook)){
            throw new RuntimeException("Libro no disponible");
        }

        try{
            Connection conn = ConnectionDB.connect();
            String sql = "INSERT INTO loans(loan_date, return_date, id_user, id_book, estado) VALUES(?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDate(1, new java.sql.Date(loan.getLoanDate().getTime()));
            ps.setDate(2, new java.sql.Date(loan.getReturnDate().getTime()));
            ps.setInt(3, loan.getUser().getIdUser()); // ✅ YA VIENE DEL SERVLET
            ps.setInt(4, idBook);
            ps.setString(5, "prestado");

            ps.executeUpdate();

            actualizar_estado_libro(idBook, "No esta disponible");

        } catch(Exception e){
            throw new RuntimeException("Error al crear préstamo");
        }
    }

   

    //DEVOLVER LIBRO
    public void returnBook(int idLoan){

        String sql = "UPDATE loans SET estado=?, return_date=CURRENT_DATE WHERE id_loan=?";

        try(Connection conn = ConnectionDB.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, "devuelto");
            ps.setInt(2, idLoan);

            int rows = ps.executeUpdate();

            if(rows > 0){

                // Obtener el libro del préstamo
                int idBook = obtener_id_libro(idLoan);

                // Volver a disponible
                actualizar_estado_libro(idBook, "Disponible");

                System.out.println("Libro devuelto");

            } else {
                System.out.println("Préstamo no encontrado");
            }

        } catch(Exception e){
            System.out.println("Error al devolver libro: " + e);
        }
    }

    private int obtener_id_libro(int idLoan){
        int idBook = 0;

        String sql = "SELECT id_book FROM loans WHERE id_loan=?";

        try(Connection conn = ConnectionDB.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, idLoan);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                idBook = rs.getInt("id_book");
            }

        } catch(Exception e){
            System.out.println("Error al obtener libro: " + e);
        }

        return idBook;
    }

    private void actualizar_estado_libro(int idBook, String estado){

        String sql = "UPDATE books SET estado=? WHERE id_book=?";

        try(Connection conn = ConnectionDB.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, estado);
            ps.setInt(2, idBook);

            ps.executeUpdate();

        } catch(Exception e){
            System.out.println("Error al actualizar estado del libro: " + e);
        }
    }
    
    //LISTAR PRÉSTAMOS SOLAMANETE LOS QUE ESTAN EN PRESTADOS
    public List<Loan> getActiveLoans(){

        List<Loan> list = new ArrayList<>();

        String sql = "SELECT l.*, u.name AS user_name, u.lastname, b.title " +
                     "FROM loans l " +
                     "INNER JOIN users u ON l.id_user = u.id_user " +
                     "INNER JOIN books b ON l.id_book = b.id_book " +
                     "WHERE l.estado = 'prestado'";

        try(Connection conn = ConnectionDB.connect();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){

                User user = new User();
                user.setIdUser(rs.getInt("id_user"));
                user.setName(rs.getString("user_name"));
                user.setLastname(rs.getString("lastname"));

                Book book = new Book();
                book.setIdBook(rs.getInt("id_book"));
                book.setTitle(rs.getString("title"));

                Loan loan = new Loan();
                loan.setIdLoan(rs.getInt("id_loan"));
                loan.setLoanDate(rs.getDate("loan_date"));
                loan.setReturnDate(rs.getDate("return_date"));
                loan.setUser(user);
                loan.setBook(book);
                loan.setEstado(rs.getString("estado"));

                list.add(loan);
            }

        } catch(Exception e){
            System.out.println("Error al listar préstamos activos: " + e);
        }

        return list;
    }
    //LISTAR PRÉSTAMOS SOLAMANETE LOS QUE FUERON DEVUELTOS
    public List<Loan> getReturnedLoans(){

        List<Loan> list = new ArrayList<>();

        String sql = "SELECT l.*, u.name AS user_name,u.lastname, b.title " +
                     "FROM loans l " +
                     "INNER JOIN users u ON l.id_user = u.id_user " +
                     "INNER JOIN books b ON l.id_book = b.id_book " +
                     "WHERE l.estado = 'devuelto'";

        try(Connection conn = ConnectionDB.connect();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){

                User user = new User();
                user.setIdUser(rs.getInt("id_user"));
                user.setName(rs.getString("user_name"));
                user.setLastname(rs.getString("lastname"));

                Book book = new Book();
                book.setIdBook(rs.getInt("id_book"));
                book.setTitle(rs.getString("title"));

                Loan loan = new Loan();
                loan.setIdLoan(rs.getInt("id_loan"));
                loan.setLoanDate(rs.getDate("loan_date"));
                loan.setReturnDate(rs.getDate("return_date"));
                loan.setUser(user);
                loan.setBook(book);
                loan.setEstado(rs.getString("estado"));

                list.add(loan);
            }

        } catch(Exception e){
            System.out.println("Error al listar préstamos devueltos: " + e);
        }

        return list;
    }
    
    public List<Loan> getAllLoans(){

    List<Loan> list = new ArrayList<>();

    String sql = """
        SELECT 
            l.id_loan,
            l.loan_date,
            l.return_date,
            l.estado,

            b.id_book,
            b.title,

            u.id_user,
            u.name,
            u.lastname

        FROM loans l
        INNER JOIN books b 
            ON l.id_book = b.id_book

        INNER JOIN users u 
            ON l.id_user = u.id_user
    """;

    try(Connection conn = ConnectionDB.connect()){

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while(rs.next()){

            Loan loan = new Loan();

            // 🔥 DATOS PRÉSTAMO
            loan.setIdLoan(rs.getInt("id_loan"));
            loan.setLoanDate(rs.getDate("loan_date"));
            loan.setReturnDate(rs.getDate("return_date"));
            loan.setEstado(rs.getString("estado"));

            // 🔥 LIBRO
            Book book = new Book();
            book.setIdBook(rs.getInt("id_book"));
            book.setTitle(rs.getString("title"));

            // 🔥 USUARIO
            User user = new User();
            user.setIdUser(rs.getInt("id_user"));

            user.setName(
                rs.getString("name") + " " +
                rs.getString("lastname")
            );

            // 🔥 ASIGNAR
            loan.setBook(book);
            loan.setUser(user);

            list.add(loan);
        }

    } catch(Exception e){
        System.out.println("Error al listar préstamos: " + e);
    }

    return list;
}
    public int countLoans(){

    int total = 0;

    try(Connection conn = ConnectionDB.connect()){

        String sql = "SELECT COUNT(*) FROM loans";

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

public int countActiveLoans(){

    int total = 0;

    try(Connection conn = ConnectionDB.connect()){

        String sql = "SELECT COUNT(*) FROM loans WHERE estado='prestado'";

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

public int countReturnedLoans(){

    int total = 0;

    try(Connection conn = ConnectionDB.connect()){

        String sql = "SELECT COUNT(*) FROM loans WHERE estado='devuelto'";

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
