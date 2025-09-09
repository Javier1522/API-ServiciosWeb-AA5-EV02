package com.colegio.auth;

/**
 * Capa de servicio que contiene la lógica de negocio.
 * Se apoya en el DAO para acceder a la base de datos.
 */
public class UsuarioService {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    /** Registra un nuevo usuario */
    public boolean registrarUsuario(String usuario, String password) {
        Usuario nuevo = new Usuario();
        nuevo.setUsuario(usuario);
        nuevo.setPassword(password);
        return usuarioDAO.registrarUsuario(nuevo);
    }

    /** Autentica un usuario */
    public boolean autenticarUsuario(String usuario, String password) {
        return usuarioDAO.autenticarUsuario(usuario, password);
    }
}
