package com.colegio.auth;

import java.sql.*;

/**
 * Clase DAO que gestiona la comunicación con la base de datos MySQL.
 * Aquí se implementan los métodos para registrar y autenticar usuarios.
 */
public class UsuarioDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/colegio";
    private String jdbcUsername = "root";
    private String jdbcPassword = "";

    private static final String INSERT_USER_SQL = "INSERT INTO usuarios (usuario, password) VALUES (?, ?);";
    private static final String LOGIN_USER_SQL = "SELECT * FROM usuarios WHERE usuario = ? AND password = ?;";

    /** Método para obtener la conexión a la BD */
    protected Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    /** Método para registrar un nuevo usuario */
    public boolean registrarUsuario(Usuario usuario) {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_USER_SQL)) {
            ps.setString(1, usuario.getUsuario());
            ps.setString(2, usuario.getPassword());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Método para autenticar un usuario */
    public boolean autenticarUsuario(String usuario, String password) {
        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(LOGIN_USER_SQL)) {
            ps.setString(1, usuario);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // true si encontró coincidencia
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
