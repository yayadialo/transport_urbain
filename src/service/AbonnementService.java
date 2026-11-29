package service;

import dao.AbonnementDAO;
import entities.Abonnement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import repository.Iabonnement;

public class AbonnementService implements Iabonnement {
    private final AbonnementDAO abonnementDAO = new AbonnementDAO();

    @Override
    public void ajouterAbonnement(Abonnement ab) {
        try {
            if (abonnementDAO.findByCode(ab.getCode()) != null) {
                throw new IllegalArgumentException("Un abonnement avec le code '" + ab.getCode() + "' existe déjà.");
            }
            abonnementDAO.save(ab);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public Abonnement rechercherParCode(String code) {
        try {
            return abonnementDAO.findByCode(code);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public List<Abonnement> rechercherParType(String type) {
        try {
            return abonnementDAO.findByType(type);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public double calculerPrixMoyen() {
        List<Abonnement> liste = listerTous();
        if (liste.isEmpty()) return 0.0;
        double somme = 0;
        for (Abonnement ab : liste) {
            somme += ab.getPrix();
        }
        return somme / liste.size();
    }

    @Override
    public List<Abonnement> trierParPrixAsc() {
        List<Abonnement> liste = new ArrayList<>(listerTous());
        liste.sort(Comparator.comparingDouble(Abonnement::getPrix));
        return liste;
    }

    @Override
    public List<Abonnement> listerTous() {
        try {
            return abonnementDAO.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }
}