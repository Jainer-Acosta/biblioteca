/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.ConnectionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.User;

/**
 *
 * @author Jainer Acosta
 */
public class UserDAO {
    public int addUser(User user){

        int idUser = 0;

        String findSql = "SELECT id_user, name, lastname FROM users WHERE email=?";
        String insertSql = "INSERT INTO users(name, lastname, email, phone, estado) VALUES(?,?,?,?, 'Activo')";

        try(Connection conn = ConnectionDB.connect()){

            // Buscar si ya existe el correo
            PreparedStatement ps1 = conn.prepareStatement(findSql);
            ps1.setString(1, user.getEmail());

            ResultSet rs = ps1.executeQuery();

            if(rs.next()){
                // ⚠️ YA EXISTE
                idUser = rs.getInt("id_user");

                String nameDB = rs.getString("name");
                String lastDB = rs.getString("lastname");

                // VALIDACIÓN CLAVE
                if(!nameDB.equalsIgnoreCase(user.getName().trim()) ||
                   !lastDB.equalsIgnoreCase(user.getLastname().trim())){

                    throw new RuntimeException(
                        "Este correo ya está registrado con otro nombre "
                        
                    );
                }

                // ✔ Reutiliza usuario existente
                return idUser;
            }

            //Si no existe → crear nuevo
            PreparedStatement ps2 = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);

            ps2.setString(1, user.getName());
            ps2.setString(2, user.getLastname());
            ps2.setString(3, user.getEmail());
            ps2.setString(4, user.getPhone());

            ps2.executeUpdate();

            ResultSet rs2 = ps2.getGeneratedKeys();
            if(rs2.next()){
                idUser = rs2.getInt(1);
            }

            System.out.println("Usuario agregado con el ID: " + idUser);

        } catch(Exception e){
            throw new RuntimeException("Este correo ya está registrado con otro nombre");
}
        return idUser;
    }
    
    public List <User> getAllUsers(){
    
        List<User>list = new ArrayList<>();
        String sql = "SELECT * FROM users";
        
    try{
    
        Connection conn = ConnectionDB.connect();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        
        while(rs.next()){
            User user = new User();
            user.setIdUser(rs.getInt("id_user"));
            user.setName(rs.getString("name"));
            user.setLastname(rs.getString ("lastName"));
            user.setEmail(rs. getString ("email"));
            user.setPhone(rs. getString ("phone"));
            user.setEstado(rs.getString("estado"));
            list.add(user);
        }
    }catch(Exception e){
        System.out.println("Error al listar los usuarios" + e);
    }
    return list;
    }
    
    //UPDATE
    public void updateUser (User user){
    
        try(Connection conn = ConnectionDB.connect()){
        
            String sql ="UPDATE users SET name=?,lastname=?, email=?,phone=? WHERE id_user=?";
            PreparedStatement ps = conn.prepareStatement (sql);
            
            ps.setString(1, user.getName());
            ps.setString(2, user.getLastname());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPhone());
            ps.setInt(5, user.getIdUser());
            
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("Error en actualizar" + e);
        }
        
    }
    
    //  DELETE...aquí es un eliminado completo, pero se recomienda usar ESTADO, esto quiere decir que toca agregar el campo a nivelk de BD y ajustar el objeto, para jugar conb ese campo
    
    public void deleteUser(int id){
        try(Connection conn = ConnectionDB.connect()){
            
            String sql = "UPDATE users set estado=? WHERE id_user=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, "Inactivo");
            ps.setInt(2, id);
            
            int validar = ps.executeUpdate();
            
            if (validar >0){
                System.out.println("Usuario desactivado");
            }else{
                System.out.println("Usario no encontrado");
            }
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
    public void toggleUser(int id){

        String sql = "UPDATE users SET estado = IF(estado='Activo','Inactivo','Activo') WHERE id_user=?";

        try(Connection conn = ConnectionDB.connect();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Estado del usuario actualizado");

        } catch(Exception e){
            System.out.println("Error: " + e);
        }
    }
    public int countUsers(){

        int total = 0;

        try(Connection conn = ConnectionDB.connect()){

            String sql = "SELECT COUNT(*) FROM users";

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                total = rs.getInt(1);
            }

        }catch(Exception e){
            System.out.println(e);
        }

        return total;
    }
    public List<String[]> getTopUsers(){

    List<String[]> list = new ArrayList<>();

    String sql = """
        SELECT 
            CONCAT(u.name, ' ', u.lastname) as usuario,
            COUNT(*) as total
        FROM loans l
        JOIN users u ON l.id_user = u.id_user
        GROUP BY u.id_user
        ORDER BY total DESC
        LIMIT 5
    """;

    try(Connection conn = ConnectionDB.connect()){

        PreparedStatement ps = conn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while(rs.next()){

            String user = rs.getString("usuario");
            String total = rs.getString("total");

            list.add(new String[]{user, total});
        }

    }catch(Exception e){
        System.out.println(e);
    }

    return list;
}
}

