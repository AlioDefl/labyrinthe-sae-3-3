package main.java.fr.univlille.iut.SAE.labyrinthe;



import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JoueurTest {

    private static final String nomtest = "Enzo";

    @Test
    public void testInitialisationComplete() {
        // Test init avec tout les paramètres
        Joueur joueur = new Joueur(nomtest, 150, 3);

        assertEquals(nomtest, joueur.getNom());
        assertEquals(150, joueur.getScore());
        assertEquals(3, joueur.getEtapeMax());
    }

    @Test
    public void testInitialisationSimple() {
        // Vérif score et etape max sont de 0 par défaut
        Joueur joueur = new Joueur(nomtest);

        assertEquals(nomtest, joueur.getNom());
        assertEquals(0, joueur.getScore()); //  0 par défaut
        assertEquals(0, joueur.getEtapeMax()); //  0 par défaut
    }

    @Test
    public void testAjouterScore() {
        Joueur joueur = new Joueur(nomtest, 50, 1);

        // Ajout positif
        joueur.ajouterScore(25);
        assertEquals(75, joueur.getScore(), "Le score doit passer de 50 à 75.");

        // Ajout négatif
        joueur.ajouterScore(-10);
        assertEquals(65, joueur.getScore(), "Le score doit passer de 75 à 65.");
    }

    @Test
    public void testSetters() {
        Joueur joueur = new Joueur("test", 0, 0);

        // Test setNom
        joueur.setNom(nomtest);
        assertEquals(nomtest, joueur.getNom());

        // Test setEtapeMax
        joueur.setEtapeMax(10);
        assertEquals(10, joueur.getEtapeMax());
    }
}