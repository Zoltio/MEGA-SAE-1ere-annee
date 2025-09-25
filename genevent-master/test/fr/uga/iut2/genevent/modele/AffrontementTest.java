package fr.uga.iut2.genevent.modele;

import junit.framework.TestCase;
import org.junit.jupiter.api.Test;

/**
 * Classe de test unitaire pour la classe Affrontement.
 */
public class AffrontementTest extends TestCase {

    /**
     * Vérifie la création d’un affrontement et l’attribution des deux joueurs.
     */
    @Test
    public void testCreationAffrontement() {
        Tournoi tournoi = new Bracket("Tournoi", null, 10, 12, "Uno", 2);
        Joueur j1 = new Joueur("Alice");
        Joueur j2 = new Joueur("bobi");

        Affrontement affrontement = new Affrontement(tournoi);
        affrontement.setJoueur1(j1);
        affrontement.setJoueur2(j2);

        assertEquals(j1, affrontement.getJoueur1());
        assertEquals(j2, affrontement.getJoueur2());
    }

    /**
     * Vérifie que les setters et getters des joueurs fonctionnent correctement.
     */
    @Test
    public void testSettersJoueur() {
        Tournoi tournoi = new Bracket("Tournoi", null, 10, 12, "Uno", 2);
        Affrontement affrontement = new Affrontement(tournoi);

        Joueur j1 = new Joueur("Alice");
        Joueur j2 = new Joueur("bobi");

        affrontement.setJoueur1(j1);
        affrontement.setJoueur2(j2);

        assertEquals(j1, affrontement.getJoueur1());
        assertEquals(j2, affrontement.getJoueur2());
    }

    /**
     * Vérifie que la méthode setJoueur1Gagnant :
     * - marque le joueur 1 comme gagnant ;
     * - laisse le joueur 2 comme perdant ;
     * - retire les deux joueurs mutuellement de leur liste d’adversaires.
     */
    @Test
    public void testSetJoueur1Gagnant() {
        Tournoi tournoi = new Bracket("Tournoi", null, 10, 12, "Uno", 2);
        Joueur j1 = new Joueur("Alice");
        Joueur j2 = new Joueur("bobi");

        // Ajouter mutuellement comme adversaires pour tester leur suppression
        j1.addAdversaire(j2);
        j2.addAdversaire(j1);

        Affrontement affrontement = new Affrontement(tournoi);
        affrontement.setJoueur1(j1);
        affrontement.setJoueur2(j2);

        // Action : joueur 1 gagne
        affrontement.setJoueur1Gagnant();

        assertTrue(j1.getGagne()); // j1 est gagnant
        assertFalse(j2.getGagne()); // j2 ne l’est pas
        assertFalse(j1.getAdversaires().contains(j2)); // j2 retiré des adversaires de j1
        assertFalse(j2.getAdversaires().contains(j1)); // j1 retiré des adversaires de j2
    }
}
