/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.colegio.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet que maneja el inicio de sesión de usuarios.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        boolean autenticado = userDAO.authenticate(username, password);

        response.setContentType("text/html");
        try (PrintWriter out = response.getWriter()) {
            if (autenticado) {
                out.println("<h2>Autenticación satisfactoria</h2>");
                out.println("<a href='success.jsp'>Entrar</a>");
            } else {
                out.println("<h2>Error en la autenticación</h2>");
                out.println("<a href='index.jsp'>Intentar de nuevo</a>");
            }
        }
    }
}
