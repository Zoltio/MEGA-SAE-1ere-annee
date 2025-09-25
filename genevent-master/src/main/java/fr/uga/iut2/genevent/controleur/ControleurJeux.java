package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.vue.IHM;
import fr.uga.iut2.genevent.vue.JavaFXGUI;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Arrays;

public class ControleurJeux {
    private final GenEvent genevent;
    private ArrayList<String> jeux;

    /**
     * Constructeur du Controlleur
     *
     * @param genevent
     */

    public ControleurJeux(GenEvent genevent) {
        this.genevent = genevent;
        jeux = new ArrayList<>();
    }

    /**
     * Cette méthode creerJeu récupère le texte saisi dans le TextField nomJeu et l’ajoute à une liste locale jeux,
     * puis appelle la méthode addJeu sur l’objet genevent pour probablement enregistrer ce nouveau jeu dans
     * une autre structure ou base de données.
     *
     * @param nomJeu
     */

    public void creerJeu(TextField nomJeu) {
        jeux.add(nomJeu.getText());
        genevent.addJeu(nomJeu.getText());
    }

    /**
     * Cette méthode updateText met à jour le texte de quatre labels (Jeu1, Jeu2, Jeu3, Jeu4) avec les noms des jeux
     * stockés dans la liste jeux. Elle parcourt la liste jeux et remplit les labels dans l’ordre, mais seulement
     * jusqu’à quatre jeux ou jusqu’à ce qu’il n’y ait plus de jeux dans la liste.
     *
     * @param Jeu1
     * @param Jeu2
     * @param Jeu3
     * @param Jeu4
     */

    public void updateText(Label Jeu1, Label Jeu2, Label Jeu3, Label Jeu4) {
        ArrayList<Label> jeuxAAfficher = new ArrayList<>(Arrays.asList(Jeu1, Jeu2, Jeu3, Jeu4));
        int i = 0;
        while (i < 4 && i < jeux.size()) {
            jeuxAAfficher.get(i).setText(jeux.get(i));
            i++;
        }
    }

    /**
     * Vérifie si le champ de texte du jeu n'est pas vide.
     *
     * @param jeu Le TextField contenant le nom du jeu à ajouter.
     * @return true si le champ n'est pas vide, false sinon.
     */
    public boolean btnConfirmerAjouterJeu(TextField jeu) {
        return !jeu.getText().isEmpty();
    }

    /**
     * Vérifie si la liste des jeux contient le jeu donné.
     *
     * @param jeu Le nom du jeu à vérifier.
     * @return true si le jeu est présent dans la liste, false sinon.
     */
    public boolean btnConfirmerSupprimerJeu(String jeu) {
        return jeux.contains(jeu);
    }

    /**
     * Récupère la liste des jeux depuis l'objet genevent et la stocke localement.
     */
    public void recupJeux() {
        jeux = genevent.getJeux();
    }

    /**
     * Supprime un jeu à la fois de l'objet genevent et de la liste locale des jeux.
     *
     * @param jeu Le nom du jeu à supprimer.
     */
    public void supprimerJeu(String jeu) {
        genevent.removeJeu(jeu);
        jeux.remove(jeu);
    }
}
