package fr.uga.iut2.genevent.controleur;

import fr.uga.iut2.genevent.modele.*;
import fr.uga.iut2.genevent.vue.IHM;
import fr.uga.iut2.genevent.vue.JavaFXGUI;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

/**
 * Contrôleur principal gérant les interactions entre la vue (IHM) et le modèle (GenEvent).
 */

public class Controleur {
    private final GenEvent genevent;
    private final IHM ihm;
    private int nbplus = 0;
    private int nbmoin = 0;
    /**
     * Constructeur du contrôleur initialisant le modèle et la vue.
     *
     * @param genevent instance du modèle GenEvent
     */

    public Controleur(GenEvent genevent) {
        this.genevent = genevent;

        // choisir la classe CLI ou JavaFXGUI
//        this.ihm = new CLI(this);
        this.ihm = new JavaFXGUI(this, new ControleurJeux(genevent));
    }

    /**
     * Démarre l'interaction avec l'utilisateur via l'interface.
     */

    public void demarrer() {
        this.ihm.demarrerInteraction();
    }

    public void saisirUtilisateur() {
        this.ihm.saisirUtilisateur();
    }

    public void creerUtilisateur(IHM.InfosUtilisateur infos) {
        boolean nouvelUtilisateur = this.genevent.ajouteUtilisateur(
                infos.email,
                infos.nom,
                infos.prenom
        );
        if (nouvelUtilisateur) {
            this.ihm.informerUtilisateur(
                    "Nouvel·le utilisa·teur/trice : " + infos.prenom + " " + infos.nom + " <" + infos.email + ">",
                    true
            );
        } else {
            this.ihm.informerUtilisateur(
                    "L'utilisa·teur/trice " + infos.email + " est déjà connu·e de GenEvent.",
                    false
            );
        }
    }

    /**
     * Vérifie que tous les champs TextField sont remplis, crée un tournoi et met à jour l'affichage si c'est le cas.
     *
     * @param multipleTextField liste des champs TextField à valider (nom, date, heure début, heure fin, jeu)
     * @param pane              GridPane utilisé pour afficher le tournoi
     * @return true si tous les champs sont remplis correctement, sinon false
     * @throws ParseException si la date n'est pas au bon format
     */

    public Boolean BtnTournoisConfirmer(ArrayList<TextField> multipleTextField, GridPane pane) throws ParseException {
        // Initialisation du booléen pour vérifier que tous les champs sont remplis
        boolean b = true;

        // Parcours des TextFields pour vérifier s'ils sont vides ou non
        for (int i = 0; i < multipleTextField.size(); i++) {
            if (!multipleTextField.get(i).getText().isEmpty()) {
                // Champ rempli : bordure blanche
                multipleTextField.get(i).setStyle("-fx-border-color: white");
            } else {
                // Champ vide : bordure rouge et mise à false du booléen
                multipleTextField.get(i).setStyle("-fx-border-color: red");
                b = false;
            }
        }

        // Si tous les champs sont remplis
        if (b == true) {
            // Récupération de la date en String
            String dateString = multipleTextField.get(1).getText();

            // Formatage de la date
            SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

            // Création d'un tournoi (Bracket) avec les informations saisies
            Bracket tournois = new Bracket(
                    multipleTextField.get(0).getText(),             // nom
                    formatter.parse(dateString),                     // date
                    Integer.parseInt(multipleTextField.get(2).getText()), // heure début
                    Integer.parseInt(multipleTextField.get(3).getText()), // heure fin
                    multipleTextField.get(4).getText(),              // jeu
                    4                                                // nombre de joueurs (fixe ici)
            );

            // Mise à jour de l'affichage avec le tournoi créé
            BtnTournoisConfirmeretaficher(
                    tournois,
                    pane,
                    formatter.parse(dateString).toInstant().atZone(ZoneId.systemDefault()).toLocalDate()
            );
        }

        // Retourne vrai si tous les champs étaient remplis, sinon faux
        return b;
    }


    public Node getNodeFromGridPane(GridPane gridPane, int col, int row) {
        for (Node node : gridPane.getChildren()) {
            Integer columnIndex = GridPane.getColumnIndex(node);
            Integer rowIndex = GridPane.getRowIndex(node);

            // Si null, c'est que la valeur par défaut est 0
            int currentCol = columnIndex != null ? columnIndex : 0;
            int currentRow = rowIndex != null ? rowIndex : 0;

            if (currentCol == col && currentRow == row) {
                return node;
            }
        }
        return null; // Aucun nœud trouvé à cette position
    }

    /**
     * Met à jour l'affichage d'un tournoi dans une grille en fonction de sa date et heure de début.
     *
     * @param tournoi Le tournoi à afficher.
     * @param pane    Le GridPane contenant l'affichage.
     * @param date    La date du tournoi.
     * @throws ParseException Si une erreur de parsing survient.
     */

    public void BtnTournoisConfirmeretaficher(Tournoi tournoi, GridPane pane, LocalDate date) throws ParseException {
        float debut = tournoi.getHeureDebut();
        int fin = tournoi.getHeureFin();
        int jour = date.getDayOfWeek().getValue();
        Node bb = getNodeFromGridPane(pane, jour, (int) ((debut * 0.5) - 4));
        Label label = (Label) bb;
        label.setText(tournoi.getNom());
        while (fin -1 > debut){
            Node n2 = getNodeFromGridPane(pane, jour, (int)((fin * 0.5) -5));
            Label label2 = (Label) n2;
            label2.setStyle("-fx-background-color: #CCCCCC");
            fin --;
        }

    }

    public LocalDate MettreLundi(String args) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate date = LocalDate.parse(args, formatter);

            LocalDate lundi = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
            return lundi;
    }
    public String avancerSemaine(LocalDate localDate){

        nbplus++;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate nouvelleDate = localDate.plusDays(7*(nbplus+nbmoin));

        return nouvelleDate.format(formatter);
    }

    public String reculerrSemaine(LocalDate localDate){
        nbmoin--;


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate nouvelleDate = localDate.minusDays(7 * (nbplus + nbmoin));

        return nouvelleDate.format(formatter);
    }







//    public void saisirEvenement() {
//        this.ihm.saisirNouvelEvenement(this.genevent.getEvenements().keySet());
//    }

//    public void creerEvenement(IHM.InfosNouvelEvenement infos) {
//        // création d'un Utilisateur si nécessaire
//        boolean nouvelUtilisateur = this.genevent.ajouteUtilisateur(
//                infos.admin.email,
//                infos.admin.nom,
//                infos.admin.prenom
//        );
//        if (nouvelUtilisateur) {
//            this.ihm.informerUtilisateur("Nouvel·le utilisa·teur/trice : " + infos.admin.prenom + " " + infos.admin.nom + " <" + infos.admin.email + ">",
//                    true
//            );
//        }
//
//        this.genevent.nouvelEvenement(
//                infos.nom,
//                infos.dateDebut,
//                infos.dateFin,
//                infos.admin.email
//        );
//        this.ihm.informerUtilisateur(
//                "Nouvel évènement : " + infos.nom + ", administré par " + infos.admin.email,
//                true
//        );
//    }
}
