package main.java.fr.univlille.iut.SAE.labyrinthe;



import fr.univlille.iut.SAE.labyrinthe.modele.Coordonnee;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CoordonneeTest {

    private static final int X1 = 10;
    private static final int Y1 = 20;
    private static final int X2 = 5;
    private static final int Y2 = 15;

    @Test
    public void testInitialisationEtGetters() {
        // Test constructeur et getters
        Coordonnee c = new Coordonnee(X1, Y1);

        assertEquals(X1, c.getX());
        assertEquals(Y1, c.getY());
    }

    @Test
    public void testSetters() {
        // Test si setters modif bien les valeurs
        Coordonnee c = new Coordonnee(0, 0);

        c.setX(X2);
        c.setY(Y2);

        assertEquals(X2, c.getX(), " setX doit modifier la valeur X.");
        assertEquals(Y2, c.getY(), "setY doit modifier la valeur  Y.");
    }

    @Test
    public void testEquals() {
        Coordonnee c = new Coordonnee(X1, Y1);

        assertTrue(c.equals(c), "test coordonnées égale a elle-meme");
    }

    @Test
    public void testEqualsVraieEgalite() {
        Coordonnee c1 = new Coordonnee(X1, Y1);
        Coordonnee c2 = new Coordonnee(X1, Y1);

        assertTrue(c1.equals(c2), "Deux coordonnées avec les mêmes valeurs doivent être égales.");
    }

    @Test
    public void testEqualsFausseEgalite() {
        Coordonnee c1 = new Coordonnee(X1, Y1);
        Coordonnee cX = new Coordonnee(X2, Y1);
        Coordonnee cY = new Coordonnee(X1, Y2);

        assertFalse(c1.equals(cX), "Coordonnées avec X différent pas egal");
        assertFalse(c1.equals(cY), "Coordonnées avec Y différent npas egal.");
        assertFalse(c1.equals(null), "Une coordonnée  égale à null.");
    }

    @Test
    public void testHashCodeEgalite() {
        // si deux objet egaux alors même hashcode
        Coordonnee c1 = new Coordonnee(X1, Y1);
        Coordonnee c2 = new Coordonnee(X1, Y1);

        assertTrue(c1.equals(c2));
        assertEquals(c1.hashCode(), c2.hashCode(), "Deux coordonnées égales = meme hashCode.");
    }

}