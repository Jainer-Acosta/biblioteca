/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.AuthorDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Author;

/**
 *
 * @author Jainer Acosta
 */
@WebServlet("/AdminAuthorServlet")
public class AdminAuthorServlet extends HttpServlet {

    private AuthorDAO dao = new AuthorDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        List<Author> authors = dao.getAllAuthor();

        res.setContentType("application/json");
        StringBuilder json = new StringBuilder("[");

        for (int i = 0; i < authors.size(); i++) {
            Author a = authors.get(i);

            json.append("{")
                .append("\"id\":").append(a.getIdAuthor()).append(",")
                .append("\"name\":\"").append(a.getName()).append("\",")
                .append("\"lastname\":\"").append(a.getLastname()).append("\",")
                .append("\"nationality\":\"").append(a.getNationality()).append("\",")    
                .append("\"estado\":\"").append(a.getEstado()).append("\"")
                .append("}");

            if (i < authors.size() - 1) json.append(",");
        }

        json.append("]");
        res.getWriter().print(json.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String action = req.getParameter("action");

        if("add".equals(action)){

            String name = req.getParameter("name");
            String lastname = req.getParameter("lastname");
            String nationality = req.getParameter("nationality");

            if(name == null || lastname == null || nationality == null ||
               name.isEmpty() || lastname.isEmpty() || nationality.isEmpty()){

                res.getWriter().print("Datos incompletos");
                return;
            }

            Author a = new Author();
            a.setName(name);
            a.setLastname(lastname);
            a.setNationality(nationality);

            boolean ok = dao.addAuthor(a);

            res.getWriter().print(ok ? "OK" : "Error al crear autor");

        } else if("toggle".equals(action)){

            int id = Integer.parseInt(req.getParameter("id"));

            dao.toggleAuthor(id);

            res.getWriter().print("OK");
        }
    }

    
}
