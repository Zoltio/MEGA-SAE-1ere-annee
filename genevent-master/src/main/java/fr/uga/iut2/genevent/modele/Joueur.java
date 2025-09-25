package fr.uga.iut2.genevent.modele;

import java.util.ArrayList;

/**
 * Représente un joueur inscrit à un tournoi.
 * Stocke ses informations personnelles, son état de victoire et la liste
 * de ses adversaires rencontrés.
 */
public class Joueur {

    /**
     * Nom de famille du joueur.
     */
    private String nom;
    /**
     * Indique si le joueur a gagné son dernier affrontement.
     */
    private boolean gagne;
    /**
     * Indique si le joueur a déjà disputé son match du tour en cours.
     */
    private boolean tourEstJoue;
    /**
     * Liste des adversaires déjà rencontrés.
     */
    private final ArrayList<Joueur> adversaires;

    /**
     * Crée un joueur avec le nom et le prénom donnés.
     *
     * @param nom    nom de famille
     */
    public Joueur(String nom) {
        this.nom = nom;
        this.gagne = false;
        this.tourEstJoue = false;
        this.adversaires = new ArrayList<>();
    }

    /**
     * Ajoute un adversaire à la liste s’il n’y figure pas déjà.
     *
     * @param adversaire joueur affronté
     */
    public void addAdversaire(Joueur adversaire) {
        if (!adversaires.contains(adversaire)) {
            adversaires.add(adversaire);
        }
    }

    /**
     * Retourne la liste des adversaires déjà rencontrés.
     *
     * @return liste d’adversaires
     */
    public ArrayList<Joueur> getAdversaires() {
        return adversaires;
    }

    // --- Accesseurs et mutateurs simples ---

    /**
     * @param nom nouveau nom de famille
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * @return nom de famille
     */
    public String getNom() {
        return nom;
    }


    /**
     * @param gagne true si le joueur a gagné
     */
    public void setGagne(boolean gagne) {
        this.gagne = gagne;
    }

    /**
     * @return true si le joueur a gagné son dernier match
     */
    public boolean getGagne() {
        return gagne;
    }

    /**
     * @return true si le joueur a déjà joué ce tour
     */
    public boolean getTourEstJoue() {
        return tourEstJoue;
    }

    /**
     * @param tourEstJoue true lorsque le joueur a disputé son match du tour
     */
    public void setTourEstJoue(boolean tourEstJoue) {
        this.tourEstJoue = tourEstJoue;
    }


}
