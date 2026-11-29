package dao;

import entities.Abonnement;
import entities.AbonnementAnnuel;
import entities.AbonnementEtudiant;
import entities.AbonnementMensuel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SouscriptionDAO {

    public void save(String idUsager, String codeAbonnement) throws SQLException {
        String sql = "INSERT INTO souscription (id_usager, code_abonnement) VALUES (?, ?)";
        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, idUsager);
            pstmt.setString(2, codeAbonnement);
            pstmt.executeUpdate();
        }
    }

    public List<Abonnement> findAbonnementsByUsager(String idUsager) throws SQLException {
        List<Abonnement> liste = new ArrayList<>();
        String sql = "SELECT a.* FROM abonnement a " +
                "INNER JOIN souscription s ON a.code = s.code_abonnement " +
                "WHERE s.id_usager = ?";

        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, idUsager);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String code = rs.getString("code");
                    String type = rs.getString("type_abonnement");
                    double prix = rs.getDouble("prix");
                    int duree = rs.getInt("duree_jours");
                    double remise = rs.getDouble("remise");

                    switch (type.toUpperCase()) {
                        case "MENSUEL":
                            liste.add(new AbonnementMensuel(code, prix));
                            break;
                        case "ANNUEL":
                            liste.add(new AbonnementAnnuel(code, prix));
                            break;
                        case "ETUDIANT":
                            liste.add(new AbonnementEtudiant(code, prix, duree, remise));
                            break;
                    }
                }
            }
        }
        return liste;
    }

    public int countTotalSouscriptions() throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM souscription";
        try (Connection conn = config.Connection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    public List<Abonnement> findAllSouscrits() throws SQLException {
        List<Abonnement> liste = new ArrayList<>();
        String sql = "SELECT a.* FROM abonnement a " +
                "INNER JOIN souscription s ON a.code = s.code_abonnement";

        try (Connection conn = config.Connection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String code = rs.getString("code");
                String type = rs.getString("type_abonnement");
                double prix = rs.getDouble("prix");
                int duree = rs.getInt("duree_jours");
                double remise = rs.getDouble("remise");

                switch (type.toUpperCase()) {
                    case "MENSUEL":
                        liste.add(new AbonnementMensuel(code, prix));
                        break;
                    case "ANNUEL":
                        liste.add(new AbonnementAnnuel(code, prix));
                        break;
                    case "ETUDIANT":
                        liste.add(new AbonnementEtudiant(code, prix, duree, remise));
                        break;
                }
            }
        }
        return liste;
    }
}