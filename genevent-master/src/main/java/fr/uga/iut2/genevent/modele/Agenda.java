package fr.uga.iut2.genevent.modele;

import java.util.ArrayList;

/**
 * Représente un agenda contenant une liste de jours.
 */
public class Agenda {
    private ArrayList<Jour> dates;

    /**
     * Constructeur qui initialise la liste des jours avec les jours de la semaine.
     */
    public Agenda() {
        dates = new ArrayList<>();
        setUp();
    }

    /**
     * Initialise la liste des jours avec les noms des jours de la semaine.
     */
    public void setUp(){
        dates.add(new Jour("Lundi"));
        dates.add(new Jour("Mardi"));
        dates.add(new Jour("Mercredi"));
        dates.add(new Jour("Jeudi"));
        dates.add(new Jour("Vendredi"));
        dates.add(new Jour("Samedi"));
        dates.add(new Jour("Dimanche"));
    }

    /**
     * Retourne la liste des jours de l'agenda.
     *
     * @return La liste des objets Jour représentant les jours de la semaine.
     */
    public ArrayList<Jour> getDates() {
        return dates;
    }
}
