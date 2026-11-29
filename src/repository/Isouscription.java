package repository;

import entities.Abonnement;
import exceptions.AbonnementDejaSouscritException;
import exceptions.LimiteAbonnementException;
import exceptions.UsagerInexistantException;
import java.util.List;

public interface Isouscription {
    void souscrire(String idUsager, Abonnement ab)
            throws UsagerInexistantException, AbonnementDejaSouscritException, LimiteAbonnementException;
    List<Abonnement> abonnementsUsager(String idUsager) throws UsagerInexistantException;
    int nombreTotalSouscriptions();
    double totalRevenuActuel();
}