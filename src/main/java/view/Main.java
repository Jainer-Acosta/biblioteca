/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import controller.AuthorController;
import controller.BookController;
import controller.LoanController;
import controller.UserController;
import java.util.Date;
import java.util.List;
import model.Author;
import model.Book;
import model.Loan;
import model.User;

/**
 *
 * @author Jainer Acosta
 */
public class Main {

    public static void main(String[] args) {

        //CONTROLADORES
        UserController userC = new UserController();
        AuthorController authorC = new AuthorController();
        BookController bookC = new BookController();
        LoanController loanC = new LoanController();

        // USUARIOS, CREACION Y LISTA
        //userC.createUser("Ema", "ema@email.com", "3001111111");
        //userC.createUser("Maria", "maria@email.com", "3002222222");

        System.out.println("\n USUARIOS:");
        List<User> users = userC.listUsers();
        for (User u : users) {
            System.out.println(u.getIdUser() + " - " + u.getName());
        }

        //AUTORES, CREACION Y LISTA
        //authorC.createAuthor("Patrick", "Suskind", "Aleman");
        //authorC.createAuthor("Miguel", "Cervantes", "Español");

        System.out.println("AUTORES:");
        List<Author> authors = authorC.listAuthors();
        for (Author a : authors) {
            System.out.println(a.getIdAuthor() + " - " + a.getName());
        }


        //LIBROS, CREACION Y LISTA
        //bookC.createBook("El perfume", "12345", 1967, 3);
        //bookC.createBook("La Cronica de una muerte anunciada", "67890", 1981, 1);
        //bookC.createBook("Don Quijote de la Mancha", "2321412",1605, 3);

        System.out.println("LIBROS DISPONIBLES:");
        List<Book> books = bookC.listBooks();
        for (Book b : books) {
            System.out.println(
                b.getIdBook() + " - " + b.getTitle() +
                " | Autor: " + b.getAuthor().getName()
            );
        }

        //PRÉSTAMOS, CREACION DEL PRESTAMO Y EL HISTORIAL 
        loanC.createLoan(8, 3, new Date(), new Date());

        System.out.println("PRÉSTAMOS ACTIVOS:");
        List<Loan> activos = loanC.listActiveLoans();
        for (Loan l : activos) {
            System.out.println(l.getIdLoan() + " - " + l.getBook().getTitle());
            }

        //DEVOLVER LIBRO
        //loanC.returnBook(1);

        System.out.println("PRÉSTAMOS DEVUELTOS:");
        List<Loan> devueltos = loanC.listReturnedLoans();
        for (Loan l : devueltos) {
            System.out.println(l.getIdLoan() + " - " + l.getBook().getTitle());
        }

        //ELIMINACIONES DE CADA UNA 
        userC.deleteUser(3);
        authorC.deleteAuthor(2);
        bookC.deleteBook(2);

        System.out.println("USUARIOS FINALES:");
        users = userC.listUsers();
        for (User u : users) {
            System.out.println(u.getIdUser() + " - " + u.getName());
        }

        System.out.println("LIBROS DISPONIBLES FINALES:");
        books = bookC.listBooks();
        for (Book b : books) {
            System.out.println(b.getIdBook() + " - " + b.getTitle());
        }

    }
}