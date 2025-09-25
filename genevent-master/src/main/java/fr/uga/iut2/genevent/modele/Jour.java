package fr.uga.iut2.genevent.modele;

import java.util.ArrayList;

/**
 * Représente un jour dans l’agenda d’un tournoi.
 * Contient le nom du jour et une liste d’heures disponibles.
 */
public class Jour {

    /** Nom du jour (ex. : "Lundi", "Mardi", etc.). */
    private String nomJour;

    /** Liste des heures disponibles dans la journée, espacées de 2h (ex. : 0, 2, ..., 22). */
    private ArrayList<Integer> heures;

    /**
     * Constructeur du jour.
     * Initialise la liste des heures de la journée (de 0h à 22h, toutes les 2 heures).
     *
     * @param nomJour le nom du jour
     */
    public Jour(String nomJour) {
        this.nomJour = nomJour;
        this.heures = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            heures.add(i * 2);
        }
    }

    // --- Accesseurs éventuels (ajoutés pour plus d'utilité dans l'application) ---

    /** @return le nom du jour */
    public String getNomJour() {
        return nomJour;
    }

    /** @return la liste des heures disponibles pour ce jour */
    public ArrayList<Integer> getHeures() {
        return heures;
    }
}
