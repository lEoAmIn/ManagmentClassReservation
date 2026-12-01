package org.example;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.format.DateTimeParseException;

public class MenuPrincipal {
    private final GestionSalles gestionSalles ;
    private final GestionEnseignants gestionEnseignants;
    private final GestionReservations gestionReservations;
    public MenuPrincipal(){
        gestionSalles = new GestionSalles();
        gestionEnseignants = new GestionEnseignants();
        gestionReservations = new GestionReservations();
    }
    public void afficherSalles() {
        for (Salle salle : gestionSalles.getSalles()) {
            System.out.println("ID : %d | %s | capacite : %d"
                    .formatted(salle.getId(), salle.getNom(), salle.getCapacite() ));
        }
    }
    public void ajouterSalle(Scanner scanner) {
        List<String> equipments = new ArrayList<>();
        System.out.println("===== AJOUTER UNE SALLE =====");
        System.out.println("entrer l'ID de salle :");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Erreur : veuillez saisir un ID numérique.");
            return;
        }
        System.out.print("Nom de la salle : ");
        String nom = scanner.nextLine();
        System.out.print("Capacité : ");
        int capacite ;
        try {
            capacite = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Erreur : veuillez saisir une capacité numérique.");
            return;
        }
        try {
            Salle salle = new Salle(id,nom,capacite,equipments);

            boolean result = gestionSalles.ajouterSalle(salle);

            if (result) {
                System.out.println("Salle ajoutée avec succès !");
            } else {
                System.out.println("Erreur : cet ID de salle existe déjà.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
    //////////// rechercher Salle Par Id method

    public void rechercherSalleParId(int id){
        if(id <= 0 ) {
            System.out.println("Enter un positive ID");
            return;
        }
        Salle salle = gestionSalles.rechercherSalleParId(id);
        if (salle == null){
            System.out.println("n'exist pas une salle ayant cette Id "+id);
        }else {
            System.out.println("salle trouvee");
            System.out.println("ID : %d | %s | capacite : %d"
                    .formatted(salle.getId(), salle.getNom(), salle.getCapacite() ));
        }
    }
    public void ajouterEnseignant(Scanner scanner) {
        try {
            System.out.println("===== AJOUTER UN ENSEIGNANT =====");

            System.out.print("ID : ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Nom : ");
            String nom = scanner.nextLine();

            System.out.print("Prénom : ");
            String prenom = scanner.nextLine();

            System.out.print("Email : ");
            String email = scanner.nextLine();

            Enseignant enseignant =
                    new Enseignant(id, nom, prenom, email);

            boolean result = gestionEnseignants.ajouterEnseignant(enseignant);

            if (result) {
                System.out.println("Enseignant ajouté avec succès !");
            } else {
                System.out.println("Erreur : cet ID existe déjà.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Erreur : veuillez saisir un ID numérique.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void afficherEnseignants() {
        List<Enseignant> enseignants = gestionEnseignants.getEnseignants();

        if (enseignants.isEmpty()) {
            System.out.println("Aucun enseignant enregistré.");
            return;
        }

        for (Enseignant enseignant : enseignants) {
            System.out.println(
                    "ID : %d | Nom : %s | Prénom : %s | Email : %s"
                            .formatted(
                                    enseignant.getId(),
                                    enseignant.getNom(),
                                    enseignant.getPrenom(),
                                    enseignant.getEmail()
                            )
            );
        }
    }

    public void rechercherEnseignant(Scanner scanner) {
        try {
            System.out.print("ID de l'enseignant : ");
            int id = Integer.parseInt(scanner.nextLine());

            if (id <= 0) {
                System.out.println("Erreur : l'ID doit être positif.");
                return;
            }

            Enseignant enseignant =
                    gestionEnseignants.rechercherEnseignantParId(id);

            if (enseignant == null) {
                System.out.println("Aucun enseignant trouvé avec cet ID.");
                return;
            }

            System.out.println(
                    "ID : %d | Nom : %s | Prénom : %s | Email : %s"
                            .formatted(
                                    enseignant.getId(),
                                    enseignant.getNom(),
                                    enseignant.getPrenom(),
                                    enseignant.getEmail()
                            )
            );

        } catch (NumberFormatException e) {
            System.out.println("Erreur : veuillez saisir un ID numérique.");
        }
    }
    public void creerReservation(Scanner scanner) {
        try{
            System.out.println("===== AJOUTER UN Reservation =====");

            System.out.print("ID du Reservation  : ");
            int id  = Integer.parseInt(scanner.nextLine());

            System.out.print("ID du salle : ");
            int idSalle  = Integer.parseInt(scanner.nextLine());

            System.out.print("ID du Enseignant : ");
            int idEnseignant  = Integer.parseInt(scanner.nextLine());

            System.out.print("date de debut saus format  \"2007-12-03T10:15:30\" : ");
            LocalDateTime debut = LocalDateTime.parse(scanner.nextLine());

            System.out.print("date de fin saus format  \"2007-12-03T10:15:30\" : ");
            LocalDateTime fin = LocalDateTime.parse(scanner.nextLine());

            Salle salle = gestionSalles.rechercherSalleParId(idSalle);

            Enseignant enseignant =
                    gestionEnseignants.rechercherEnseignantParId(idEnseignant);
            if (salle == null  || enseignant == null) {
                System.out.println("Erreur : salle ou enseignant introuvable.");
                return;
            }

            Reservation reservation =
                    new Reservation(id, salle, enseignant, debut, fin);

            boolean result =
                    gestionReservations.ajouterReservation(reservation);

            if (result) {
                System.out.println("Réservation créée avec succès !");
            } else {
                System.out.println("Erreur : ID de réservation déjà utilisé ou conflit horaire.");
            }

        }catch (NumberFormatException e) {
            System.out.println("Erreur : veuillez saisir un ID numérique.");
        }catch (IllegalArgumentException e ){
            System.out.println(e.getMessage());
        }catch (DateTimeParseException e) {
            System.out.println("Erreur : format de date invalide.");
        }
    }
    public void afficherReservations() {
        List<Reservation> reservations =
                gestionReservations.getReservations();

        if (reservations.isEmpty()) {
            System.out.println("Aucune réservation enregistrée.");
            return;
        }

        System.out.println("===== LISTE DES RÉSERVATIONS =====");

        for (Reservation reservation : reservations) {
            System.out.println(
                    "ID : %d | Salle : %s | Enseignant : %s %s | Début : %s | Fin : %s"
                            .formatted(
                                    reservation.getId(),
                                    reservation.getSalle().getNom(),
                                    reservation.getEnseignant().getNom(),
                                    reservation.getEnseignant().getPrenom(),
                                    reservation.getDebut(),
                                    reservation.getFin()
                            )
            );
        }
    }
    public void afficherMenu(){
        System.out.print("===== GESTION DES RÉSERVATIONS =====\n" +
                "\n" +
                "1. Ajouter une salle\n" +
                "2. Afficher les salles\n" +
                "3. Rechercher une salle\n" +
                "4. Ajouter un enseignant\n" +
                "5. Afficher les enseignants\n" +
                "6. Rechercher un enseignant\n" +
                "7. Créer une réservation\n" +
                "8. Afficher les réservations\n" +
                "0. Quitter\n" +
                "\n" +
                "Votre choix :");
    }
    public void demarrer() {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;
        while (continuer) {
            this.afficherMenu();
            String choix = scanner.nextLine();
            switch (choix) {
                case "7":
                    creerReservation(scanner);
                    break;

                case "8":
                    afficherReservations();
                    break;
                case "4":
                    ajouterEnseignant(scanner);
                    break;

                case "5":
                    afficherEnseignants();
                    break;

                case "6":
                    rechercherEnseignant(scanner);
                    break;
                case "3":
                    try {
                        System.out.println("entre Id de salle tu veux ");
                        int id = Integer.parseInt(scanner.nextLine());
                        rechercherSalleParId(id);
                    }catch (NumberFormatException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case "2":
                    afficherSalles();
                    break;
                case "1":
                    ajouterSalle(scanner);
                    break;
                case "0":
                    System.out.println("Au revoir !");
                    continuer = false;
                    break;

                default:
                    System.out.println("Choix invalide");
            }
        }
    }
}
