package com.example.test1.listener;

import com.example.test1.dao.ProduitDaoJdbc;
import com.example.test1.model.Produit;
import com.example.test1.dao.ProduitDao;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.util.List;
import java.util.Optional;

@WebListener
public class AppInitListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        sce.getServletContext().setAttribute("produitDAO", new ProduitDaoJdbc() {




        });
    }
}