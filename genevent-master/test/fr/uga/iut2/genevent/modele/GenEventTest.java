package fr.uga.iut2.genevent.modele;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

/**
 * Tests unitaires pour la classe GenEvent.
 *
 * Les tests couvrent :
 * - la gestion de la liste de jeux (ajout et récupération) ;
 * - l’ajout d’un tournoi dans la collection d’événements ;
 * - le comportement de addJeu pour un nouveau jeu et pour un doublon.
 */
public class GenEventTest {

    /**
     * Vérifie que la liste de jeux est vide à la création,
     * qu’un jeu peut être ajouté, qu’un doublon est refusé
     * et que la liste contient bien les éléments attendus.
     */
    @Test
    public void testGetJeux() {
        GenEvent genEvent = new GenEvent();

        assertTrue(genEvent.getJeux().isEmpty());

        assertTrue(genEvent.addJeu("Jeu1"));
        genEvent.addJeu("Jeu2");

        assertEquals(2, genEvent.getJeux().size());
        assertTrue(genEvent.getJeux().contains("Jeu1"));
        assertTrue(genEvent.getJeux().contains("Jeu2"));

        assertFalse(genEvent.addJeu("Jeu1"));
    }

    /**
     * Vérifie que la méthode nouveauxTournoi ajoute
     * correctement un tournoi à la liste des événements.
     */
    @Test
    public void testNouveauxTournoi() {
        GenEvent genEvent = new GenEvent();
        Bracket tournoi = new Bracket("TournoiTest", new Date(), 10, 12, "JeuTest", 8);

        genEvent.nouveauxTournoi(tournoi);

        assertEquals(1, genEvent.getEvenements().size());
        assertTrue(genEvent.getEvenements().contains(tournoi));
    }

    /**
     * Vérifie qu’un jeu absent est ajouté avec succès.
     */
    @Test
    void testAddJeuNouveauJeu() {
        GenEvent genEvent = new GenEvent();
        boolean result = genEvent.addJeu("Super Smash Bros");
        assertTrue(result, "Le jeu devrait être ajouté car il n'existait pas encore");
        assertTrue(genEvent.getJeux().contains("Super Smash Bros"));
    }

    /**
     * Vérifie que l’ajout d’un jeu déjà présent renvoie false
     * et qu’aucun doublon n’est créé dans la liste.
     */
    @Test
    void testAddJeuDejaExistant() {
        GenEvent genEvent = new GenEvent();
        genEvent.addJeu("League of Legends");
        boolean result = genEvent.addJeu("League of Legends");
        assertFalse(result, "Le jeu ne doit pas être ajouté deux fois");
        assertEquals(1, genEvent.getJeux().size(), "Il ne doit y avoir qu'un seul jeu dans la liste");
    }
}
