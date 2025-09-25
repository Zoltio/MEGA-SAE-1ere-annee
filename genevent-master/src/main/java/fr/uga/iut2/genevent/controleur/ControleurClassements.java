package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Bracket;
import fr.uga.iut2.genevent.modele.Poule;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Contrôleur pour gérer l'affichage des classements des joueurs dans un tournoi.
 */
public class ControleurClassements {

    private Bracket Tournoi;
    private Poule poule;
    private ArrayList<String> Tournois;

    /**
     * Constructeur par défaut.
     * Initialise la liste des tournois.
     */
    public ControleurClassements() {
        Tournois = new ArrayList<>();
    }

    @FXML
    private Label J1;
    @FXML
    private Label J2;
    @FXML
    private Label J3;
    @FXML
    private Label J4;
    @FXML
    private Label J5;
    @FXML
    private Label J6;
    @FXML
    private Label J7;
    @FXML
    private Label J8;
    @FXML
    private Label tournoii;
    @FXML
    private Label date;

    /**
     * Affiche les noms des joueurs d'un tournoi dans les labels correspondants.
     *
     * @param tournoi Le tournoi dont on veut afficher les joueurs.
     */
    public void afficherJoueur(Tournoi tournoi) {
        ArrayList<Label> joueurs = new ArrayList<>(Arrays.asList(J1, J2, J3, J4, J5, J6, J7, J8));
        for (int i = 0; i < tournoi.getJoueurs().size(); i++) {
            joueurs.get(i).setText(tournoi.getJoueurs().get(i).getNom());
        }
    }

    /**
     * Met à jour le label du nom du tournoi.
     *
     * @param tournoi Le tournoi dont on veut afficher le nom.
     */
    public void NomTournoi(Tournoi tournoi) {
        tournoii.setText(tournoi.getNom());
    }

    /**
     * Met à jour le label de la date du tournoi.
     *
     * @param tournoi Le tournoi dont on veut afficher la date.
     */
    public void ChangerDate(Tournoi tournoi) {
        date.setText(tournoi.getDateTournoi().toString());
    }
}
