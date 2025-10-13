package fr.univlille.iut.SAE.labyrinthe.modele;

public class Joueur {
    
    public String nom;
    public int score;
    public int etapeMax;
    
    
    public Joueur(String nom, int score, int etapeMax) {
        this.nom = nom;
        this.score = score;
        this.etapeMax = etapeMax;
    }

    public Joueur(String nom) {
        this(nom, 0, 0);
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getScore() {
        return score;
    }

    public int getEtapeMax() {
        return etapeMax;
    }

    public void setEtapeMax(int etapeMax) {
        this.etapeMax = etapeMax;
    }

    public void ajouterScore(int point) {
        this.score += point;
    }

    //public void ValiderDefi(Defi d) {
        
    //}
}
