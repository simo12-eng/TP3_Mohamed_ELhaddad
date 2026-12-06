package com.example.test1.dao;

import com.example.test1.exception.DonneesException;
import com.example.test1.model.Produit;
import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@ApplicationScoped

public class ProduitDaoJdbc implements ProduitDao {


    @Resource(name ="jdbc/boutique")
    private DataSource dataSource;
    private Produit versProduit(ResultSet resultSet) throws SQLException{
        Long id =resultSet.getLong("id");
        String nom = resultSet.getString("nom");
        String description= resultSet.getString("description");
        BigDecimal prix = resultSet.getBigDecimal("prix");
        int stock = resultSet.getInt("stock");

        return new Produit(id,nom,description,prix,stock);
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


    @Override
    public List<Produit> trouverTous() {

        String sql = "SELECT id, nom, description, prix, stock FROM produit";
        List<Produit> list = new ArrayList<>();

        try (Connection c = dataSource.getConnection();

             PreparedStatement preparedStatement = c.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery()
        ){

            while (rs.next()){
                list.add(versProduit(rs));
            }
            return list;

        }catch (SQLException e){
            throw new DonneesException("Erreur lors de la recuperation des produits",e);
        }

    }

    @Override
    public List<Produit> rechercher(String motCle, String tri) {

        if (motCle == null){
            motCle = "";
        }
        motCle=motCle.trim();

        String ordre = switch (tri == null ? "nom" : tri ){
            case "prix"->"prix ASC";
            case "prix_desc" ->"prix DESC";
            case  "stock"->"stock ASC";
            default -> "nom ASC";
        };

        String sql = "SELECT id, nom, description, prix, stock FROM produit " +
                "WHERE LOWER(nom) LIKE LOWER(?) " +
                "OR LOWER(description) LIKE LOWER(?) " +
                "ORDER BY " + ordre;
        List<Produit> produitList = new ArrayList<>();

        try (Connection cn = dataSource.getConnection();

             PreparedStatement ps = cn.prepareStatement(sql);
        ){

            String recherche = "%"+ motCle +"%";
            ps.setString(1,recherche);
            ps.setString(2,recherche);

            try(ResultSet rs = ps.executeQuery()) {
                while (rs.next()){
                    produitList.add(versProduit(rs));
                }
            }

            return produitList;
        }catch (SQLException e) {
            throw new DonneesException("Erreur lors de la recherche de produit ",e);
        }


    }

    @Override
    public Optional<Produit> trouverParId(long id) {

        String sql = "SELECT id,nom,description,prix,stock FROM produit WHERE id = ?";
        try (Connection cn = dataSource.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql);
        ){
            ps.setLong(1,id);

            try (ResultSet rs = ps.executeQuery()) {
               if(rs.next()){
                   return Optional.of(versProduit(rs));
               }
               return Optional.empty();
            }

        } catch (SQLException e) {
            throw new DonneesException("Erreur lors de la recupertion de produit",e);
        }

    }

    @Override
    public Produit creer(Produit produit) {
        String sql = "INSERT INTO produit (nom,description,prix,stock) VALUES(?,?,?,?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            ps.setString(1,produit.getNom());
            ps.setString(2,produit.getDescription());
            ps.setBigDecimal(3,produit.getPrix());
            ps.setInt(4,produit.getStock());

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()){
                if (rs.next()){
                    produit.setId(rs.getLong(1));
                }
                else {
                    throw new DonneesException("Impossible de recuperer id genenrer");
                }

            }
            return produit;

        } catch (SQLException e) {
            throw new DonneesException("Erreur lors de la creation du produit",e);
        }
    }

    @Override
    public void modifier(Produit produit) {
        String sql = "UPDATE produit SET nom = ? , description = ? ,prix=?,stock = ? WHERE id = ?";
        try (Connection cs = dataSource.getConnection();
             PreparedStatement ps = cs.prepareStatement(sql);
        ) {
            ps.setString(1,produit.getNom());
            ps.setString(2,produit.getDescription());
            ps.setBigDecimal(3,produit.getPrix());
            ps.setInt(4,produit.getStock());
            ps.setLong(5,produit.getId());
            int ligneModifies = ps.executeUpdate();

            if(ligneModifies == 0){
                throw new DonneesException("aucune produit trouve d'apres ce id");
            }

        } catch (SQLException e) {
            throw new DonneesException("Erreur lors de la modification du produit",e);
        }
    }

    @Override
    public void supprimer(long id) {

        String sql = "DELETE FROM produit WHERE id = ?";
        try (Connection cs = dataSource.getConnection();
             PreparedStatement ps = cs.prepareStatement(sql);
        ){

            ps.setLong(1,id);

            int lignesSupprimer =ps.executeUpdate();
            if(lignesSupprimer == 0){
                throw new DonneesException("aucune produit trouve par cette id");
            }
        } catch (SQLException e) {
            throw new DonneesException("erreur lors de la suppression",e);
        }
    }

    @Override
    public boolean existeDansVente(long produitId) throws DonneesException {

        String sql = "SELECT COUNT(*) FROM vente WHERE produit_id = ?";

        try (Connection cn = dataSource.getConnection();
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
}
