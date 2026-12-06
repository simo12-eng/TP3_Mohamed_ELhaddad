package com.example.test1.web;

import com.example.test1.exception.StockInsuffisantException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.example.test1.service.VenteService;
import jakarta.ejb.EJB;
import java.io.IOException;




@WebServlet("/ventes")
public class VenteServlet extends HttpServlet {
    @EJB
    private VenteService venteService;



    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");



            try {

                System.out.println("produitId = " + req.getParameter("produitId"));
                System.out.println("quantite = " + req.getParameter("quantite"));
                long produitId = Long.parseLong(req.getParameter("produitId"));
                int quantite = Integer.parseInt(req.getParameter("quantite"));
                venteService.vendre(produitId, quantite);

                req.getSession().setAttribute(
                        "flash",
                        "Vente effectuée avec succès"
                );

            } catch (StockInsuffisantException e) {

                req.getSession().setAttribute("flash", e.getMessage());
            }catch (NumberFormatException | NullPointerException e) {

                req.getSession().setAttribute(
                        "flash",
                        "Identifiant du produit ou quantité invalide."
                );
            }


        resp.sendRedirect(req.getContextPath() + "/produits");



    }
}
