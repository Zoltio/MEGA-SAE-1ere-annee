package fr.uga.iut2.genevent.modele;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe Joueur.
 *
 * Ces tests vérifient le comportement des méthodes de gestion
 * des adversaires, des noms, et des indicateurs de victoire
 * et de tour joué.
 */
public class JoueurTest {

    /**
     * Vérifie que la méthode addAdversaire ajoute bien un adversaire
     * unique, et qu’elle ne crée pas de doublons dans la liste.
     */
    @Test
    public void testAddAdversaire() {
        Joueur joueur1 = new Joueur("Dupont");
        Joueur adversaire = new Joueur("Durand");

        assertTrue(joueur1.getAdversaires().isEmpty());

        joueur1.addAdversaire(adversaire);
        assertEquals(1, joueur1.getAdversaires().size());
        assertTrue(joueur1.getAdversaires().contains(adversaire));

        joueur1.addAdversaire(adversaire);
        assertEquals(1, joueur1.getAdversaires().size());
    }

    /**
     * Vérifie que la liste des adversaires est initialisée
     * et accessible, et qu’elle est vide à la création.
     */
    @Test
    public void testGetAdversaires() {
        Joueur joueur = new Joueur("Martin");
        assertNotNull(joueur.getAdversaires());
        assertTrue(joueur.getAdversaires().isEmpty());
    }

    /**
     * Vérifie que le nom du joueur peut être modifié avec setNom.
     */
    @Test
    public void testSetNom() {
        Joueur joueur = new Joueur("Martin");
        joueur.setNom("Durand");
        assertEquals("Durand", joueur.getNom());
    }

    /**
     * Vérifie que getNom retourne le nom correct du joueur.
     */
    @Test
    public void testGetNom() {
        Joueur joueur = new Joueur("Lemoine");
        assertEquals("Lemoine", joueur.getNom());
    }

    /**
     * Vérifie que le statut de victoire (gagne) peut être modifié.
     */
    @Test
    public void testSetGagne() {
        Joueur joueur = new Joueur("Bernard");
        joueur.setGagne(true);
        assertTrue(joueur.getGagne());
    }

    /**
     * Vérifie que le statut de victoire est faux par défaut.
     */
    @Test
    public void testGetGagne() {
        Joueur joueur = new Joueur("Bernard");
        assertFalse(joueur.getGagne());
    }

    /**
     * Vérifie que le statut indiquant si le tour est joué est faux par défaut.
     */
    @Test
    public void testGetTourEstJoue() {
        Joueur joueur = new Joueur("Petit");
        assertFalse(joueur.getTourEstJoue());
    }

    /**
     * Vérifie que le statut du tour joué peut être modifié.
     */
    @Test
    public void testSetTourEstJoue() {
        Joueur joueur = new Joueur("Petit");
        joueur.setTourEstJoue(true);
        assertTrue(joueur.getTourEstJoue());
    }
}
