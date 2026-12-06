
package com.example.test1.web;

import com.example.test1.service.PanierService;
import com.example.test1.exception.StockInsuffisantException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import java.io.IOException;

@WebServlet("/panier")
public class PanierServlet extends HttpServlet {

    private PanierService obtenirPanier(HttpServletRequest req)
            throws NamingException {

        PanierService panier =
                (PanierService) req.getSession()
                        .getAttribute("panier");

        if (panier == null) {

            InitialContext context = new InitialContext();

            try {
                panier = (PanierService) context.lookup(
                        "java:module/PanierService"
                );

                req.getSession().setAttribute("panier", panier);

            } finally {
                context.close();
            }
        }

        return panier;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            PanierService panier = obtenirPanier(req);

            req.setAttribute("lignes", panier.getLignes());
            req.setAttribute("total", panier.getTotal());

            req.getRequestDispatcher("/WEB-INF/views/panier.jsp")
                    .forward(req, resp);

        } catch (NamingException e) {
            throw new ServletException("Impossible de récupérer le panier", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");

        try {
            PanierService panier = obtenirPanier(req);

            if ("ajouter".equals(action)) {

                long produitId = Long.parseLong(
                        req.getParameter("produitId")
                );

                int quantite = Integer.parseInt(
                        req.getParameter("quantite")
                );

                panier.ajouter(produitId, quantite);

                req.getSession().setAttribute(
                        "flash", "Produit ajouté au panier"
                );

            } else if ("retirer".equals(action)) {

                long produitId = Long.parseLong(
                        req.getParameter("produitId")
                );

                panier.retirer(produitId);

                req.getSession().setAttribute(
                        "flash", "Produit retiré du panier"
                );

            } else if ("commander".equals(action)) {

                panier.commander();

                req.getSession().removeAttribute("panier");

                req.getSession().setAttribute(
                        "flash", "Commande effectuée avec succès"
                );

            } else {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

        } catch (StockInsuffisantException e) {

            req.getSession().setAttribute("flash", e.getMessage());

        } catch (IllegalArgumentException e) {

            req.getSession().setAttribute("flash", e.getMessage());

        } catch (NamingException e) {
            throw new ServletException("Erreur JNDI", e);
        }

        resp.sendRedirect(req.getContextPath() + "/panier");
    }
}
