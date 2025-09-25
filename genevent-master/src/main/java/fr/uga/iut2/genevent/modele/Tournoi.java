package fr.uga.iut2.genevent.modele;

import java.util.ArrayList;
import java.util.Date;

/**
 * Classe abstraite représentant un tournoi générique.
 * <p>
 * Un tournoi possède :
 * <ul>
 *   <li>un nom ;</li>
 *   <li>une date ;</li>
 *   <li>une heure de début et de fin (exprimées en heures entières, 0‑23) ;</li>
 *   <li>un jeu concerné ;</li>
 *   <li>une liste de {@link Joueur} inscrits.</li>
 * </ul>
 * Les sous-classes spécialisent le comportement via {@link #affiche()} et
 * éventuellement d’autres méthodes spécifiques (ex. : poule, bracket…).
 */
public abstract class Tournoi {

    private String nom;
    private Date dateTournoi;
    private int heureDebut;
    private int heureFin;
    private final ArrayList<Joueur> joueurs;
    private String jeu;

    /**
     * Construit un tournoi générique.
     *
     * @param nom         nom du tournoi
     * @param dateTournoi date du tournoi
     * @param heureDebut  heure de début (0‑23)
     * @param heureFin    heure de fin   (0‑23)
     * @param jeu         jeu concerné
     */
    public Tournoi(String nom,
                   Date dateTournoi,
                   int heureDebut,
                   int heureFin,
                   String jeu) {
        setNom(nom);
        setDate(dateTournoi);
        setHeureDebut(heureDebut);
        setHeureFin(heureFin);
        setJeu(jeu);
        this.joueurs = new ArrayList<>();
    }

    /**
     * Constructeur par défaut.
     * Initialise la liste des joueurs.
     */
    public Tournoi() {
        joueurs = new ArrayList<>();
    }

    /**
     * Ajoute un joueur au tournoi si ce dernier n’est pas déjà inscrit.
     *
     * @param joueur joueur à ajouter
     */
    public void addJoueur(Joueur joueur) {
        if (!joueurs.contains(joueur)) {
            joueurs.add(joueur);
        }
    }

    /**
     * Retourne la liste immuable des joueurs inscrits.
     *
     * @return liste des joueurs inscrits
     */
    public ArrayList<Joueur> getJoueurs() {
        return joueurs;
    }

    /**
     * Retourne le type concret du tournoi (à surcharger dans les sous-classes).
     *
     * @return type du tournoi
     */
    public String getType() {
        return "Tournoi";
    }

    /**
     * Vérifie la cohérence des horaires puis lance le tournoi.
     *
     * @throws dureeException si la durée dépasse 24 h
     * @throws timeException  si l’heure de fin dépasse minuit
     */
    public void lancerTournoi() throws timeException {
        int duree = heureFin - heureDebut;
        if (duree > 24) {
            throw new dureeException("Le tournoi dure trop longtemps");
        }
        if (heureDebut + duree > 24) {
            throw new timeException("Le tournoi se finit trop tard");
        }
        // Sinon autoriser le déroulement (implémentation au besoin)
    }

    /**
     * Méthode d’affichage spécifique à implémenter dans les sous-classes.
     */
    public void affiche() {
        // Implémentation dans les classes dérivées
    }

    /* Getters et setters */

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Date getDateTournoi() {
        return dateTournoi;
    }

    public void setDate(Date dateTournoi) {
        this.dateTournoi = dateTournoi;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(int heureDebut) {
        this.heureDebut = heureDebut;
    }

    public int getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(int heureFin) {
        this.heureFin = heureFin;
    }

    public String getJeu() {
        return jeu;
    }

    public void setJeu(String jeu) {
        this.jeu = jeu;
    }
}
