
package com.example.test1.service;

import com.example.test1.dao.ProduitDao;
import com.example.test1.model.LignePanier;
import com.example.test1.model.Produit;

import jakarta.ejb.EJB;
import jakarta.ejb.Remove;
import jakarta.ejb.Stateful;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Stateful
public class PanierService implements Serializable {

    @Inject
    private ProduitDao produitDao;

    @EJB
    private VenteService venteService;

    private final List<LignePanier> lignes = new ArrayList<>();

    public void ajouter(long produitId, int quantite) {

        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantité doit être positive"
            );
        }

        Optional<Produit> resultat =
                produitDao.trouverParId(produitId);

        if (resultat.isEmpty()) {
            throw new IllegalArgumentException("Produit introuvable");
        }

        Produit produit = resultat.get();

        for (LignePanier ligne : lignes) {
            if (ligne.getProduit().getId().equals(produitId)) {
                ligne.setQuantite(ligne.getQuantite() + quantite);
                return;
            }
        }

        lignes.add(new LignePanier(produit, quantite));
    }

    public void retirer(long produitId) {

        lignes.removeIf(
                ligne -> ligne.getProduit().getId().equals(produitId)
        );
    }

    public List<LignePanier> getLignes() {
        return new ArrayList<>(lignes);
    }

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (LignePanier ligne : lignes) {
            total = total.add(ligne.getSousTotal());
        }

        return total;
    }

    @Remove(retainIfException = true)
    public void commander() {

        if (lignes.isEmpty()) {
            throw new IllegalArgumentException("Le panier est vide");
        }

        for (LignePanier ligne : lignes) {
            venteService.vendre(
                    ligne.getProduit().getId(),
                    ligne.getQuantite()
            );
        }
    }
}
