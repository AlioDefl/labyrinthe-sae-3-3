package main.java.fr.univlille.iut.SAE.labyrinthe;



import fr.univlille.iut.SAE.labyrinthe.modele.Jeu;
import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import fr.univlille.iut.SAE.labyrinthe.modele.Partie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class JeuTest {

    private Partie partieInitiale;
    private Jeu jeu;

    // Utilisation d'une instance réelle de Partie pour l'initialisation,
    // en passant un objet Joueur minimal.
    @BeforeEach
    public void setUp() {
        partieInitiale = new Partie(new Joueur("Testeur"));
        jeu = new Jeu(partieInitiale);
    }

    @Test
    void testConstructeurEtGetPartie() {
        // Vérifie l'initialisation
        assertNotNull(jeu, "L'objet Jeu ne doit pas être null.");
        assertEquals(partieInitiale, jeu.getPartie(), "La partie doit correspondre à celle passée au constructeur.");
        assertNull(jeu.getPartie().getModeDeJeu(), "Le mode de jeu n'a pas été défini dans la partie initiale.");
    }

    @Test
    void testSetPartie() {
        Partie nouvellePartie = new Partie(new Joueur("Nouvelle"));

        // Change la partie associée
        jeu.setPartie(nouvellePartie);

        // Vérifie que le changement a été effectué
        assertEquals(nouvellePartie, jeu.getPartie(), "Le setter doit mettre à jour la partie associée.");
        assertNotEquals(partieInitiale, jeu.getPartie(), "L'ancienne partie ne doit plus être la partie actuelle.");
    }
}