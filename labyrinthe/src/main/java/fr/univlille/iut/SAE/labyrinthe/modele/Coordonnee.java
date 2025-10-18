package fr.univlille.iut.SAE.labyrinthe.modele;

import java.util.Objects;

/**
 * Représente une coordonnée dans le labyrinthe avec des positions x et y.
 * <p>
 * Cette classe permet de stocker et manipuler les coordonnées d'une cellule
 * ou d'un point dans le labyrinthe.
 * </p>
 */
public class Coordonnee {
    
    private int x;
    private int y;

    /**
     * Crée une nouvelle coordonnée avec les positions spécifiées.
     *
     * @param x position horizontale
     * @param y position verticale
     */
    public Coordonnee(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    /**
     * Compare cette coordonnée avec un autre objet pour l'égalité.
     * Deux coordonnées sont égales si elles ont les mêmes valeurs x et y.
     *
     * @param o l'objet à comparer
     * @return {@code true} si l'objet est une coordonnée avec les mêmes x et y, {@code false} sinon
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordonnee)) return false;
        Coordonnee c = (Coordonnee) o;
        return x == c.x && y == c.y;
    }

    /**
     * Retourne le code de hachage de la coordonnée basé sur x et y.
     *
     * @return le code de hachage
     */
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
