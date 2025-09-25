package fr.uga.iut2.genevent.modele;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class TournoiTest {

    @Test
    public void testAddJoueur() {
        Tournoi tournoi = new Tournoi("Test", new Date(), 10, 12, "JeuTest") {
            // classe anonyme car Tournoi est abstraite
        };
        Joueur joueur = new Joueur("Alice");
        tournoi.addJoueur(joueur);
        assertTrue(tournoi.getJoueurs().contains(joueur));

        // test ajout doublon
        tournoi.addJoueur(joueur);
        assertEquals(1, tournoi.getJoueurs().size());
    }

    @Test
    public void testGetJoueurs() {
        Tournoi tournoi = new Tournoi("Test", new Date(), 10, 12, "JeuTest") {};
        assertNotNull(tournoi.getJoueurs());
        assertEquals(0, tournoi.getJoueurs().size());
    }

    @Test
    public void testGetType() {
        Tournoi tournoi = new Tournoi("Test", new Date(), 10, 12, "JeuTest") {};
        assertEquals("Tournoi", tournoi.getType());
    }

    @Test
    public void testLancerTournoi() {
        Tournoi tournoi = new Tournoi("Test", new Date(), 10, 20, "JeuTest") {};
        assertDoesNotThrow(() -> tournoi.lancerTournoi());

        Tournoi tournoiLong = new Tournoi("Test", new Date(), 0, 25, "JeuTest") {};
        assertThrows(dureeException.class, tournoiLong::lancerTournoi);

        // Cas valide pour lever timeException
        Tournoi tournoiTardif = new Tournoi("Test", new Date(), 23, 25, "JeuTest") {};
        assertThrows(timeException.class, tournoiTardif::lancerTournoi);
    }


    @Test
    public void testAffiche() {
        Tournoi tournoi = new Tournoi("Test", new Date(), 10, 20, "JeuTest") {};
        assertDoesNotThrow(tournoi::affiche);
    }

    @Test
    public void testGetSetNom() {
        Tournoi tournoi = new Tournoi("Test", new Date(), 10, 20, "JeuTest") {};
        assertEquals("Test", tournoi.getNom());
        tournoi.setNom("NouveauNom");
        assertEquals("NouveauNom", tournoi.getNom());
    }
}
