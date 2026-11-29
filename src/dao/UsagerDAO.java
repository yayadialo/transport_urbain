package dao;

import entities.Usager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UsagerDAO {

    public void save(Usager u) throws SQLException {
        String sql = "INSERT INTO usager (numero_id, nom, email, age) VALUES (?, ?, ?, ?)";
        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, u.getNumeroId());
            pstmt.setString(2, u.getNom());
            pstmt.setString(3, u.getEmail());
            pstmt.setInt(4, u.getAge());
            pstmt.executeUpdate();
        }
    }

    public Usager findById(String id) throws SQLException {
        String sql = "SELECT * FROM usager WHERE numero_id = ?";
        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Usager(
                            rs.getString("numero_id"),
                            rs.getString("nom"),
                            rs.getString("email"),
                            rs.getInt("age")
                    );
                }
            }
        }
        return null;
    }

    public List<Usager> findByNom(String mot) throws SQLException {
        List<Usager> liste = new ArrayList<>();
        String sql = "SELECT * FROM usager WHERE LOWER(nom) LIKE LOWER(?)";
        try (Connection conn = config.Connection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + mot + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Usager(
                            rs.getString("numero_id"),
                            rs.getString("nom"),
                            rs.getString("email"),
                            rs.getInt("age")
                    ));
                }
            }
        }
        return liste;
    }

    public List<Usager> findAll() throws SQLException {
        List<Usager> liste = new ArrayList<>();
        String sql = "SELECT * FROM usager";
        try (Connection conn = config.Connection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                liste.add(new Usager(
                        rs.getString("numero_id"),
                        rs.getString("nom"),
                        rs.getString("email"),
                        rs.getInt("age")
                ));
            }
        }
        return liste;
    }
}