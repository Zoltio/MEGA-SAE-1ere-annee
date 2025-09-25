package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.Bracket;
import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Joueur;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Contrôleur pour l'affichage des informations d'un tournoi sous forme d'arbre (bracket).
 */
public class TournoisArbreController {

    @FXML
    private Label nomtournoi;  // Label affichant le nom du tournoi

    @FXML
    private Label date;        // Label affichant la date du tournoi

    @FXML
    private TextField NomJeu;  // Champ texte pour le nom du jeu (potentiellement modifiable)

    @FXML
    private TextField tfdate;  // Champ texte pour la date (potentiellement modifiable)

    private ArrayList<Joueur> joueurs=new ArrayList<>();
    private GenEvent genEvent;

    @FXML
    TextField CreerJoueurNom;
    @FXML
    Label J1;
    @FXML
    Label LJ1;
    @FXML
    Label LJ2;
    @FXML
    Label LJ3;
    @FXML
    Label LJ4;
    @FXML
    Label LJ5;
    @FXML
    Label LJ6;
    @FXML
    Label LJ7;
    @FXML
    Label LJ8;

    @FXML
    Label LJ11;
    @FXML
    Label LJ12;
    @FXML
    Label LJ13;
    @FXML
    Label LJ14;
    @FXML
    Label LJ21;
    @FXML
    Label LJ22;

    public TournoisArbreController(){
        this.bracket = new Bracket();
    }

    private Bracket bracket;   // Objet Bracket correspondant au tournoi affiché

    /**
     * Initialise le contrôleur avec un objet Bracket, et met à jour les labels
     * affichant le nom et la date du tournoi.
     *
     * @param bracket Le tournoi (bracket) à afficher.
     */

    public void setBracket(Bracket bracket) {
        this.bracket = bracket;

        nomtournoi.setText(bracket.getNom());
        date.setText(bracket.getDateTournoi().toString());
    }

    public void creerJoueur(String nom){
        bracket.addJoueur(new Joueur(nom));
        updateJoueur(LJ1, LJ2, LJ3, LJ4,LJ5,LJ6,LJ7,LJ8,LJ11,LJ12,LJ13,LJ14,LJ21,LJ22);
    }

    public void updateJoueur(Label LJ1, Label LJ2, Label LJ3, Label LJ4, Label LJ5, Label LJ6, Label LJ7, Label LJ8, Label LJ11, Label LJ12, Label LJ13, Label LJ14, Label LJ21,
    Label LJ22){
        ArrayList<Label> joueurAAfficher = new ArrayList<>(Arrays.asList(LJ1, LJ2, LJ3, LJ4,LJ5,LJ6,LJ7,LJ8,LJ11,LJ12,LJ13,LJ14,LJ21,LJ22));
        int i = 0;
        while (i < 16 && i < joueurs.size()) {
            joueurAAfficher.get(i).setText(joueurs.get(i).getNom());
            i++;
        }
    }

}
