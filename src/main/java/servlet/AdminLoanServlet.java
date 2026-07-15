/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.LoanDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Loan;

/**
 *
 * @author Jainer Acosta
 */
@WebServlet("/AdminLoanServlet")
public class AdminLoanServlet extends HttpServlet {

    private LoanDAO dao = new LoanDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        
        List<Loan> prestados = dao.getActiveLoans();
        List<Loan> devueltos = dao.getReturnedLoans();

        res.setContentType("application/json");

        StringBuilder json = new StringBuilder("[");

        int count = 0;

        //PRÉSTAMOS ACTIVOS
        for (Loan l : prestados) {

            if (count > 0) json.append(",");

            json.append("{")
                .append("\"id\":").append(l.getIdLoan()).append(",")
                .append("\"book\":\"").append(l.getBook().getTitle()).append("\",")
                .append("\"user\":\"").append(l.getUser().getName()).append(" ").append(l.getUser().getLastname()).append("\",")
                .append("\"estado\":\"prestado\"")
                .append("}");

            count++;
        }

        //PRÉSTAMOS DEVUELTOS
        for (Loan l : devueltos) {

            if (count > 0) json.append(",");

            json.append("{")
                .append("\"id\":").append(l.getIdLoan()).append(",")
                .append("\"book\":\"").append(l.getBook().getTitle()).append("\",")
                .append("\"user\":\"").append(l.getUser().getName()).append(" ").append(l.getUser().getLastname()).append("\",")
                .append("\"estado\":\"devuelto\"")
                .append("}");

            count++;
        }

        json.append("]");
        res.getWriter().print(json.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        // USAMOS TU MÉTODO REAL
        dao.returnBook(id);

        res.getWriter().print("OK");
    }
}