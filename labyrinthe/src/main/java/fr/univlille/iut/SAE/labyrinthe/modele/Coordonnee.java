package fr.univlille.iut.SAE.labyrinthe.modele;

import java.util.Objects;

public class Coordonnee implements java.io.Serializable {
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

    public int distance(Coordonnee tempSortie) {
        return Math.abs(this.x - tempSortie.x) + Math.abs(this.y - tempSortie.y);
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