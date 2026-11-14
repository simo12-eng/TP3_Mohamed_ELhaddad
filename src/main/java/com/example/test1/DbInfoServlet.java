package com.example.test1;

import jakarta.annotation.Resource;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

@WebServlet("/db-test")
public class DbInfoServlet extends HttpServlet {

    @Resource(name = "jdbc/mydb")
    private DataSource dataSource;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h1>Test de Connexion DataSource MySQL</h1>");

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT VERSION() AS db_version")) {

            if (rs.next()) {
                String version = rs.getString("db_version");
                out.println("<p style='color: green; font-weight: bold;'>Connexion à la base de données réussie !</p>");
                out.println("<p><b>Version MySQL :</b> " + version + "</p>");
            }
        } catch (Exception e) {
            out.println("<p style='color: red;'>Erreur de connexion à la base de données : " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }
    }
}