/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.BookDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Book;

/**
 *
 * @author Jainer Acosta
 */
@WebServlet("/BookServlet")
public class BookServlet extends HttpServlet {
    
    private BookDAO dao = new BookDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        List<Book> books = dao.getAllBooks();
        res.setContentType("application/json");
        StringBuilder json = new StringBuilder("[");
        
        
        
        for(int i = 0; i < books.size(); i++){
            Book b = books.get(i);
            String imagen = b.getImagen();
            if(imagen == null || imagen.equals("null") || imagen.isEmpty()){
                imagen = "imagenes/cien_anos_de_soledad.jpg";
            }

            json.append("{")
                .append("\"id\":").append(b.getIdBook()).append(",")
                .append("\"title\":\"").append(b.getTitle()).append("\",")
                .append("\"author\":\"")
                .append(b.getAuthor().getName()).append(" ")
                .append(b.getAuthor().getLastname()).append("\",")
                .append("\"imagen\":\"").append(imagen).append("\"")
                .append("}");
            

            if(i < books.size() - 1) json.append(",");
        }

        json.append("]");
        res.getWriter().print(json.toString());
    }
}