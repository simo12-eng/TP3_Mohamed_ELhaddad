package com.example.test1.dao; // Garde ton package actuel

import com.example.test1.exception.DonneesException;
import com.example.test1.model.Produit;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class ProduitDaoMemoire implements ProduitDao {

    private DataSource dataSource;
    private final Map<Long, Produit> produits = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public ProduitDaoMemoire() {
        creer(new Produit(null, "Laptop", "Dell XPS 13", new BigDecimal("9500.00"), 5));
        creer(new Produit(null, "Souris", "Logitech MX Master", new BigDecimal("650.00"), 20));
    }

    @Override
    public List<Produit> trouverTous() {
        return List.copyOf(produits.values());
    }

    @Override
    public List<Produit> rechercher(String motCle, String tri) {
        return produits.values().stream()
                .filter(p -> motCle == null || motCle.isBlank() ||
                        p.getNom().toLowerCase().contains(motCle.toLowerCase()) ||
                        (p.getDescription() != null && p.getDescription().toLowerCase().contains(motCle.toLowerCase())))
                .sorted(getComparator(tri))
                .collect(Collectors.toList());
    }

    private Comparator<Produit> getComparator(String tri) {
        if (tri == null) {
            return Comparator.comparing(Produit::getNom, String.CASE_INSENSITIVE_ORDER);
        }
        switch (tri) {
            case "prix":
                return Comparator.comparing(Produit::getPrix);
            case "prix_desc":
                return Comparator.comparing(Produit::getPrix).reversed();
            case "stock":
                return Comparator.comparingInt(Produit::getStock);
            case "nom":
            default:
                return Comparator.comparing(Produit::getNom, String.CASE_INSENSITIVE_ORDER);
        }
    }

    @Override
    public Optional<Produit> trouverParId(long id) {
        return Optional.ofNullable(produits.get(id));
    }

    @Override
    public Produit creer(Produit produit) {
        if (produit.getId() == null) {
            produit.setId(sequence.incrementAndGet());
        }
        produits.put(produit.getId(), produit);
        return produit;
    }

    @Override
    public void modifier(Produit produit) {
        if (produit.getId() != null) {
            produits.put(produit.getId(), produit);
        }
    }

    @Override
    public void supprimer(long id) {
        produits.remove(id);
    }

    @Override
    public boolean existeDansVente(long produitId) throws DonneesException {

        String sql = "SELECT COUNT(*) FROM vente WHERE produit_id = ?";

        try (Connection cn = FabriqueConnexion.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setLong(1, produitId);

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new DonneesException("Erreur lors de la vérification des ventes", e);
        }
    }

    @Override
    public boolean diminuerStock(long id, int quantite) {

        String sql = """
        UPDATE produit
        SET stock = stock - ?
        WHERE id = ? AND stock >= ?
        """;

        try (Connection cn = dataSource.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, quantite);
            ps.setLong(2, id);
            ps.setInt(3, quantite);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DonneesException(
                    "Erreur lors de la diminution du stock", e
            );
        }
    }
}