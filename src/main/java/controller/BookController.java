/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.BookDAO;
import java.util.List;
import model.Author;
import model.Book;

/**
 *
 * @author Jainer Acosta
 */
public class BookController {
    BookDAO bookDAO = new BookDAO();

    // 🔹 CREAR
    public void createBook(String title, String isbn, int year, int idAuthor){
        Author author = new Author();
        author.setIdAuthor(idAuthor);

        Book book = new Book();
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setYear(year);
        book.setAuthor(author);

        bookDAO.addBook(book);
    }

    // 🔹 LISTAR
    public List<Book> listBooks(){
        return bookDAO.getAllBooks();
    }

    // 🔹 ELIMINAR (SOFT DELETE)
    public void deleteBook(int id){
        bookDAO.deleteBook(id);
    }
}
