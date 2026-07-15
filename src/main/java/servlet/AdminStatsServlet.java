/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.StatsDAO;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Jainer Acosta
 */
@WebServlet("/AdminStatsServlet")
public class AdminStatsServlet extends HttpServlet {

    private StatsDAO dao = new StatsDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Map<String, Integer> stats = new HashMap<>();

        stats.put("totalBooks", dao.totalBooks());
        stats.put("borrowedBooks", dao.borrowedBooks());
        stats.put("returnedBooks", dao.returnedBooks());

        stats.put("totalUsers", dao.totalUsers());
        stats.put("usersWithLoans", dao.usersWithLoans());

        stats.put("totalAuthors", dao.totalAuthors());

        res.setContentType("application/json");

        Gson gson = new Gson();
        res.getWriter().print(gson.toJson(stats));
    }
}