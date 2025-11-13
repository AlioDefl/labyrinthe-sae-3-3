package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ModeLibreTest {

    private ModeLibre mode;
    private static final int LARGEUR_TEST = 20;
    private static final int HAUTEUR_TEST = 15;
    private static final int POURCENTAGE_TEST = 30;
    // Ajout d'une distance minimale pour le constructeur
    private static final int DISTANCE_MIN_TEST = 5;

    @BeforeEach
    public void setUp() {
        // Initialisation du ModeLibre avec des paramètres spécifiques
        mode = new ModeLibre(LARGEUR_TEST, HAUTEUR_TEST, POURCENTAGE_TEST, "aleatoire", DISTANCE_MIN_TEST);
    }

    @Test
    void testInitialisationParametres() {
        assertEquals(LARGEUR_TEST, mode.getLargeur());
        assertEquals(HAUTEUR_TEST, mode.getHauteur());
        assertEquals(POURCENTAGE_TEST, mode.getPourcentage());
    }

    @Test
    void testCreationLabyrintheModele() {
        assertNotNull(mode.getLabyrinthe(), "LabyrintheModele ne doit pas être null ");

        assertEquals(LARGEUR_TEST, mode.getLabyrinthe().getLargeur(), "Le labyrinthe doit avoir la bonne largeur.");
        assertEquals(HAUTEUR_TEST, mode.getLabyrinthe().getHauteur(), "Le labyrinthe doit avoir la bonne hauteur.");
        assertEquals(POURCENTAGE_TEST, mode.getLabyrinthe().getPourcentageMur(), "Le labyrinthe doit avoir le bon pourcentage de murs.");
    }
}
