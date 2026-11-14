
package com.example.test1;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/html;charset=UTF-8");

        // 1. Recuperer le nom de la machine
        String nomMachine = InetAddress.getLocalHost().getHostName();

        // 2. Recuperer la date et l'heure actuelles
        LocalDateTime maintenant = LocalDateTime.now();

        // 3. Formater la date et l'heure
        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        String dateHeure = maintenant.format(format);

        // 4. Afficher les informations dans le navigateur
        resp.getWriter().println("<html><body>");

        resp.getWriter().println("<h1>Hello from Servlet!</h1>");

        resp.getWriter().println("<p>Nom de la machine : "
                + nomMachine + "</p>");

        resp.getWriter().println("<p>Date et heure : "
                + dateHeure + "</p>");

        String userAgent = req.getHeader("User-Agent");

        // Display the result
        resp.getWriter().println("<p>User-Agent: " + userAgent + "</p>");

        resp.getWriter().println("</body></html>");
    }
}
