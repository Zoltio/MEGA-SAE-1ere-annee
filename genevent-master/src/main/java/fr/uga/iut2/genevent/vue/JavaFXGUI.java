package fr.uga.iut2.genevent.vue;

import fr.uga.iut2.genevent.controleur.Controleur;
import fr.uga.iut2.genevent.controleur.TournoisArbreController;
import fr.uga.iut2.genevent.modele.Poule;
import fr.uga.iut2.genevent.modele.Tournoi;
import javafx.collections.FXCollections;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Logger;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import fr.uga.iut2.genevent.controleur.ControleurJeux;
import fr.uga.iut2.genevent.modele.Bracket;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.WindowEvent;
import org.apache.commons.validator.routines.EmailValidator;

/**
 * La classe JavaFXGUI est responsable des interactions avec
 * l'utilisa·teur/trice en mode graphique.
 * <p>
 * Attention, pour pouvoir faire le lien avec le
 * {@link fr.uga.iut2.genevent.controleur.Controleur}, JavaFXGUI n'est pas une
 * sous-classe de {@link javafx.application.Application} !
 * <p>
 * Le démarrage de l'application diffère des exemples classiques trouvés dans
 * la documentation de JavaFX : l'interface est démarrée à l'initiative du
 * {@link fr.uga.iut2.genevent.controleur.Controleur} via l'appel de la méthode
 * {@link #demarrerInteraction()}.
 */
public class JavaFXGUI extends IHM {

    private final Controleur controleur;
    private ControleurJeux controleurJeux;
    private final CountDownLatch eolBarrier;  // /!\ ne pas supprimer /!\ : suivi de la durée de vie de l'interface
    private static final Logger logger = Logger.getLogger(JavaFXGUI.class.getName());


    // éléments vue nouvel·le utilisa·teur/trice
    @FXML
    private TextField newUserForenameTextField;
    @FXML
    private TextField newUserSurnameTextField;
    @FXML
    private TextField newUserEmailTextField;
    @FXML
    private Button newUserOkButton;
    @FXML
    private Button newUserCancelButton;
    @FXML
    private BorderPane borderPane;
    @FXML
    private Button btnCalendrier;
    @FXML
    private Button EDT;
    @FXML
    private TextField RechercheTournoiNom;
    @FXML private Label tfDateEDT;

    @FXML
    private TextField tfAge;
    @FXML
    private TextField tfPrenom;

    private Bracket bracket;

    private Stage primaryStage;
    private Controleur controleurpr;

    private Label selectedLabel = null;
    private Map<Label, Tournoi> planning = new HashMap<>();
    private Map<LocalDate, Scene> semaine = new HashMap<>() ;
    @FXML
    private TextField CreerTournoiNom;
    @FXML
    private TextField CreerTournoiDate;
    @FXML
    private TextField CreerTournoiDebut;
    @FXML
    private TextField CreerTournoiFin;
    @FXML
    private TextField CreerTournoiJeu;
    @FXML
    private ComboBox<Tournoi> CBbonx;

    // page "vos jeux"
    @FXML
    private TextField AjouterJeuNom;
    @FXML
    private TextField SupprimerJeuNom;
    @FXML
    private Label Jeu1;
    @FXML
    private Label Jeu2;
    @FXML
    private Label Jeu3;
    @FXML
    private Label Jeu4;
    @FXML
    private Button ConfirmerSuppressionJeuOui;

    //page emploi du temps
    @FXML
    private Label lbLundi;
    @FXML
    private Label lbMardi;
    @FXML
    private Label lbMercredi;
    @FXML
    private Label lbJeudi;
    @FXML
    private Label lbVendredi;
    @FXML
    private Label lbSamedi;
    @FXML
    private Label lbDimanche;
    @FXML
    private Label lbPrecedent;
    @FXML
    private Label lbSuivant;
    @FXML
    private Button btnPrecedent;
    @FXML
    private Button btnSuivant;
    @FXML
    private GridPane GpEdt;

    @FXML
    private RadioButton CreerTournoiArbre;

    @FXML
    private RadioButton CreerTournoiPoule;


    //page tournoi arbre
    @FXML
    private TournoisArbreController tournoisArbreController = new TournoisArbreController();
    @FXML
    private TextField CreerJoueurNom;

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


    public JavaFXGUI(Controleur controleur, ControleurJeux controleurJeux) {
        this.controleur = controleur;
        this.controleurJeux = controleurJeux;
        this.eolBarrier = new CountDownLatch(1);  // /!\ ne pas supprimer /!\
    }

    /**
     * Point d'entrée principal pour le code de l'interface JavaFX.
     *
     * @param primaryStage stage principale de l'interface JavaFX, sur laquelle
     *                     définir des scenes.
     * @throws IOException si le chargement de la vue FXML échoue.
     * @see Application#start(Stage)
     */
    private void start(Stage primaryStage) throws IOException {
        InputStream iconStream = getClass().getResourceAsStream("/images/logo_barre_tache.png");
        Image icon = new Image(iconStream);
        this.primaryStage = primaryStage;

        FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource("Page-Accueil.fxml"));
        mainViewLoader.setController(this);
        Parent root = mainViewLoader.load();

        Scene scene = new Scene(root, 1149, 839); // ← Taille fixée ici

        Stage stage = new Stage();
        stage.getIcons().add(icon);
        stage.setTitle("Tourno'Jeux");
        stage.setScene(scene);
        stage.setResizable(false);       // ← Empêche le redimensionnement (facultatif)
        stage.show();

        this.primaryStage = stage;
    }

    /**
     * Cette fonction charge une interface graphique depuis un fichier FXML donné
     * en paramètre. Elle utilise un FXMLLoader pour lire ce fichier et associe le
     * contrôleur courant (this) à la vue. Ensuite, elle crée une nouvelle scène
     * avec cette vue. Enfin, elle affiche cette scène dans la fenêtre principale.
     *
     * @param fichierFxml
     * @throws IOException
     */
    private void AfficherPage(String fichierFxml) throws IOException {
        FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource(fichierFxml));
        mainViewLoader.setController(this);

        Scene mainScene = new Scene(mainViewLoader.load(), 1149, 839);
        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false); // Empêche l'utilisateur de redimensionner
        primaryStage.centerOnScreen();    // Centre la fenêtre sur l'écran
    }

    /**
     * La fonction OuvrirNewFenetre sert à ouvrir une nouvelle fenêtre
     * dans une application JavaFX. Elle crée un objet FXMLLoader
     * ,elle associe le contrôleur actuel a la nouvelle interface,
     * elle crée une nouvelle scène, elle crée une nouvelle fenêtre, et
     * affiche cette fenêtre grâce à la méthode show().
     * Si une erreur survient lors du chargement ou de l’affichage, elle est capturée et affichée dans
     * la console pour faciliter le débogage.
     *
     * @param fichierFxml
     * @throws IOException
     */

    private void OuvrirNewFenetre(String fichierFxml) throws IOException {
        try {
            FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource(fichierFxml));
            mainViewLoader.setController(this);
            Scene mainScene = new Scene(mainViewLoader.load());
            Stage stage = new Stage();
            stage.setScene(mainScene);
            stage.show(); //onAction="#BtnClassementPrecis"
        } catch (IOException | RuntimeException e) {
            e.printStackTrace();
        }
    }

    /**
     * Elle appelle la fonction Afficher pour modifier la vue
     *
     * @throws IOException
     */

    @FXML
    private void BtnEmploieduTemp() throws IOException {
        primaryStage.setTitle("Emploi Du Temps");
        AfficherPage("Emploi-du-temps.fxml");
        btnSuivant.setCursor(Cursor.HAND);
    }

    /**
     * Elle appelle la fonction Afficher pour modifier la vue
     *
     * @throws IOException
     */

    @FXML
    private void BtnQuitterQuiSIdentifieCommeUnBoutonRetour() throws IOException {
        primaryStage.setTitle("Tourn'o Jeux");
        AfficherPage("Page-Accueil.fxml");
    }

    /**
     * Elle appelle la fonction Afficher pour modifier la vue
     *
     * @throws IOException
     */

    @FXML
    private void BtnJeux() throws IOException {
        primaryStage.setTitle("Vos Jeux");
        AfficherPage("Vos-Jeux.fxml");
        controleurJeux.recupJeux();
        controleurJeux.updateText(Jeu1, Jeu2, Jeu3, Jeu4);
    }

    /**
     * Elle appelle la fonction Afficher pour modifier la vue
     *
     * @throws IOException
     */

    @FXML
    private void BtnTournoi() throws IOException {
        primaryStage.setTitle("Poule du tournoi");
        AfficherPage("tournois_poule.fxml");

    }

    /**
     * Elle appelle la fonction Afficher pour modifier la vue
     *
     * @throws IOException
     */

    @FXML
    private void BtnClassement() throws IOException {
        primaryStage.setTitle("Résultats");
        AfficherPage("Télécharger_tournois.fxml");
    }

    /**
     * Elle appelle la fonction OuvrirNewFenetre pour ouvrir une fenêtre en parallèle
     *
     * @throws IOException
     */

    @FXML
    private void BtnClassementPrecis() throws IOException {
        primaryStage.setTitle("Classement du tournoi");
        OuvrirNewFenetre("Classement_précis.fxml");
    }

    /**
     * Méthode appelée lors du clic sur le bouton de recherche de tournoi.
     * Si le champ de saisie est vide, un contour rouge est affiché et un message d'avertissement est enregistré.
     * Sinon, une recherche est simulée (log) et le champ est réinitialisé.
     * </p>
     */



    @FXML
    private void BtnRecherchezTournois() {
        String nom = RechercheTournoiNom.getText();

        if (nom == null || nom.isEmpty()) {
            RechercheTournoiNom.setStyle("-fx-border-color:red");
            logger.warning("Tentative de recherche sans nom de tournoi.");
        } else {
            logger.info("Recherche de tournoi avec le nom : " + nom);
            //controleur.BtnRecherchezTournois(); // <-- à activer quand on veut
            RechercheTournoiNom.setText("");
        }
    }

//    @FXML
//    private void BtnRecherchezTournois() {
//        if (RechercheTournoiNom.getText() == null || RechercheTournoiNom.getLength() == 0) {
//            RechercheTournoiNom.setStyle("-fx-border-color:red");
//        } else {
//            //    controleur.BtnRecherchezTournois();
//            RechercheTournoiNom.setText("");
//        }
//    }
//


    /**
     * La méthode BtnCreerJoueur vérifie si les champsn om du tournoi, âge et prénom sont  si l’un d’eux
     * est vide, il est entouré en rouge et un compteur d’erreurs
     * est incrémenté. Si aucun champ n’est vide (compteur à zéro),
     * la méthode BtnTournoi() est appelée pour poursuivre l’action.
     *
     * @throws IOException
     */


    @FXML
    private void BtnCreerJoueur() throws IOException {
        int b = 0;
        if (RechercheTournoiNom.getText() == null || RechercheTournoiNom.getLength() == 0) {
            RechercheTournoiNom.setStyle("-fx-border-color:red");
            b++;
        } else {
            RechercheTournoiNom.setStyle("-fx-border-color:white");
        }
        if (tfAge.getText() == null || tfAge.getLength() == 0) {
            tfAge.setStyle("-fx-border-color:red");
            b++;
        } else {
            tfAge.setStyle("-fx-border-color:white");
        }

        if (tfPrenom.getText() == null || tfPrenom.getLength() == 0) {
            tfPrenom.setStyle("-fx-border-color:red");
            b++;
        } else {
            tfPrenom.setStyle("-fx-border-color:white");
        }

        if (b == 0) {
            BtnTournoi();
        }
    }

    /**
     * Appelle la fonction BtnTournoi
     *
     * @throws IOException
     */

    @FXML
    private void BtnAnnulerCreerJoueur() throws IOException {
        BtnTournoi();
    }

    /**
     * Elle appelle la fonction OuvrirNewFenetre pour ouvrir une fenêtre en parallèle
     *
     * @throws IOException
     */


    @FXML
    private void BtnCSupprimerJeux() throws IOException {
        OuvrirNewFenetre("Suprimer-Jeux.fxml");
    }

    /**
     * La méthode onConfirmerSuppressionJeuOuiAction appelle le contrôleur pour supprimer un jeu dont le nom est
     * saisi dans le champ SupprimerJeuNom, puis ferme la page actuelle et affiche à nouveau la page "Vos-Jeux.fxml"
     * pour mettre à jour l'affichage.
     *
     * @throws IOException
     */

    @FXML
    private void onConfirmerSuppressionJeuOuiAction(ActionEvent event) throws IOException {
        controleurJeux.supprimerJeu(SupprimerJeuNom.getText());
        fermerCurrentPage(event);
        AfficherPage("Vos-Jeux.fxml");
    }


    /**
     * La méthode BtnSupprimerJeuConfirmer vérifie avec le contrôleur si le jeu saisi dans le champ SupprimerJeuNom
     * peut être supprimé. Si c'est le cas, elle ferme la page actuelle et ouvre une nouvelle fenêtre de confirmation ;
     * +sinon, elle indique une erreur en encadrant le champ de rouge.
     *
     * @param event
     * @throws IOException
     */

//    @FXML
//    private void BtnSupprimerJeuConfirmer(ActionEvent event) throws IOException {
//        if (controleurJeux.btnConfirmerSupprimerJeu(SupprimerJeuNom.getText())) {
//            fermerCurrentPage(event);
//            OuvrirNewFenetre("Confirme-Suppression.fxml");
//        } else {
//            SupprimerJeuNom.setStyle("-fx-border-color:red");
//        }
//    }

    /**
     * Gère la confirmation de suppression d’un jeu lors du clic sur le bouton correspondant.
     * Si le nom du jeu saisi est valide et que la suppression est réussie,
     * la fenêtre actuelle se ferme et une nouvelle fenêtre de confirmation est ouverte.
     * Sinon, un contour rouge est affiché sur le champ de saisie et un message d'erreur est loggé.
     * @param event l'événement déclenché par le clic sur le bouton
     * @throws IOException si une erreur d'entrée/sortie survient lors de l'ouverture de la nouvelle fenêtre
     */


    @FXML
    private void BtnSupprimerJeuConfirmer(ActionEvent event) throws IOException {
        String nomJeu = SupprimerJeuNom.getText();
        logger.info("Tentative de suppression du jeu : " + nomJeu);

        if (controleurJeux.btnConfirmerSupprimerJeu(nomJeu)) {
            logger.info("Jeu supprimé avec succès : " + nomJeu);
            fermerCurrentPage(event);
            OuvrirNewFenetre("Confirme-Suppression.fxml");
        } else {
            logger.warning("Échec de la suppression du jeu (nom invalide ou inexistant) : " + nomJeu);
            SupprimerJeuNom.setStyle("-fx-border-color:red");
        }
    }

    /**
     * Elle appelle la fonction OuvrirNewFenetre pour ouvrir une fenêtre en parallèle
     *
     * @throws IOException
     */

    @FXML
    private void BtnCAjouterJeu() throws IOException {
        OuvrirNewFenetre("Ajout-jeux.fxml");
    }

    /**
     * Ouvre la fenêtre de création de tournoi et initialise une liste de tournois
     * (de type Bracket et Poule) avec des données de démonstration.
     * Cette méthode crée deux objets de type {@code Tournoi}, les ajoute à une
     * liste, puis associe cette liste à la ComboBox {@code CBbonx}.
     * @throws IOException si une erreur survient lors de l'ouverture de la nouvelle fenêtre
     * @throws ParseException si une erreur survient lors du parsing de la date au format "dd/MM/yyyy"
     */
    @FXML
    private void BtnCreerTournois() throws IOException, ParseException {
        OuvrirNewFenetre("Creer-Tournoi.fxml");
        String dateStr = "2025-06-19";
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

        Bracket bracket1 = new Bracket("bracket", formatter.parse(dateStr), 10, 12, "echec", 8);
        Poule poule = new Poule("poule", formatter.parse(dateStr), 10, 12, "echec", 8);

        ArrayList<Tournoi> choixTournoi = new ArrayList<Tournoi>(Arrays.asList(bracket1, poule));
        CBbonx.setItems(FXCollections.observableList(choixTournoi));
    }

    /**
     * Supprime le tournoi actuellement sélectionné (selectedLabel).
     * – Si aucun label n’est sélectionné, on quitte simplement.
     * – Sinon, on enlève l’entrée dans planning et on remet le label “à blanc”.
     */
    @FXML
    private void supprimerTournoiSelectionne() {
//        // 1) Rien de sélectionné → on sort
//        if (selectedLabel == null) {
//            informerUtilisateur("Aucun tournoi sélectionné.", false);
//            return;
//        }
//
//
//        // 2) On enlève l’entrée dans la map
//        Tournoi supprime = planning.remove(selectedLabel);
//
//
//        // 3) On réinitialise l’apparence du label
//        if (supprime != null) {                     // entrée effectivement trouvée
//            selectedLabel.setText("");              // ou un texte par défaut
//            selectedLabel.setStyle("-fx-background-color: white; -fx-border-color: black;");
//        }
//        // 4) On oublie la sélection
//        selectedLabel = null;
        System.out.println(""); // pour pas faire planter
    }



    /**
     * Elle appelle la fonction OuvrirNewFenetre pour ouvrir une fenêtre en parallèle
     * @throws IOException
     */

    @FXML
    private void BtnEditerTournois() throws IOException {
        OuvrirNewFenetre("tournois_Arbre.fxml");
    }


    private Button btnJoueur;

    @FXML
    private void BtnJoueur(ActionEvent event) throws IOException {
        OuvrirNewFenetre("Creer-Joueur.fxml");
        btnJoueur = (Button) event.getSource();
    }

    /**
     * Elle appelle la fonction OuvrirNewFenetre pour ouvrir une fenêtre en parallèle
     * @throws IOException
     */

    @FXML
    private void BtnSupprimerTournois() throws IOException {
        OuvrirNewFenetre("Supprimer-Tournoi.fxml");
    }

    /**
     * La méthode fermerCurrentPage permet de fermer uniquement la fenêtre annexe (celle depuis laquelle l'événement
     * a été déclenché). Elle récupère la fenêtre (Stage) à partir de l'élément ayant déclenché l'événement
     * (via event.getSource()), puis appelle close() pour la fermer.
     * @param event
     */

    @FXML
    private void fermerCurrentPage(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    /**
     * Gère les clics sur les labels représentant des créneaux de planning.
     * - Un simple clic (clic unique) sélectionne le label en modifiant son style visuel.<br>
     * - Un double clic ouvre une nouvelle fenêtre :
     * Si aucun tournoi n'est associé au label, la fenêtre de création d'un tournoi est ouverte.</li>
     * Si un tournoi est déjà associé, la fenêtre d'édition du tournoi est ouverte.</li>
     * Des logs sont générés pour suivre les actions de l'utilisateur.
     *
     * @param event l'événement de souris déclenché par le clic sur le label
     * @throws IOException si une erreur survient lors du chargement de la nouvelle fenêtre
     * @throws ParseException si une erreur survient lors du traitement de dates (déclaré pour compatibilité)
     */
    @FXML
    private void handleLabelClick(MouseEvent event) throws IOException, ParseException {
        Label label = (Label) event.getSource();

        // Clic simple : sélection visuelle du label
        if (event.getClickCount() == 1) {
            logger.info("Label sélectionné : " + label.getText());

            if (selectedLabel != null) {
                selectedLabel.setStyle(""); // reset style précédent
                selectedLabel.setStyle("-fx-border-color: black;");
            }
            selectedLabel = label;
            selectedLabel.setStyle("-fx-background-color: lightblue;");
        }

        // Double clic : ouvrir fenêtre
        if (event.getClickCount() == 2) {
            if (!planning.containsKey(label)) {
                logger.info("Double clic sur un label vide : ouverture de la création de tournoi.");
                OuvrirNewFenetre("Creer-Tournoi.fxml");
            } else {
                logger.info("Double clic sur un label existant : ouverture de l'édition du tournoi.");
                Tournoi tournoiExistant = planning.get(label);
                // Passer le tournoi à une autre scène si besoin
                OuvrirNewFenetre("Editer-Tournoi.fxml");
                selectedLabel = null;
            }
        }
    }


    /**
     * Cette méthode BtnTournoisConfirmer est déclenchée lorsqu’on clique sur le bouton de confirmation de création
     * d’un tournoi. Elle regroupe plusieurs champs (TextField) dans une liste, les transmet au contrôleur via
     * BtnTournoisConfirmer(...), et si la validation réussit (b == true), elle ferme la fenêtre actuelle.
     *
     * @param event
     * @throws ParseException
     */

    @FXML
    private void BtnTournoisConfirmer(ActionEvent event) {
        try {
            ArrayList<TextField> multipleTextField = new ArrayList<>(Arrays.asList(this.CreerTournoiNom, this.CreerTournoiDate, this.CreerTournoiDebut, this.CreerTournoiFin, this.CreerTournoiJeu));
            boolean b = controleur.BtnTournoisConfirmer(multipleTextField, GpEdt);
        if (b) {
            // Choix du fichier FXML selon la sélection du RadioButton
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
            if (CreerTournoiPoule.isSelected()){
                OuvrirNewFenetre("tournois_poule.fxml");
            }
            else if ((!CreerTournoiPoule.isSelected())){
                OuvrirNewFenetre("tournois_Arbre.fxml");
            }
        }
        } catch (IOException e) {
            e.printStackTrace(); // Pour debug
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * La méthode BtnConfirmerCreerJoueur est appelée lors du clic sur un bouton de confirmation pour créer un joueur.
     * Elle regroupe les champs texte liés au tournoi, prénom et âge, les envoie au contrôleur pour validation,
     * et si celle-ci est réussie, elle ferme la fenêtre actuelle.
     *
     * @param event
     * @throws ParseException
     */

    @FXML
    public void BtnConfirmerCreerJoueur(ActionEvent event) throws ParseException {
        ArrayList<TextField> textFields = new ArrayList<>(Arrays.asList(RechercheTournoiNom, tfPrenom, tfAge));
        boolean b = controleur.BtnTournoisConfirmer(textFields, GpEdt);
        if (b) {
            fermerCurrentPage(event);
        }
    }

    /**
     * La méthode BtnPrecedentAgenda met à jour les libellés des jours de la semaine pour afficher la semaine précédente
     * (du 16/05 au 22/05). Elle désactive visuellement le bouton "Précédent" en le grisant et change le curseur pour
     * indiquer qu’il n’est plus cliquable, tout en réactivant le bouton "Suivant".
     *
     * @param event
     * @throws IOException
     */



    /**
     * Apelle la fonction BtnEmploieduTemp
     * @param event
     * @throws IOException
     */

    @FXML
    public void BtnTournoisAgenda(ActionEvent event) throws IOException {
        BtnEmploieduTemp();
    }

    /**
     * La méthode btnConfirmerAjoutJeu appelle le contrôleur pour créer un jeu à partir du champ AjouterJeuNom,
     * puis met à jour les textes des labels Jeu1 à Jeu4. Si la confirmation d'ajout (btnConfirmerAjouterJeu) retourne
     * vrai, elle ferme la fenêtre actuelle.
     *
     * @param event
     */

    @FXML
    private void btnConfirmerAjoutJeu(ActionEvent event) {
        controleurJeux.creerJeu(AjouterJeuNom);
        controleurJeux.updateText(Jeu1, Jeu2, Jeu3, Jeu4);
        boolean b = controleurJeux.btnConfirmerAjouterJeu(AjouterJeuNom);
        if (b) {
            fermerCurrentPage(event);
        }
    }

    /**
     * La méthode BtnValiderTournois appelle simplement la méthode roundSuivant() sur l'objet bracket lorsque
     * l’événement est déclenché, ce qui permet probablement de passer au tour suivant dans un tournoi.
     *
     * @param event
     * @throws IOException
     */

    @FXML
    public void BtnValiderTournois(ActionEvent event) throws IOException {
        bracket.roundSuivant();
    }

    @FXML
    private void btnConfirmerAjoutJoueur(ActionEvent event) {
        btnJoueur.setText("");
        btnJoueur.setText(CreerJoueurNom.getText());
        tournoisArbreController.creerJoueur(CreerJoueurNom.getText());
        tournoisArbreController.updateJoueur(LJ1, LJ2, LJ3, LJ4, LJ5, LJ6, LJ7, LJ8, LJ11, LJ12, LJ13, LJ14, LJ21, LJ22);
        fermerCurrentPage(event);
    }

//-----Éléments du dialogue (élément fourni non uilisé)-------------------------------------------------

    private void exitAction() {
        // fermeture de l'interface JavaFX : on notifie sa fin de vie
        this.eolBarrier.countDown();
    }

    // menu principal  -----

    @FXML
    private void newUserMenuItemAction() {
        this.controleur.saisirUtilisateur();
    }

    @FXML
    private void quitterMenuButtonAction() {
        Platform.exit();
        this.exitAction();
    }

    // vue nouvel·le utilisa·teur/trice  -----

    @FXML
    private void createNewUserAction() {

        IHM.InfosUtilisateur data = new IHM.InfosUtilisateur(
                this.newUserEmailTextField.getText().strip().toLowerCase(),
                this.newUserSurnameTextField.getText().strip(),
                this.newUserForenameTextField.getText().strip()
        );
        this.controleur.creerUtilisateur(data);
        this.newUserOkButton.getScene().getWindow().hide();
    }

    @FXML
    private void cancelNewUserAction() {
        this.newUserCancelButton.getScene().getWindow().hide();
    }

    @FXML
    private void validateTextFields() {
        boolean isValid = true;

        isValid &= validateNonEmptyTextField(this.newUserForenameTextField);
        isValid &= validateNonEmptyTextField(this.newUserSurnameTextField);
        isValid &= validateEmailTextField(this.newUserEmailTextField);

        this.newUserOkButton.setDisable(!isValid);
    }

    private static void markTextFieldErrorStatus(TextField textField, boolean isValid) {
        if (isValid) {
            textField.setStyle(null);
        } else {
            textField.setStyle("-fx-control-inner-background: f8d7da");
        }
    }

    private static boolean validateNonEmptyTextField(TextField textField) {
        boolean isValid = textField.getText().strip().length() > 0;

        markTextFieldErrorStatus(textField, isValid);

        return isValid;
    }

    private static boolean validateEmailTextField(TextField textField) {
        EmailValidator validator = EmailValidator.getInstance(false, false);
        boolean isValid = validator.isValid(textField.getText().strip().toLowerCase());

        markTextFieldErrorStatus(textField, isValid);

        return isValid;
    }

    @FXML
    private void BtnSuivantAgenda(ActionEvent event) throws IOException {
        System.out.println(semaine.size());
        Scene scene = ((Node) event.getSource()).getScene();
        semaine.put(controleur.MettreLundi(tfDateEDT.getText()), scene);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate date = LocalDate.parse(tfDateEDT.getText(), formatter);
        Scene mainScene=null;
        System.out.println(semaine.containsKey(controleur.avancerSemaine(LocalDate.parse(tfDateEDT.getText(),formatter))));

        if (semaine.containsKey(controleur.avancerSemaine(LocalDate.parse(tfDateEDT.getText(),formatter)))){
            mainScene = semaine.get(controleur.avancerSemaine(LocalDate.parse(tfDateEDT.getText(),formatter)));
        }else {
            FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource("Emploi-du-temps.fxml"));
            mainViewLoader.setController(this);
            mainScene = new Scene(mainViewLoader.load(), 1149, 839);
        }
        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false); // Empêche l'utilisateur de redimensionner
        primaryStage.centerOnScreen();
        this.tfDateEDT = (Label) mainScene.lookup("#tfDateEDT");
        tfDateEDT.setText(controleur.avancerSemaine(date));
    }

    @FXML
    private void BtnPrecedentAgenda(ActionEvent event) throws IOException {
        Scene scene = ((Node) event.getSource()).getScene();
        semaine.put(controleur.MettreLundi(tfDateEDT.getText()), scene);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        LocalDate date = LocalDate.parse(tfDateEDT.getText(), formatter);
        Scene mainScene=null;
        if (semaine.containsKey(controleur.reculerrSemaine(LocalDate.parse(tfDateEDT.getText(),formatter)))){
            mainScene = semaine.get(controleur.reculerrSemaine(LocalDate.parse(tfDateEDT.getText(),formatter)));
        }else {
            FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource("Emploi-du-temps.fxml"));
            mainViewLoader.setController(this);
            mainScene = new Scene(mainViewLoader.load(), 1149, 839);
        }
        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false); // Empêche l'utilisateur de redimensionner
        primaryStage.centerOnScreen();
        this.tfDateEDT = (Label) mainScene.lookup("#tfDateEDT");
        tfDateEDT.setText(controleur.reculerrSemaine(date));
    }




//-----  Implémentation des méthodes abstraites  -------------------------------

    @Override
    public void demarrerInteraction() {
        // démarrage de l'interface JavaFX
        Platform.startup(() -> {
            Stage primaryStage = new Stage();
            primaryStage.setOnCloseRequest((WindowEvent t) -> this.exitAction());
            try {
                this.start(primaryStage);
            } catch (IOException exc) {
                throw new RuntimeException(exc);
            }
        });

        // attente de la fin de vie de l'interface JavaFX
        try {
            this.eolBarrier.await();
        } catch (InterruptedException exc) {
            System.err.println("Erreur d'exécution de l'interface.");
            System.err.flush();
        }
    }

    @Override
    public void informerUtilisateur(String msg, boolean succes) {
        final Alert alert = new Alert(
                succes ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING
        );
        alert.setTitle("GenEvent");
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @Override
    public void saisirUtilisateur() {
        try {
            FXMLLoader newUserViewLoader = new FXMLLoader(getClass().getResource("new-user-view.fxml"));
            newUserViewLoader.setController(this);
            Scene newUserScene = new Scene(newUserViewLoader.load());

            Stage newUserWindow = new Stage();
            newUserWindow.setTitle("Créer un·e utilisa·teur/trice");
            newUserWindow.initModality(Modality.APPLICATION_MODAL);
            newUserWindow.setScene(newUserScene);
            newUserWindow.showAndWait();
        } catch (IOException exc) {
            throw new RuntimeException(exc);
        }
    }

    @Override
    public void saisirNouvelEvenement(Set<String> nomsExistants) {
        throw new UnsupportedOperationException("Not supported yet.");
    }


}
