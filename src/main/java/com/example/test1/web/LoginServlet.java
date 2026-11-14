package com.example.test1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final String VUE = "/WEB-INF/views/login.jsp";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.getRequestDispatcher(VUE).forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");


        if("admin".equals(username) && "password".equals(password)){
            HttpSession session = req.getSession();
            session.setAttribute("user",username);
            session.setMaxInactiveInterval(30*60);
            resp.sendRedirect("/test1/dashboard");


        }else{

            req.setAttribute("erreur","username or password incorrect");
            req.getRequestDispatcher(VUE).forward(req,resp);
        }
    }
}
