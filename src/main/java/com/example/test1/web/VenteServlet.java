package com.example.test1.web;

import com.example.test1.dao.DonneesException;
import com.example.test1.dao.StockInsuffisantException;
import com.example.test1.dao.VenteDao;
import com.example.test1.dao.VenteDaoJdbc;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/ventes")
public class VenteServlet extends HttpServlet {

    private VenteDao venteDao;

    @Override
    public void init() throws ServletException {
        venteDao= new VenteDaoJdbc();


    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {

            System.out.println("produitId = " + req.getParameter("produitId"));
            System.out.println("quantite = " + req.getParameter("quantite"));
            long produitId = Long.parseLong(req.getParameter("produitId"));
            int quantite = Integer.parseInt(req.getParameter("quantite"));
            venteDao.vendre(produitId,quantite);

            req.getSession().setAttribute("flash","vente effectuer avec succes");

            resp.sendRedirect(req.getContextPath() + "/produits");
        }catch (NumberFormatException e){
            req.setAttribute("erreur","id ou quantite invalide");
        }
        catch (StockInsuffisantException e ){
            req.setAttribute("erreur",e.getMessage());
        }
        catch (DonneesException e) {
            req.setAttribute("erreur",e.getMessage());
        }

        if(req.getAttribute("erreur") != null ){
            req.getRequestDispatcher("/WEB-INF/views/produits/erreur-vente.jsp").forward(req,resp);
        }

    }
}
