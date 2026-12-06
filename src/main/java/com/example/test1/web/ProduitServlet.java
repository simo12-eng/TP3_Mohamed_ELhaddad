package com.example.test1.web;

import com.example.test1.dao.ProduitDao;
import com.example.test1.model.Produit;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@WebServlet("/produits")
public class ProduitServlet extends HttpServlet {
    private ProduitDao dao;
    @Override
    public void init() throws ServletException {

            dao = (ProduitDao) getServletContext().getAttribute("produitDAO");
            if (dao == null){
                throw new ServletException("Erreur : produit non initialiser");
            }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("new".equals(action)) {
            req.setAttribute("produit", new Produit());

            req.getRequestDispatcher("/WEB-INF/views/produits/form.jsp")
                    .forward(req, resp);
            return;
        }

        if ("edit".equals(action)) {
            try {
                String id = req.getParameter("id");

                if (id == null || id.isBlank()) {
                    resp.sendError(404);
                    return;
                }

                Long idd = Long.parseLong(id);
                Optional<Produit> p = dao.trouverParId(idd);

                if (p.isEmpty()) {
                    resp.sendError(404);
                    return;
                }

                req.setAttribute("produit", p.get());

                req.getRequestDispatcher("/WEB-INF/views/produits/form.jsp")
                        .forward(req, resp);
                return;

            } catch (NumberFormatException e) {
                resp.sendError(404);
                return;
            }
        }

        String q = req.getParameter("q");
        String tri = req.getParameter("tri");

        List<Produit> produits = dao.rechercher(q, tri);

        req.setAttribute("q", q);
        req.setAttribute("produits", produits);

        req.getRequestDispatcher("/WEB-INF/views/produits/list.jsp")
                .forward(req, resp);
    }

    @Override
            protected void doPost (HttpServletRequest req, HttpServletResponse resp)
                    throws ServletException, IOException {
                req.setCharacterEncoding("UTF-8");

                String action = req.getParameter("action");
        if ("delete".equals(action)) {

            try {
                String id = req.getParameter("id");
                Long idd = Long.parseLong(id);

                // 1. Vérifier si le produit existe
                Optional<Produit> p = dao.trouverParId(idd);

                if (p.isEmpty()) {
                    resp.sendError(404);
                    return;
                }

                // 2. Vérifier si le produit possède des ventes
                if (dao.existeDansVente(idd)) {
                    req.getSession().setAttribute(
                            "flash",
                            "Impossible de supprimer ce produit : il possède déjà des ventes."
                    );

                    resp.sendRedirect(req.getContextPath() + "/produits");
                    return;
                }

                // 3. Supprimer le produit
                dao.supprimer(idd);

                // 4. Afficher le message de succès
                req.getSession().setAttribute(
                        "flash",
                        "Produit supprimé avec succès"
                );

                resp.sendRedirect(req.getContextPath() + "/produits");
                return;

            } catch (NumberFormatException | NullPointerException e) {
                resp.sendError(404);
                return;
            }
        }


                if(action!=null){
                    resp.sendError(404);
                    return;
                }


                    Map<String,String> erreurs = new HashMap<>();

                    String id = req.getParameter("id");
                    String nom = req.getParameter("nom");
                    String description = req.getParameter("description");
                    String prix = req.getParameter("prix");
                    String stock = req.getParameter("stock");



                    nom = (nom == null) ? "" : nom.trim();

                    if(nom.length() < 2 || nom.length()> 50){
                        erreurs.put("nom","le champ nom doit obligatoirement continent plus que 2 et moins de 50 caracteres");
                    }

                    BigDecimal prixx = null;

                     if((prix == null) || prix.isBlank()){

                        erreurs.put("prix","le prix est obligatoire");


                    }else {

                        try {
                            prixx = new BigDecimal(prix);

                            if (prixx.compareTo(BigDecimal.ZERO) <= 0) {
                                erreurs.put("prix",
                                        "Le prix doit être strictement positif.");
                            }

                        } catch (NumberFormatException e) {
                            erreurs.put("prix",
                                    "Le prix doit être un nombre décimal valide.");
                        }
                    }

                    int stockk = 0;
                    if((stock == null) || stock.isBlank()){
                        erreurs.put("stock","le stock est obligatoire");

                    }
                    else{
                        try {
                            stockk = Integer.parseInt(stock);
                            if(stockk <0){
                                erreurs.put("stock ","le stock doit etre positive");
                            }

                        }catch (NumberFormatException e){
                            erreurs.put("stock","le stock doi etre un entier");
                        }
                    }

                    description = (description == null) ? "": description;
                    if(description.length() > 255 ){
                        erreurs.put("description","la description doit au maximum contient 255 caracteres");
                    }

                    Long idd = null;

                        if( id != null && !id.isBlank()){
                            try {

                                idd = Long.parseLong(id);
                                if(idd <= 0){
                                    erreurs.put("id","id non valide");
                                }
                            }catch (NumberFormatException e){
                                erreurs.put("id","Id invalide");
                            }
                        }

                    Produit p = new Produit(idd,nom,description,prixx,stockk);

                        if(!erreurs.isEmpty()){
                            req.setAttribute("erreurs",erreurs);
                            req.setAttribute("produit",p);
                            req.getRequestDispatcher("/WEB-INF/views/produits/form.jsp").forward(req,resp);
                            return;
                                        }
                        if (idd == null) {
                            dao.creer(p);
                        } else {
                            dao.modifier(p);
                        }
                        String message = (idd == null)
                                ? "Produit ajouté avec succès"
                                : "Produit modifié avec succès";

                        req.getSession().setAttribute("flash", message);

                        resp.sendRedirect(req.getContextPath() + "/produits");
                    return;
                }




}


//a- Si doPost fait un forward() vers la liste :
//
//Lorsque l'utilisateur appuie sur F5, le navigateur peut renvoyer la même requête POSt. Le produit risque donc d'être ajouté une deuxième fois (duplication).
//
//b- Si doPost() fait un redirect() vers la liste :
//
//Le navigateur effectue une nouvelle requête GET après le POST. Si l'utilisateur appuie sur F5, seule la requête GET est répétée. Le produit ne sera pas ajouté une deuxième fois.
//
//nom du patterne : PRG (Post/Redirect/Get).