package service;

import dao.SouscriptionDAO;
import entities.Abonnement;
import exceptions.AbonnementDejaSouscritException;
import exceptions.LimiteAbonnementException;
import exceptions.UsagerInexistantException;
import java.sql.SQLException;
import java.util.List;
import repository.Isouscription;
import repository.Iusager;

public class SouscriptionService implements Isouscription {
    private final Iusager usagerService;
    private final SouscriptionDAO souscriptionDAO = new SouscriptionDAO();

    public SouscriptionService(Iusager usagerService) {
        this.usagerService = usagerService;
    }

    @Override
    public void souscrire(String idUsager, Abonnement ab)
            throws UsagerInexistantException, AbonnementDejaSouscritException, LimiteAbonnementException {

        if (usagerService.rechercher(idUsager) == null) {
            throw new UsagerInexistantException("Aucun usager trouvé avec l'ID : " + idUsager);
        }

        try {
            List<Abonnement> listeAb = souscriptionDAO.findAbonnementsByUsager(idUsager);

            if (listeAb.size() >= 5) {
                throw new LimiteAbonnementException("Limite atteinte : un usager ne peut pas avoir plus de 5 abonnements.");
            }

            for (Abonnement existant : listeAb) {
                if (existant.getCode().equalsIgnoreCase(ab.getCode())) {
                    throw new AbonnementDejaSouscritException("Cet usager possède déjà l'abonnement : " + ab.getCode());
                }
            }

            souscriptionDAO.save(idUsager, ab.getCode());
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public List<Abonnement> abonnementsUsager(String idUsager) throws UsagerInexistantException {
        if (usagerService.rechercher(idUsager) == null) {
            throw new UsagerInexistantException("Aucun usager trouvé avec l'ID : " + idUsager);
        }
        try {
            return souscriptionDAO.findAbonnementsByUsager(idUsager);
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public int nombreTotalSouscriptions() {
        try {
            return souscriptionDAO.countTotalSouscriptions();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }

    @Override
    public double totalRevenuActuel() {
        try {
            double revenu = 0;
            for (Abonnement ab : souscriptionDAO.findAllSouscrits()) {
                revenu += ab.getPrix();
            }
            return revenu;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur base de données : " + e.getMessage());
        }
    }
}