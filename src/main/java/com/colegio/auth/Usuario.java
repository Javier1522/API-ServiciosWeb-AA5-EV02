package com.colegio.auth;

/**
 * Clase modelo que representa a un Usuario en el sistema.
 * Contiene atributos básicos: id, usuario y password.
 */
public class Usuario {
    private int id;
    private String usuario;
    private String password;

    /** Constructor vacío */
    public Usuario() {}

    /** Constructor con parámetros */
    public Usuario(int id, String usuario, String password) {
        this.id = id;
        this.usuario = usuario;
        this.password = password;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
