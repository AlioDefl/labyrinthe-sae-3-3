package fr.univlille.iut.SAE.labyrinthe.modele;

public enum Difficulte {
    FACILE,
    MOYEN,
    DIFFICILE;

    public static Difficulte getDifficulte(int ordinal) {
        return Difficulte.values()[ordinal];
    }
}
