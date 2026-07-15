/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.UserDAO;
import model.User;
import java.util.List;

/**
 *
 * @author Jainer Acosta
 */


public class UserController {
    UserDAO dao = new UserDAO();
    
    public void createUser(String name, String email, String phone){
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPhone(phone);
        
        dao.addUser(user);
        
    }
    
    public List<User>listUsers(){
        return dao.getAllUsers();
    }
    
    public void updateUser(int id, String name, String lastname,String email, String phone){
        
        User user = new User();
        user.setIdUser(id);
        user.setName(name);
        user.setLastname(lastname);
        user.setEmail(email);
        user.setPhone(phone);
        
        dao.updateUser(user);
        
    }
    
    public void deleteUser(int id){
        dao.deleteUser(id);
    }
}
