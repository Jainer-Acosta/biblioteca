/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.BookDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.util.List;
import model.Author;
import model.Book;

/**
 *
 * @author Jainer Acosta
 */
@MultipartConfig
@WebServlet("/AdminBookServlet")
public class AdminBookServlet extends HttpServlet {

    private BookDAO dao = new BookDAO();
    
    
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        List<Book> books = dao.getAllBooksAdmin();
        res.setContentType("application/json");
        StringBuilder json = new StringBuilder("[");

        for(int i = 0; i < books.size(); i++){
            Book b = books.get(i);

            String authorName = "";
            if(b.getAuthor() != null){
                authorName = b.getAuthor().getName() + " " + b.getAuthor().getLastname();
            }

            json.append("{")
                .append("\"id\":").append(b.getIdBook()).append(",")
                .append("\"title\":\"").append(b.getTitle()).append("\",")
                .append("\"author\":\"").append(authorName).append("\",")
                .append("\"estado\":\"").append(b.getEstado()).append("\"")
                .append("}");

            if(i < books.size()-1) json.append(",");
        }

        json.append("]");
        res.getWriter().print(json.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        String action = req.getParameter("action");

        if("add".equals(action)){
            
            String title = req.getParameter("title");
            String isbn = req.getParameter("isbn");
            String yearStr = req.getParameter("year");
            String authorIdStr = req.getParameter("authorId");

            if(title == null || title.isEmpty() ||
               isbn == null || isbn.isEmpty() ||
               yearStr == null || yearStr.isEmpty() ||
               authorIdStr == null || authorIdStr.isEmpty()){

               res.setStatus(400);
               res.getWriter().print("Todos los campos son obligatorios");
               return;
            }
            
            Part filePart = req.getPart("image");
            if(filePart == null || filePart.getSize() == 0){
                res.setStatus(400);
                res.getWriter().print("La imagen es obligatoria");
                return;
            }
            String contentType = filePart.getContentType();

            if(contentType == null ||
               !(contentType.equals("image/jpeg") ||
                 contentType.equals("image/png") ||
                 contentType.equals("image/webp"))){

                res.setStatus(400);
                res.getWriter().print("Solo JPG, PNG o WEBP");
                return;
            }
            
            String fileName = filePart.getSubmittedFileName();

            String extension = fileName.substring(fileName.lastIndexOf(".")).toLowerCase();

            if(!(extension.equals(".jpg") ||
                 extension.equals(".jpeg") ||
                 extension.equals(".png") ||
                 extension.equals(".webp"))){

                res.setStatus(400);
                res.getWriter().print("Formato inválido");
                return;
            }

           
            

        Book b = new Book();
        b.setTitle(req.getParameter("title"));
        b.setIsbn(req.getParameter("isbn"));
        b.setYear(Integer.parseInt(req.getParameter("year")));
        
        
        

        fileName = System.currentTimeMillis() + "_" + fileName;

        String uploadPath = "C:/library_images";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();

        filePart.write(uploadPath + File.separator + fileName);

        b.setImagen(fileName);
        System.out.println("Ruta real: " + uploadPath);

        Author a = new Author();
        a.setIdAuthor(Integer.parseInt(req.getParameter("authorId")));
        b.setAuthor(a);

        String result = dao.addBook(b);

        res.getWriter().print(result);

        } else if("toggle".equals(action)){
            int id = Integer.parseInt(req.getParameter("id"));
            dao.toggleBook(id);
            res.getWriter().print("OK");
        }
    }
}