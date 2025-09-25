package fr.uga.iut2.genevent.modele;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class JourTest {

    /**
     * Teste que getNomJour retourne bien le nom passé au constructeur.
     */
    @Test
    public void testGetNomJour() {
        Jour jour = new Jour("Lundi");
        assertEquals("Lundi", jour.getNomJour());
    }

    /**
     * Teste que la liste des heures contient bien 12 éléments espacés de 2h de 0 à 22 inclus.
     */
    @Test
    public void testGetHeures() {
        Jour jour = new Jour("Mardi");
        ArrayList<Integer> heures = jour.getHeures();

        // Vérifie que la liste contient 12 heures
        assertEquals(12, heures.size());

        // Vérifie que les heures sont 0, 2, 4, ..., 22
        for (int i = 0; i < 12; i++) {
            assertEquals(i * 2, heures.get(i));
        }
    }
}
