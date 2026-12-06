package com.example.test1.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter(urlPatterns = {
        "/dashboard",
        "/produits",
        "/produits/*",
        "/panier"
})public class AuthFilter implements Filter {


    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {

            String url = req.getRequestURI();

            String query = req.getQueryString();

            if (query != null) {
                url += "?" + query;
            }

            session = req.getSession(true);
            session.setAttribute("redirectAfterLogin", url);

            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        else{
            chain.doFilter(request,response);
        }


    }



}