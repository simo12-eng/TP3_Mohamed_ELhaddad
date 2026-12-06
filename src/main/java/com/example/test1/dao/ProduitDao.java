package com.example.test1.dao;

import com.example.test1.exception.DonneesException;
import com.example.test1.model.Produit;

import java.util.List;
import java.util.Optional;

public interface ProduitDao {
    List<Produit> trouverTous();
    List<Produit> rechercher(String motCle, String tri); // motCle et tri peuvent être null
    Optional<Produit> trouverParId(long id);
    Produit creer(Produit produit);

    void modifier(Produit produit);
    void supprimer(long id);
    boolean existeDansVente(long produitId) throws DonneesException;
    boolean diminuerStock(long id, int quantite);
}