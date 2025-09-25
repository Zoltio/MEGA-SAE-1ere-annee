package fr.uga.iut2.genevent.modele;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/**
 * Représente un tournoi « poule » : les joueurs sont répartis par groupes
 * (poules) et s’affrontent chacun contre tous les autres joueurs de leur poule.
 *
 * Chaque {@link Affrontement} est stocké dans {@code poules} et associé à une
 * lettre de poule (a, b, c, …).
 * Les scores individuels sont conservés dans {@code joueursScore}.
 */
public class Poule extends Tournoi {

    /** Affrontements indexés par lettre de poule. */
    private HashMap<Affrontement, Character> poules;
    /** Nom du jeu concerné. */
    private String jeu;
    /** Score cumulé de chaque joueur. */
    private HashMap<Joueur, Integer> joueursScore;
    /** Liste des joueurs inscrits dans le tournoi. */
    private ArrayList<Joueur> joueurs;
    /** Nombre total de joueurs. */
    private int nbJoueurs;

    /**
     * Construit un tournoi de type « poule ».
     *
     * @param nom         nom du tournoi
     * @param dateTournoi date du tournoi
     * @param heureDebut  heure de début
     * @param heureFin    heure de fin
     * @param jeu         jeu concerné
     * @param nbJoueurs   nombre total de joueurs inscrits
     */
    public Poule(String nom,
                 Date dateTournoi,
                 int heureDebut,
                 int heureFin,
                 String jeu,
                 int nbJoueurs) {
        super(nom, dateTournoi, heureDebut, heureFin, jeu);
        poules        = new HashMap<>();
        this.jeu      = jeu;
        joueursScore  = new HashMap<>();
        this.nbJoueurs = nbJoueurs;
        setUp();
    }

    /**
     * Calcule le nombre de poules nécessaires en considérant que chaque
     * poule contient 5 joueurs.
     *
     * @param nbJoueurs nombre total de joueurs
     * @return nombre de poules à créer
     */
    public int setNbPoules(int nbJoueurs) {
        return Math.round(nbJoueurs / 5.0f);  // poules de 5 joueurs
    }

    /**
     * Crée les affrontements et les assigne aux différentes poules.
     *
     * @param nbPoules nombre de poules à générer
     */
    public void creerPoules(int nbPoules) {
        int charDepart = 'a';
        int compteur   = 0;
        for (int i = 0; i < nbPoules; i++) {  // lettre de poule
            poules.put(new Affrontement(this), (char) charDepart);
            compteur++;
            // 5 × 5 − 5 = 20 affrontements par poule de 5 joueurs
            if (compteur == 20) {
                compteur   = 0;
                charDepart++;  // lettre suivante
            }
        }
    }

    /**
     * Calcule les scores si tous les affrontements sont terminés.
     */
    public void calculScore() {
        if (verifTousAffrontements()) {
            // Implémentation du calcul à réaliser
        }
    }

    /**
     * Retourne le type de tournoi.
     *
     * @return le type de tournoi, ici « Poule »
     */
    @Override
    public String getType() {
        return "Poule";
    }

    /**
     * Vérifie que tous les joueurs ont disputé l’ensemble de leurs affrontements.
     *
     * @return {@code true} si plus aucun joueur n’a d’adversaire en attente,
     *         sinon {@code false}
     */
    public boolean verifTousAffrontements() {
        boolean condition = true;
        int i = 0;
        while (condition && i < joueurs.size()) {
            if (!joueurs.get(i).getAdversaires().isEmpty()) {
                condition = false;
            }
            i++;
        }
        return condition;
    }

    /**
     * Initialise le tournoi : calcule et crée les poules.
     */
    private void setUp() {
        int nbPoules = setNbPoules(nbJoueurs);
        creerPoules(nbPoules);
    }
}
