
package com.example.test1.service;

import com.example.test1.dao.ProduitDao;
import com.example.test1.dao.VenteDao;
import com.example.test1.exception.StockInsuffisantException;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

@Stateless
public class VenteService {

    @Inject
    private ProduitDao produitDao;

    @Inject
    private VenteDao venteDao;

    public void vendre(long produitId, int quantite) {

        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantité doit être positive"
            );
        }

        boolean stockDiminue =
                produitDao.diminuerStock(produitId, quantite);

        if (!stockDiminue) {
            throw new StockInsuffisantException(
                    "Stock insuffisant ou produit introuvable"
            );
        }

        venteDao.enregistrer(produitId, quantite);
    }
}
