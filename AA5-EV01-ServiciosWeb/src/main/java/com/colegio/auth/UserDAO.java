/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.colegio.auth;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * DAO encargado de realizar las operaciones en la tabla usuarios.
 */
public class UserDAO {

    /**
     * Registra un nuevo usuario en la base de datos.
     * 
     * @param user objeto User con datos de registro
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean registerUser(User user) {
        String sql = "INSERT INTO usuarios (username, password) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verifica si un usuario existe en la base de datos.
     * 
     * @param username nombre de usuario
     * @param password contraseña
     * @return true si el usuario es válido, false si no coincide
     */
    public boolean authenticate(String username, String password) {
        String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            return rs.next(); // true si encontró coincidencia

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
