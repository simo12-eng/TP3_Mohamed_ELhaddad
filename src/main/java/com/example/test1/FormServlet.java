
package com.example.test1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/submit")
public class FormServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        // Retrieve form data
        String nom = req.getParameter("nom");
        String email = req.getParameter("email");

        resp.setContentType("text/html;charset=UTF-8");

        // Display the received information
        resp.getWriter().println("<h1>Informations reçues</h1>");
        resp.getWriter().println("<p>Nom : " + nom + "</p>");
        resp.getWriter().println("<p>Email : " + email + "</p>");
    }
}
