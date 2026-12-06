package com.example.test1.dao;

public interface VenteDao {

    void enregistrer(long produitId, int quantite);

    long compterPourProduit(long produitId);

}