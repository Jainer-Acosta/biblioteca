/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.AuthorDAO;
import java.util.List;
import model.Author;

/**
 *
 * @author Jainer Acosta
 */
public class AuthorController {
    AuthorDAO authorDAO = new AuthorDAO();

    //CREAR
    public void createAuthor(String name, String lastname, String nationality){
        Author author = new Author();
        author.setName(name);
        author.setLastname(lastname);
        author.setNationality(nationality);

        authorDAO.addAuthor(author);
    }

    //LISTAR
    public List<Author> listAuthors(){
        return authorDAO.getAllAuthor();
    }

    //ACTUALIZAR
    public void updateAuthor(int id, String name, String lastname, String nationality){
        Author author = new Author();
        author.setIdAuthor(id);
        author.setName(name);
        author.setLastname(lastname);
        author.setNationality(nationality);

        authorDAO.updateAuthor(author);
    }

    //ELIMINAR (SOFT DELETE)
    public void deleteAuthor(int id){
        authorDAO.deleteAuthor(id);
    }
}
