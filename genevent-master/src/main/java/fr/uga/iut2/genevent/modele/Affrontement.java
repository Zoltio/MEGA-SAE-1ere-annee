package fr.uga.iut2.genevent.modele;

/**
 * Représente un affrontement entre deux joueurs dans un tournoi.
 */
public class Affrontement {
    private Joueur joueur1, joueur2;
    private Tournoi tournoi;

    /**
     * Constructeur initialisant l'affrontement pour un tournoi donné.
     *
     * @param tournoi Le tournoi dans lequel se déroule l'affrontement.
     */
    public Affrontement(Tournoi tournoi){
        this.tournoi = tournoi;
    }

    /**
     * Définit le premier joueur de l'affrontement.
     *
     * @param joueur1 Le joueur 1.
     */
    public void setJoueur1(Joueur joueur1) {
        this.joueur1 = joueur1;
    }

    /**
     * Définit le deuxième joueur de l'affrontement.
     *
     * @param joueur2 Le joueur 2.
     */
    public void setJoueur2(Joueur joueur2) {
        this.joueur2 = joueur2;
    }

    /**
     * Retourne le premier joueur de l'affrontement.
     *
     * @return Le joueur 1.
     */
    public Joueur getJoueur1() {
        return joueur1;
    }

    /**
     * Retourne le deuxième joueur de l'affrontement.
     *
     * @return Le joueur 2.
     */
    public Joueur getJoueur2() {
        return joueur2;
    }

    /**
     * Marque le joueur 1 comme gagnant de l'affrontement.
     * Met à jour le statut du joueur 1 et enlève les adversaires respectifs
     * dans leurs listes d'adversaires.
     */
    public void setJoueur1Gagnant(){
        joueur1.setGagne(true); // le joueur 1 a gagné
        if (joueur1.getAdversaires() != null && joueur1.getAdversaires().contains(joueur2)){
            joueur1.getAdversaires().remove(joueur2);
        }
        if (joueur2.getAdversaires() != null && joueur2.getAdversaires().contains(joueur1)){
            joueur2.getAdversaires().remove(joueur1);
        }
    }

    /**
     * Marque le joueur 2 comme gagnant de l'affrontement.
     * Met à jour le statut du joueur 2 et enlève les adversaires respectifs
     * dans leurs listes d'adversaires.
     */
    public void setJoueur2Gagnant(){
        joueur2.setGagne(true);
        if (joueur1.getAdversaires() != null && joueur1.getAdversaires().contains(joueur2)){
            joueur1.getAdversaires().remove(joueur2);
        }
        if (joueur2.getAdversaires() != null && joueur2.getAdversaires().contains(joueur1)){
            joueur2.getAdversaires().remove(joueur1);
        }
    }
}
