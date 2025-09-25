package fr.uga.iut2.genevent.modele;

import junit.framework.TestCase;
import org.junit.Test;

import java.util.ArrayList;

/**
 * Classe de test unitaire pour la classe {@link Agenda}.
 * Ces tests vérifient que l’agenda est correctement initialisé avec les 7 jours de la semaine
 * et que les méthodes de récupération des dates fonctionnent comme attendu.
 */
public class AgendaTest extends TestCase {

    /**
     * Teste l’initialisation de l’agenda avec les jours de la semaine.
     * Vérifie que :
     * - la liste contient bien 7 objets ;
     * - les jours sont correctement nommés et ordonnés de Lundi à Dimanche.
     */
    @Test
    public void testSetUp() {
        Agenda agenda = new Agenda();

        ArrayList<Jour> jours = agenda.getDates();

        // On vérifie qu'il y a bien 7 jours dans la liste
        assertEquals(7, jours.size());

        // Vérifier que les jours ont bien les noms attendus dans le bon ordre
        assertEquals("Lundi", jours.get(0).getNomJour());
        assertEquals("Mardi", jours.get(1).getNomJour());
        assertEquals("Mercredi", jours.get(2).getNomJour());
        assertEquals("Jeudi", jours.get(3).getNomJour());
        assertEquals("Vendredi", jours.get(4).getNomJour());
        assertEquals("Samedi", jours.get(5).getNomJour());
        assertEquals("Dimanche", jours.get(6).getNomJour());
    }

    /**
     * Teste la méthode {@code getDates()} de la classe Agenda.
     * Vérifie que :
     * - la méthode ne retourne pas {@code null} ;
     * - la liste retournée contient au moins un objet ;
     * - les objets de la liste sont bien des instances de {@link Jour}.
     */
    @Test
    public void testGetDates() {
        Agenda agenda = new Agenda();

        ArrayList<Jour> jours = agenda.getDates();

        // Vérifie que getDates ne retourne pas null
        assertNotNull(jours);

        // Vérifie que la liste contient des objets Jour
        assertTrue(jours.size() > 0);
        assertTrue(jours.get(0) instanceof Jour);
    }
}
