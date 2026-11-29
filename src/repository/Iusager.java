package repository;

import entities.Usager;
import java.util.List;
import java.util.Set;

public interface Iusager {
    void ajouterUsager(Usager u);
    Usager rechercher(String id);
    List<Usager> rechercherParNom(String mot);
    Set<String> listerEmails();
    List<Usager> listerTous();
}