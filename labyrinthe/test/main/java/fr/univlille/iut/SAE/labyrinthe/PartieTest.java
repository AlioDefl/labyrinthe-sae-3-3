package fr.univlille.iut.SAE.labyrinthe;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import org.junit.jupiter.api.*;
import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class PartieTest {

    private Joueur joueur;
    private ModeDeJeu mode;
    private Partie partie;

    private static final String SAVE_PATH = "labyrinthe/docs/ressources/";

    @BeforeEach
    void setUp() {
        joueur = new Joueur("TestUser");
        mode = new ModeProgression(); // mode autorisé pour save()
        partie = new Partie(joueur, mode);

        // Création du dossier si absent
        new File(SAVE_PATH).mkdirs();
    }

    @AfterEach
    void cleanUp() {
        // On supprime le fichier généré après chaque test
        File f = new File(SAVE_PATH + joueur.getNom());
        if (f.exists()) f.delete();
    }

    @Test
    void testConstructeurComplet() {
        assertEquals(joueur, partie.getJoueur());
        assertEquals(mode, partie.getModeDeJeu());
    }

    @Test
    void testConstructeurAvecSeulementJoueur() {
        Partie p = new Partie(joueur);
        assertEquals(joueur, p.getJoueur());
        assertNull(p.getModeDeJeu());
    }

    @Test
    void testSavePossibleCreeFichier() {
        partie.save();

        File f = new File(SAVE_PATH + joueur.getNom());
        assertTrue(f.exists(), "Le fichier doit avoir été créé par save().");
    }

    @Test
    void testContenuFichierSauvegarde() throws Exception {
        partie.save();

        FileInputStream fis = new FileInputStream(SAVE_PATH + joueur.getNom());
        ObjectInputStream ois = new ObjectInputStream(fis);

        Partie p2 = (Partie) ois.readObject();

        assertEquals(joueur.getNom(), p2.getJoueur().getNom());
        assertTrue(p2.getModeDeJeu() instanceof ModeProgression);

        ois.close();
    }
}
