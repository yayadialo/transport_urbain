package service;

import dao.UsagerDAO;
import entities.Usager;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import repository.Iusager;

public class UsagerService implements Iusager {
    private final UsagerDAO usagerDAO = new UsagerDAO();

    @Override
    public void ajouterUsager(Usager u) {
        try {
            if (usagerDAO.findById(u.getNumeroId()) != null) {
                throw new IllegalArgumentException("Un usager avec l'ID '" + u.getNumeroId() + "' existe déjà.");
            }
            usagerDAO.save(u);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public Usager rechercher(String id) {
        try {
            return usagerDAO.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public List<Usager> rechercherParNom(String mot) {
        try {
            return usagerDAO.findByNom(mot);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public Set<String> listerEmails() {
        Set<String> emails = new HashSet<>();
        for (Usager u : listerTous()) {
            emails.add(u.getEmail());
        }
        return emails;
    }

    @Override
    public List<Usager> listerTous() {
        try {
            return usagerDAO.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }
}