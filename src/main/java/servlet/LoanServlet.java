/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.LoanDAO;
import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Loan;
import model.User;
import model.Book;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Jainer Acosta
 */


@WebServlet("/LoanServlet")
public class LoanServlet extends HttpServlet {

    private LoanDAO loanDAO = new LoanDAO();
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            // RECIBIR DATOS
            String name = req.getParameter("name");
            String lastname = req.getParameter("lastname");
            String email = req.getParameter("email");
            String phone = req.getParameter("phone");
            String loanDateStr = req.getParameter("loanDate");
            String returnDateStr = req.getParameter("returnDate");
            int idBook = Integer.parseInt(req.getParameter("idBook"));

            //VALIDAR EMAIL
            if (!email.endsWith("@pca.edu.co")) {
                res.getWriter().print("Correo inválido");
                return;
            }

            //CREAR USUARIO
            User user = new User();
            user.setName(name);
            user.setLastname(lastname);
            user.setEmail(email);
            user.setPhone(phone);

            int idUser = userDAO.addUser(user);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date loanDate = sdf.parse(loanDateStr);
            Date returnDate = sdf.parse(returnDateStr);

            // 🔹 CREAR PRÉSTAMO
            Loan loan = new Loan();

            User u = new User();
            u.setIdUser(idUser);

            Book b = new Book();
            b.setIdBook(idBook);

            loan.setUser(u);
            loan.setBook(b);
            loan.setLoanDate(loanDate);
            loan.setReturnDate(returnDate);

            loanDAO.addLoan(loan);

            res.getWriter().print("OK");

        } catch (Exception e) {
            e.printStackTrace();
            res.setStatus(400);
            res.getWriter().print(e.getMessage());
        }
    }
}