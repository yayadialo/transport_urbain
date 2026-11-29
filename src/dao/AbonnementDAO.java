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

public class AbonnementDAO {

    public void save(Abonnement ab) throws SQLException {
        String sql = "INSERT INTO abonnement (code, type_abonnement, prix, duree_jours, remise) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, ab.getCode());
            pstmt.setString(2, ab.getType());

            if (ab instanceof AbonnementEtudiant) {
                AbonnementEtudiant abEtu = (AbonnementEtudiant) ab;
                double prixBase = abEtu.getPrix() / (1 - abEtu.getRemise() / 100.0);
                pstmt.setDouble(3, prixBase);
                pstmt.setInt(4, abEtu.getDureeJours());
                pstmt.setDouble(5, abEtu.getRemise());
            } else {
                pstmt.setDouble(3, ab.getPrix());
                pstmt.setInt(4, ab.getDureeJours());
                pstmt.setDouble(5, 0.0);
            }

            pstmt.executeUpdate();
        }
    }

    public Abonnement findByCode(String code) throws SQLException {
        String sql = "SELECT * FROM abonnement WHERE code = ?";
        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, code);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToAbonnement(rs);
                }
            }
        }
        return null;
    }

    public List<Abonnement> findAll() throws SQLException {
        List<Abonnement> liste = new ArrayList<>();
        String sql = "SELECT * FROM abonnement";
        try (Connection conn = config.Connection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                liste.add(mapResultSetToAbonnement(rs));
            }
        }
        return liste;
    }

    public List<Abonnement> findByType(String type) throws SQLException {
        List<Abonnement> liste = new ArrayList<>();
        String sql = "SELECT * FROM abonnement WHERE LOWER(type_abonnement) = LOWER(?)";
        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, type);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    liste.add(mapResultSetToAbonnement(rs));
                }
            }
        }
        return liste;
    }

    private Abonnement mapResultSetToAbonnement(ResultSet rs) throws SQLException {
        String code = rs.getString("code");
        String type = rs.getString("type_abonnement");
        double prix = rs.getDouble("prix");
        int duree = rs.getInt("duree_jours");
        double remise = rs.getDouble("remise");

        switch (type.toUpperCase()) {
            case "MENSUEL":
                return new AbonnementMensuel(code, prix);
            case "ANNUEL":
                return new AbonnementAnnuel(code, prix);
            case "ETUDIANT":
                return new AbonnementEtudiant(code, prix, duree, remise);
            default:
                throw new SQLException("Type d'abonnement inconnu en base : " + type);
        }
    }
}