package fr.uga.iut2.genevent.modele;

import java.io.Serializable;
import java.util.*;

/**
 * Classe représentant un gestionnaire d'événements (tournois, jeux, utilisateurs).
 * Implémente Serializable pour permettre la sauvegarde/chargement.
 */
public class GenEvent implements Serializable {

    private static final long serialVersionUID = 1L;  // nécessaire pour la sérialisation
    private final Map<String, Utilisateur> utilisateurs;  // association qualifiée par l'email
    private ArrayList<Tournoi> tournois;  // association qualifiée par le nom
    private ArrayList<String> jeux;
    private ArrayList<Joueur> Joueurs;

    /**
     * Constructeur par défaut, initialise les collections internes.
     */
    public GenEvent() {
        this.utilisateurs = new HashMap<>();
        this.tournois = new ArrayList<>();
        this.jeux = new ArrayList<>();
    }

    /**
     * Ajoute un utilisateur si l'email n'existe pas déjà.
     *
     * @param email  L'adresse email de l'utilisateur.
     * @param nom    Le nom de l'utilisateur.
     * @param prenom Le prénom de l'utilisateur.
     * @return true si l'utilisateur a été ajouté, false si l'email existe déjà.
     */
    public boolean ajouteUtilisateur(String email, String nom, String prenom) {
        if (this.utilisateurs.containsKey(email)) {
            return false;
        } else {
            this.utilisateurs.put(email, new Utilisateur(email, nom, prenom));
            return true;
        }
    }

    /**
     * Retourne la liste des tournois enregistrés.
     *
     * @return Une liste des tournois.
     */
    public ArrayList<Tournoi> getEvenements() {
        return this.tournois;
    }

    /**
     * Retourne la liste des jeux enregistrés.
     * @return Une liste de noms de jeux.
     */
    public ArrayList<String> getJeux() {
        return jeux;
    }

    /**
     * Ajoute un nouveau tournoi à la liste.
     *
     * @param bracket Le tournoi à ajouter.
     */
    public void nouveauxTournoi(Tournoi bracket) {
        this.tournois.add(bracket);
    }

    /**
     * Ajoute un jeu à la liste si ce jeu n'existe pas déjà.
     *
     * @param jeu Le nom du jeu à ajouter.
     * @return true si le jeu a été ajouté, false s'il existait déjà.
     */
    public boolean addJeu(String jeu) {
        if (this.jeux.contains(jeu)) {
            return false;
        } else {
            this.jeux.add(jeu);
            return true;
        }
    }

    /**
     * Supprime un jeu de la liste.
     *
     * @param jeu Le nom du jeu à supprimer.
     */
    public void removeJeu(String jeu) {
        this.jeux.remove(jeu);
    }


    public boolean addJoueur(Joueur joueur) {
        if (this.Joueurs.contains(joueur)) {
            return false;
        } else {
            this.Joueurs.add(joueur);
            return true;
        }
    }
}
