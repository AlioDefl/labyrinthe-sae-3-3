

package fr.univlille.iut.SAE.labyrinthe.modele;

import java.io.*;

public class Partie implements Serializable {
    private Joueur joueur;
    private ModeDeJeu modeDeJeu;

    public Partie(Joueur joueur, ModeDeJeu modeDeJeu) {
        this.joueur = joueur;
        this.modeDeJeu = modeDeJeu;
    }

    public Partie(Joueur joueur) {
        this.joueur = joueur;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public ModeDeJeu getModeDeJeu() {
        return modeDeJeu;
    }

    public void setModeDeJeu(ModeDeJeu modeDeJeu) {
        this.modeDeJeu = modeDeJeu;
    }

    public void save() {
        if(modeDeJeu!=null || modeDeJeu.getClass() != ModeProgression.class){
            System.out.println("Sauvegarde Impossible");
        }
        try (ObjectOutputStream oos =  new ObjectOutputStream(new FileOutputStream("labyrinthe/docs/ressources/"+ joueur.getNom()))) {
            oos.writeObject(this);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}