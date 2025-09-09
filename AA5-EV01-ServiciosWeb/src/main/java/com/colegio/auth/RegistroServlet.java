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
 * Servlet que maneja el registro de nuevos usuarios.
 */
@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = new User(username, password);
        boolean registrado = userDAO.registerUser(user);

        response.setContentType("text/html");
        try (PrintWriter out = response.getWriter()) {
            if (registrado) {
                out.println("<h2>Registro exitoso</h2>");
                out.println("<a href='index.jsp'>Ir a Login</a>");
            } else {
                out.println("<h2>Error en el registro</h2>");
                out.println("<a href='registro.jsp'>Intentar de nuevo</a>");
            }
        }
    }
}
