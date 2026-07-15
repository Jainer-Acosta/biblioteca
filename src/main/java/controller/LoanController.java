/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.LoanDAO;
import java.util.Date;
import java.util.List;
import model.Book;
import model.Loan;
import model.User;

/**
 *
 * @author Jainer Acosta
 */
public class LoanController {
    LoanDAO loanDAO = new LoanDAO();

    //CREAR PRÉSTAMO
    public void createLoan(int idUser, int idBook, Date loanDate, Date returnDate){

        User user = new User();
        user.setIdUser(idUser);

        Book book = new Book();
        book.setIdBook(idBook);

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setBook(book);
        loan.setLoanDate(loanDate);
        loan.setReturnDate(returnDate);

        loanDAO.addLoan(loan);
    }

    //DEVOLVER LIBRO
    public void returnBook(int idLoan){
        loanDAO.returnBook(idLoan);
    }

    //LISTAR PRÉSTAMOS QUE ESTAN PRESTADOS
    public List<Loan> listActiveLoans(){
        return loanDAO.getActiveLoans();
    }
    
    //LISTAR PRÉSTAMOS QUE FUERON DEVUELTOS
    public List<Loan> listReturnedLoans(){
        return loanDAO.getReturnedLoans();
    }
}
