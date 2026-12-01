package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;

class ReservationIntegrationTest{
    @Test
    void creerReservation_WhenSalleAndEnseignantExist_Succeeds() {
        // Arrange
        GestionSalles gestionSalles = new GestionSalles();
        GestionEnseignants gestionEnseignants = new GestionEnseignants();
        GestionReservations gestionReservations = new GestionReservations();

        Salle salle = new Salle(101, "Salle A", 30, List.of("WiFi"));

        Enseignant enseignant =
                new Enseignant(50, "Ahmed", "Ali", "ahmed@gmail.com");

        gestionSalles.ajouterSalle(salle);
        gestionEnseignants.ajouterEnseignant(enseignant);

        // Your implementation:
        // 1. Retrieve the registered objects
        Salle salleTest = gestionSalles.rechercherSalleParId(101);
        Enseignant enseignantTest = gestionEnseignants.rechercherEnseignantParId(50);
        LocalDateTime debut = LocalDateTime.of(2026,12,01,9,30);
        LocalDateTime fin = LocalDateTime.of(2026,12,01,10,30);
        // 2. Create a reservation
        Reservation reservation = new Reservation(202,salleTest,enseignantTest,debut,fin);
        // 3. Register it
        boolean result = gestionReservations.ajouterReservation(reservation);
        // 4. Assert that it was stored successfully
        assertTrue(result);
        assertEquals(1, gestionReservations.getReservations().size());
        assertSame(reservation, gestionReservations.getReservations().get(0));
        assertSame(salleTest, reservation.getSalle());
        assertSame(enseignantTest, reservation.getEnseignant());
        assertNotNull(salleTest);
        assertNotNull(enseignantTest);}
}