package repository;

import entities.Abonnement;
import java.util.List;

public interface Iabonnement {
    void ajouterAbonnement(Abonnement ab);
    Abonnement rechercherParCode(String code);
    List<Abonnement> rechercherParType(String type);
    double calculerPrixMoyen();
    List<Abonnement> trierParPrixAsc();
    List<Abonnement> listerTous();
}