    package com.example.test1.dao;

    import java.math.BigDecimal;
    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.ResultSet;
    import java.sql.SQLException;

    public class VenteDaoJdbc implements VenteDao{
        @Override
        public void vendre(Long produitId, int quantite) {
            if(quantite <= 0 ){
                throw new IllegalArgumentException("la quantite doit etre positive");
            }

            String sqlStock = "SELECT stock ,prix FROM produit WHERE id = ? FOR UPDATE";
            String sqlUpdate = "UPDATE produit set stock = stock - ? WHERE  id = ?";
            String sqlVente = "INSERT INTO vente(produit_id,quantite,prix_unitaire) VALUES(?,?,?)";

            try (Connection cs = FabriqueConnexion.getConnexion();

            ){
                cs.setAutoCommit(false);
                try {
                    int stock ;
                    BigDecimal prix ;

                    try (PreparedStatement ps = cs.prepareStatement(sqlStock)){
                    ps.setLong(1,produitId);
                    try (ResultSet rs = ps.executeQuery()){
                        if(!rs.next()){
                            throw new DonneesException("produit introuvable");
                        }

                        stock = rs.getInt("stock");
                        prix = rs.getBigDecimal("prix");
                    }
                    }
                    if(stock < quantite){
                        throw new StockInsuffisantException("Stock insuffisant " + stock);
                    }

                    try (PreparedStatement ps = cs.prepareStatement(sqlUpdate)) {
                        ps.setInt(1, quantite);
                        ps.setLong(2, produitId);
                        ps.executeUpdate();
                    }


                    try (PreparedStatement ps = cs.prepareStatement(sqlVente)){
                        ps.setLong(1,produitId);
                        ps.setInt(2,quantite);
                        ps.setBigDecimal(3,prix);

                        ps.executeUpdate();
                    }
                    cs.commit();
                }catch (Exception e ){
                    cs.rollback();
                    throw e;
                }

            } catch (SQLException e) {
                throw new DonneesException("erreur lors de enregistrement du vente",e);
            }
        }


    }
