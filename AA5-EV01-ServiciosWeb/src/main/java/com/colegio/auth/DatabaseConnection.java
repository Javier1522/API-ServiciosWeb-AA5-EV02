/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.colegio.auth;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase para manejar la conexión a la base de datos MySQL.
 * Usa DriverManager para obtener la conexión.
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/colegio";
    private static final String USER = "root";       // 👈 Ajustar con tu usuario MySQL
    private static final String PASSWORD = "admin";  // 👈 Ajustar con tu clave MySQL

    /**
     * Obtiene una conexión activa hacia la base de datos.
     * 
     * @return objeto Connection
     * @throws SQLException si ocurre un error en la conexión
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
