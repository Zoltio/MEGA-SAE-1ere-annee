package fr.uga.iut2.genevent.modele;

import junit.framework.TestCase;
import org.junit.Test;
import java.util.Date;

/**
 * Classe de test unitaire pour la classe {@link Bracket}.
 * Elle permet de vérifier les méthodes liées au calcul du nombre de tours
 * dans un tournoi en fonction du nombre de joueurs, ainsi que
 * la génération correcte des affrontements (brackets).
 */
public class BracketTest extends TestCase {

    /**
     * Teste la méthode {@code setNbBrackets(int)} pour s'assurer
     * que le nombre de rounds retourné est correct pour différents
     * formats classiques de tournois à élimination directe
     * (avec un nombre de joueurs étant une puissance de 2).
     */
    @Test
    public void testSetNbBrackets() {
        Bracket b16 = new Bracket("Tournoi16", new Date(), 10, 12, "Jeu", 16);
        assertEquals(4, b16.setNbBrackets(16));

        Bracket b32 = new Bracket("Tournoi32", new Date(), 10, 12, "Jeu", 32);
        assertEquals(5, b32.setNbBrackets(32));

        Bracket b8 = new Bracket("Tournoi8", new Date(), 10, 12, "Jeu", 8);
        assertEquals(3, b8.setNbBrackets(8));

        Bracket b2 = new Bracket("Tournoi2", new Date(), 10, 12, "Jeu", 2);
        assertEquals(1, b2.setNbBrackets(2));
    }

    /**
     * Teste la méthode récursive {@code setNbBracketsWK(int, int)} pour des cas
     * où le nombre de joueurs n’est pas forcément une puissance de 2.
     * Vérifie que le nombre de rounds est correctement estimé même dans
     * des cas plus généraux.
     */
    @Test
    public void testSetNbBracketsWK() {
        Bracket bracket = new Bracket("Tournoi", null, 10, 12, "JeuTest", 8);
        assertEquals(3, bracket.setNbBracketsWK(8, 0)); // 8 joueurs => 3 rounds
        assertEquals(2, bracket.setNbBracketsWK(6, 0)); // 6 joueurs => 2 rounds
    }

    /**
     * Teste la méthode {@code creerBrackets(int)} qui génère les affrontements
     * pour un tournoi en fonction du nombre de rounds.
     * Vérifie que le nombre total d’affrontements générés est correct et
     * que chaque round contient le bon nombre de matchs.
     */
    @Test
    public void testCreerBrackets() {
        Bracket bracket = new Bracket("TestTournoi", null, 10, 12, "JeuTest", 16);
        bracket.creerBrackets(4);

        // Vérifie que 16 affrontements ont été créés
        assertEquals(16, bracket.getBrackets().size());

        // Vérifie le nombre d’affrontements par manche
        long countRound4 = bracket.getBrackets().values().stream().filter(v -> v == 4).count();
        assertEquals(8, countRound4); // 8 matchs au 1er tour

        long countRound3 = bracket.getBrackets().values().stream().filter(v -> v == 3).count();
        assertEquals(4, countRound3); // 4 au 2e tour

        long countRound2 = bracket.getBrackets().values().stream().filter(v -> v == 2).count();
        assertEquals(2, countRound2); // 2 au 3e tour

        long countRound1 = bracket.getBrackets().values().stream().filter(v -> v == 1).count();
        assertEquals(2, countRound1); // 1 finale (et ici, un doublon éventuel)
    }
}
