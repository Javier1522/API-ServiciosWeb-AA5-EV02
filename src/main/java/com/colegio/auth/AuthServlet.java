package com.colegio.auth;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet controlador que gestiona las peticiones HTTP relacionadas con
 * el registro e inicio de sesión de usuarios.
 */
@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private UsuarioService usuarioService = new UsuarioService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String action = request.getParameter("action");
        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        if ("register".equals(action)) {
            boolean registrado = usuarioService.registrarUsuario(usuario, password);
            if (registrado) {
                out.println("<h2>Registro exitoso del usuario: " + usuario + "</h2>");
            } else {
                out.println("<h2>Error al registrar el usuario</h2>");
            }
        } else if ("login".equals(action)) {
            boolean autenticado = usuarioService.autenticarUsuario(usuario, password);
            if (autenticado) {
                out.println("<h2>Autenticación satisfactoria. Bienvenido " + usuario + "</h2>");
            } else {
                out.println("<h2>Error en la autenticación. Credenciales inválidas.</h2>");
            }
        } else {
            out.println("<h2>Acción no reconocida</h2>");
        }
    }
}
