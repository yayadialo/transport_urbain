import entities.Abonnement;
import entities.AbonnementAnnuel;
import entities.AbonnementEtudiant;
import entities.AbonnementMensuel;
import entities.Usager;
import java.util.List;
import java.util.Scanner;
import repository.Isouscription;
import repository.Iusager;
import repository.Iabonnement;
import service.AbonnementService;
import service.SouscriptionService;
import service.UsagerService;

public class Main {
    public static void main(String[] args) {
        Iabonnement abonnementService = new AbonnementService();
        Iusager usagerService = new UsagerService();
        Isouscription souscriptionService = new SouscriptionService(usagerService);
        Scanner sc = new Scanner(System.in);
        String choix = "";

        do {
            System.out.println("\n========== GESTION DES ABONNEMENTS DE TRANSPORT ==========");
            System.out.println("a. Ajouter un abonnement");
            System.out.println("b. Ajouter un usager");
            System.out.println("c. Souscrire un abonnement pour un usager");
            System.out.println("d. Afficher les abonnements d'un usager");
            System.out.println("e. Lister tous les usagers");
            System.out.println("f. Lister tous les abonnements");
            System.out.println("g. Rechercher un abonnement par type");
            System.out.println("h. Calculer le prix moyen des abonnements");
            System.out.println("i. Afficher le total des revenus");
            System.out.println("j. Afficher le nombre total de souscriptions");
            System.out.println("q. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextLine().trim().toLowerCase();

            try {
                switch (choix) {
                    case "a":
                        System.out.print("Type (1: Mensuel, 2: Annuel, 3: Etudiant) : ");
                        int typeAb = Integer.parseInt(sc.nextLine());
                        System.out.print("Code : ");
                        String code = sc.nextLine();
                        System.out.print("Prix : ");
                        double prix = Double.parseDouble(sc.nextLine());

                        if (typeAb == 1) {
                            abonnementService.ajouterAbonnement(new AbonnementMensuel(code, prix));
                        } else if (typeAb == 2) {
                            abonnementService.ajouterAbonnement(new AbonnementAnnuel(code, prix));
                        } else if (typeAb == 3) {
                            System.out.print("Durée en jours (>= 7) : ");
                            int duree = Integer.parseInt(sc.nextLine());
                            System.out.print("Remise (0 à 50%) : ");
                            double remise = Double.parseDouble(sc.nextLine());
                            abonnementService.ajouterAbonnement(new AbonnementEtudiant(code, prix, duree, remise));
                        } else {
                            System.out.println("Type invalide.");
                            break;
                        }
                        System.out.println("Abonnement ajouté avec succès !");
                        break;

                    case "b":
                        System.out.print("Numéro ID : ");
                        String id = sc.nextLine();
                        System.out.print("Nom : ");
                        String nom = sc.nextLine();
                        System.out.print("Email : ");
                        String email = sc.nextLine();
                        System.out.print("Âge : ");
                        int age = Integer.parseInt(sc.nextLine());

                        usagerService.ajouterUsager(new Usager(id, nom, email, age));
                        System.out.println("Usager ajouté avec succès !");
                        break;

                    case "c":
                        System.out.print("ID de l'usager : ");
                        String idUsager = sc.nextLine();
                        System.out.print("Code de l'abonnement : ");
                        String codeAb = sc.nextLine();

                        Abonnement abTrouve = abonnementService.rechercherParCode(codeAb);
                        if (abTrouve == null) {
                            System.out.println("Erreur : Abonnement introuvable.");
                        } else {
                            souscriptionService.souscrire(idUsager, abTrouve);
                            System.out.println("Souscription enregistrée avec succès !");
                        }
                        break;

                    case "d":
                        System.out.print("ID de l'usager : ");
                        String idU = sc.nextLine();
                        List<Abonnement> absUsager = souscriptionService.abonnementsUsager(idU);
                        if (absUsager.isEmpty()) {
                            System.out.println("Cet usager n'a aucun abonnement.");
                        } else {
                            absUsager.forEach(System.out::println);
                        }
                        break;

                    case "e":
                        List<Usager> listeU = usagerService.listerTous();
                        if (listeU.isEmpty()) {
                            System.out.println("Aucun usager enregistré.");
                        } else {
                            listeU.forEach(System.out::println);
                        }
                        break;

                    case "f":
                        List<Abonnement> listeA = abonnementService.listerTous();
                        if (listeA.isEmpty()) {
                            System.out.println("Aucun abonnement enregistré.");
                        } else {
                            listeA.forEach(System.out::println);
                        }
                        break;

                    case "g":
                        System.out.print("Type recherché (MENSUEL, ANNUEL, ETUDIANT) : ");
                        String typeRech = sc.nextLine();
                        List<Abonnement> filtres = abonnementService.rechercherParType(typeRech);
                        if (filtres.isEmpty()) {
                            System.out.println("Aucun abonnement pour ce type.");
                        } else {
                            filtres.forEach(System.out::println);
                        }
                        break;

                    case "h":
                        System.out.println("Prix moyen des abonnements : " + abonnementService.calculerPrixMoyen() + " FCFA");
                        break;

                    case "i":
                        System.out.println("Total des revenus actuels : " + souscriptionService.totalRevenuActuel() + " FCFA");
                        break;

                    case "j":
                        System.out.println("Nombre total de souscriptions : " + souscriptionService.nombreTotalSouscriptions());
                        break;

                    case "q":
                        System.out.println("Au revoir !");
                        break;

                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (Exception e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        } while (!choix.equals("q"));

        sc.close();
    }
}