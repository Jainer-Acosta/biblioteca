/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.UserDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;


/**
 *
 * @author Jainer Acosta
 */
@WebServlet("/AdminUserServlet")
public class AdminUserServlet extends HttpServlet {

    private UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        var users = dao.getAllUsers();

        res.setContentType("application/json");
        StringBuilder json = new StringBuilder("[");

        for(int i=0;i<users.size();i++){
            var u = users.get(i);

            json.append("{")
                .append("\"id\":").append(u.getIdUser()).append(",")
                .append("\"name\":\"").append(u.getName()).append(" ").append(u.getLastname()).append("\",")
                .append("\"email\":\"").append(u.getEmail()).append("\",")
                .append("\"phone\":\"").append(u.getPhone()).append("\",")
                .append("\"estado\":\"").append(u.getEstado()).append("\"")
                .append("}");

            if(i < users.size()-1) json.append(",");
        }

        json.append("]");
        res.getWriter().print(json.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        dao.toggleUser(id);

        res.getWriter().print("OK");
    }
}