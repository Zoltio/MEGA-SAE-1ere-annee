package fr.uga.iut2.genevent.vue;

import fr.uga.iut2.genevent.controleur.Controleur;
import fr.uga.iut2.genevent.controleur.ControleurJeux;
import fr.uga.iut2.genevent.modele.GenEvent;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JavaFXGUITest {

    GenEvent genEvent = new GenEvent();

    Controleur controleur;
    ControleurJeux controleurJeux = new ControleurJeux(genEvent);

    /**
     * Test pour vérifier le bon déroulé de la création d'instance de JavaFxGui
     */

    @Test
    public void testCreationInstance() {
        JavaFXGUI gui = new JavaFXGUI(controleur,controleurJeux);
        assertNotNull(gui, "L'instance JavaFXGUI doit être créée");
    }
}
