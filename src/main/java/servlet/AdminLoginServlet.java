/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 *
 * @author Jainer Acosta
 */
@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String user = req.getParameter("user");
        String pass = req.getParameter("pass");

       
        if("admin".equals(user) && "1234".equals(pass)){

            HttpSession session = req.getSession();
            session.setAttribute("admin", true);

            res.getWriter().print("OK");

        } else {
            res.setStatus(401);
            res.getWriter().print("Credenciales incorrectas");
        }
    }
}