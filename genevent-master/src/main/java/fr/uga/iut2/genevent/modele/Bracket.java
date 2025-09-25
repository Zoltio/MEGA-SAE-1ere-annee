package fr.uga.iut2.genevent.modele;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.logging.Logger;


/**
 * Classe représentant un tournoi sous forme de bracket (arbre à élimination).
 * Hérite de la classe Tournoi.
 */

public class Bracket extends Tournoi {
    private HashMap<Affrontement, Integer> brackets;
    private String jeu;
    private ArrayList<Joueur> joueurs;
    private HashMap<Joueur, Integer> classement;
    private int nbJoueurs, nbBrackets, bracketActuel;
    private static final Logger logger = Logger.getLogger(Bracket.class.getName());


    /**
     * Constructeur de Bracket.
     * Initialise les attributs et crée les brackets (manches).
     *
     * @param nom         Nom du tournoi
     * @param dateTournoi Date du tournoi
     * @param heureDebut  Heure de début du tournoi
     * @param heureFin    Heure de fin du tournoi
     * @param jeu         Le jeu concerné par le tournoi
     * @param nbJoueurs   Nombre de joueurs participants
     */


    public Bracket(String nom, Date dateTournoi, int heureDebut, int heureFin, String jeu, int nbJoueurs) {
        super(nom, dateTournoi, heureDebut, heureFin, jeu);
        this.jeu = jeu;
        joueurs = new ArrayList<>();
        classement = new HashMap<>();
        brackets = new HashMap<>();
        this.nbJoueurs = nbJoueurs;
        bracketActuel = 0;
        setUp();
    }

    public Bracket() {
        super();
        joueurs = new ArrayList<>();
        classement = new HashMap<>();
        brackets = new HashMap<>();
        this.nbJoueurs = nbJoueurs;
        bracketActuel = 0;
        setUp();
    }

    /**
     * Initialise le nombre de brackets et crée les brackets correspondants.
     */

    private void setUp() {
        nbBrackets = setNbBrackets(nbJoueurs);
        creerBrackets(nbBrackets);
    }

    /**
     * Passe au round suivant du tournoi.
     * Met à jour le classement et les joueurs restants.
     * Assigne les joueurs aux affrontements du round suivant.
     */

    public void roundSuivant() {
        // Vérifie que tous les joueurs ont joué leur tour
        boolean tousOntJoue = true;
        for (Joueur j : joueurs) {
            if (!j.getTourEstJoue()) {
                tousOntJoue = false;
                break;
            }
        }

        if (tousOntJoue) {
            Iterator<Joueur> iter = joueurs.iterator();
            while (iter.hasNext()) {
                Joueur j = iter.next();
                if (j.getGagne()) {
                    j.setGagne(false);
                } else {
                    classement.put(j, bracketActuel);
                    iter.remove();
                }
                j.setTourEstJoue(false);
            }

            if (joueurs.size() == 1) {
                Joueur j = joueurs.get(0);
                classement.put(j, bracketActuel + 1);
                joueurs.clear();  // On vide la liste des joueurs restants
                return;           // Plus rien à faire, fin du tournoi
            }
        }

        bracketActuel++;

        // Mise à jour des affrontements pour le prochain round
        int i = 0;
        for (Affrontement a : brackets.keySet()) {
            // On vérifie avant d'accéder à joueurs.get(i + 1)
            if (i + 1 >= joueurs.size()) {
                // Pas assez de joueurs pour remplir cet affrontement, on peut stopper ou gérer autrement
                break;
            }
            a.setJoueur1(joueurs.get(i));
            a.setJoueur2(joueurs.get(i + 1));
            i += 2;
        }
    }


    /**
     * Calcule le nombre de brackets (manches) nécessaires selon le nombre de joueurs.
     *
     * @param nbJoueur Nombre de joueurs
     * @return Nombre de brackets nécessaires
     */

    public int setNbBrackets(int nbJoueur) {
        return setNbBracketsWK(nbJoueur, 0); // commencer à 0 au lieu de 1
    }

    /**
     * Fonction récursive auxiliaire pour calculer le nombre de brackets.
     *
     * @param nbJoueur   Nombre de joueurs restant à traiter
     * @param nbBrackets Nombre actuel de brackets comptabilisés
     * @return Nombre total de brackets nécessaires
     */

    public int setNbBracketsWK(int nbJoueur, int nbBrackets) {
        if (nbJoueur <= 1) { // Condition d'arrêt quand il reste 1 ou 0 joueur
            return nbBrackets;
        } else {
            return setNbBracketsWK(nbJoueur / 2, nbBrackets + 1);
        }
    }

    /**
     * Affichage spécifique du tournoi (non implémenté).
     */

    @Override
    public void affiche() {

    }

    /**
     * Retourne le type du tournoi (ici "Bracket").
     *
     * @return Type de tournoi
     */

    @Override
    public String getType() {
        return "Bracket";
    }

    /**
     * Crée les brackets (manches) selon le nombre de brackets requis.
     * Chaque manche contient un certain nombre d'affrontements.
     *
     * @param nbBrackets Nombre de manches à créer
     */

//    public void creerBrackets(int nbBrackets) {
//        if (nbBrackets == 5) { // pour 32 joueurs
//            for (int i = 0; i < 31; i++) {
//                if (i < 16) { // 16 affrontements de première manche
//                    brackets.put(new Affrontement(this), 5);
//                } else if (i < 24) { // 8 affrontements de deuxième manche
//                    brackets.put(new Affrontement(this), 4);
//                } else if (i < 28) { // 4 affrontements de troisième manche
//                    brackets.put(new Affrontement(this), 3);
//                } else if (i < 30) { // 2 affrontements de quatrième manche
//                    brackets.put(new Affrontement(this), 2);
//                } else { // 1 affrontement de finale
//                    brackets.put(new Affrontement(this), 1);
//                }
//                i++;
//            }
//        } else if (nbBrackets == 4) { // pour 16 joueurs
//            for (int i = 0; i < 15; i++) {
//                if (i < 8) { // 8 affrontements de première manche
//                    brackets.put(new Affrontement(this), 4);
//                } else if (i < 12) { // 4 affrontements de deuxième manche
//                    brackets.put(new Affrontement(this), 3);
//                } else if (i < 14) { // 2 affrontements de troisième manche
//                    brackets.put(new Affrontement(this), 2);
//                } else { // 1 affrontement de finale
//                    brackets.put(new Affrontement(this), 1);
//                }
//                i++;
//            }
//        } else if (nbBrackets == 3) { // pour 8 joueurs
//            for (int i = 0; i < 7; i++) {
//                if (i < 4) { // 4 affrontements de première manche
//                    brackets.put(new Affrontement(this), 3);
//                } else if (i < 2) { // 2 affrontements de deuxième manche
//                    brackets.put(new Affrontement(this), 2);
//                } else { // 1 affrontement de finale
//                    brackets.put(new Affrontement(this), 1);
//                }
//                i++;
//            }
//        } else if (nbBrackets == 2) { // pour 4 joueurs
//            for (int i = 0; i < 3; i++) {
//                if (i < 2) { // 2 affrontements de première manche
//                    brackets.put(new Affrontement(this), 2);
//                } else { // 1 affrontement de finale
//                    brackets.put(new Affrontement(this), 1);
//                }
//                i++;
//            }
//        } else if (nbBrackets == 1) { // pour 2 joueurs
//            brackets.put(new Affrontement(this), 1); // 1 affrontement de finale
//        }
//    }


    public void creerBrackets(int nbBrackets) {
        logger.info("Création des brackets pour nbBrackets = " + nbBrackets);

        if (nbBrackets == 5) { // pour 32 joueurs
            logger.info("Création des 31 affrontements pour 32 joueurs (5 manches)");
            for (int i = 0; i < 31; i++) {
                if (i < 16) {
                    brackets.put(new Affrontement(this), 5);
                    logger.fine("Manche 1 : Affrontement " + i);
                } else if (i < 24) {
                    brackets.put(new Affrontement(this), 4);
                    logger.fine("Manche 2 : Affrontement " + i);
                } else if (i < 28) {
                    brackets.put(new Affrontement(this), 3);
                    logger.fine("Manche 3 : Affrontement " + i);
                } else if (i < 30) {
                    brackets.put(new Affrontement(this), 2);
                    logger.fine("Manche 4 : Affrontement " + i);
                } else {
                    brackets.put(new Affrontement(this), 1);
                    logger.fine("Finale : Affrontement " + i);
                }
                i++;
            }
        } else if (nbBrackets == 4) { // pour 16 joueurs
            logger.info("Création des 15 affrontements pour 16 joueurs (4 manches)");
            for (int i = 0; i < 15; i++) {
                if (i < 8) {
                    brackets.put(new Affrontement(this), 4);
                    logger.fine("Manche 1 : Affrontement " + i);
                } else if (i < 12) {
                    brackets.put(new Affrontement(this), 3);
                    logger.fine("Manche 2 : Affrontement " + i);
                } else if (i < 14) {
                    brackets.put(new Affrontement(this), 2);
                    logger.fine("Manche 3 : Affrontement " + i);
                } else {
                    brackets.put(new Affrontement(this), 1);
                    logger.fine("Finale : Affrontement " + i);
                }
                i++;
            }
        } else if (nbBrackets == 3) { // pour 8 joueurs
            logger.info("Création des 7 affrontements pour 8 joueurs (3 manches)");
            for (int i = 0; i < 7; i++) {
                if (i < 4) {
                    brackets.put(new Affrontement(this), 3);
                    logger.fine("Manche 1 : Affrontement " + i);
                } else if (i < 6) {
                    brackets.put(new Affrontement(this), 2);
                    logger.fine("Manche 2 : Affrontement " + i);
                } else {
                    brackets.put(new Affrontement(this), 1);
                    logger.fine("Finale : Affrontement " + i);
                }
                i++;
            }
        } else if (nbBrackets == 2) { // pour 4 joueurs
            logger.info("Création des 3 affrontements pour 4 joueurs (2 manches)");
            for (int i = 0; i < 3; i++) {
                if (i < 2) {
                    brackets.put(new Affrontement(this), 2);
                    logger.fine("Manche 1 : Affrontement " + i);
                } else {
                    brackets.put(new Affrontement(this), 1);
                    logger.fine("Finale : Affrontement " + i);
                }
                i++;
            }
        } else if (nbBrackets == 1) { // pour 2 joueurs
            logger.info("Création d’un seul affrontement pour 2 joueurs (finale)");
            brackets.put(new Affrontement(this), 1);
        } else {
            logger.warning("Valeur de nbBrackets invalide : " + nbBrackets);
        }

        logger.info("Création des brackets terminée.");
    }

public ArrayList<Joueur> getJoueurs() {
    return joueurs;
}

public HashMap<Joueur, Integer> getClassement() {
    return classement;
}

public HashMap<Affrontement, Integer> getBrackets() {
    return brackets;
}

public int getBracketActuel() {
    return bracketActuel;
}

}
