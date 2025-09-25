package fr.uga.iut2.genevent.modele;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour la classe {@link Poule}.
 *
 * Ces tests vérifient notamment la méthode de calcul du nombre de poules
 * ainsi que la récupération du type de tournoi.
 */
public class PouleTest {

    /**
     * Teste la méthode {@link Poule#setNbPoules(int)} qui calcule
     * le nombre de poules nécessaires en fonction du nombre de joueurs.
     *
     * Vérifie plusieurs cas, notamment :
     * - nombre normal (23 joueurs),
     * - nombre nul (0 joueur),
     * - nombre exact pour une poule (5 joueurs).
     */
    @Test
    public void testSetNbPoules() {
        Poule poule = new Poule("Test", new Date(), 10, 18, "JeuTest", 23);

        int nbPoules = poule.setNbPoules(23);
        assertEquals(5, nbPoules);

        assertEquals(0, poule.setNbPoules(0));

        assertEquals(1, poule.setNbPoules(5));
    }

    /**
     * Teste la méthode {@link Poule#getType()} qui doit retourner la chaîne
     * "Poule" correspondant au type du tournoi.
     */
    @Test
    public void testGetType() {
        Poule poule = new Poule("Test", new Date(), 10, 18, "JeuTest", 5);
        assertEquals("Poule", poule.getType());
    }

}
