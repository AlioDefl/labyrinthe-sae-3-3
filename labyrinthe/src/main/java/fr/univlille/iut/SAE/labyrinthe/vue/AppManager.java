package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// gere navigation entre vues
public class AppManager extends Application implements Serializable {
    private Stage primaryStage;
    private Joueur joueurActuel = new Joueur("invité", 0, 6);
    private List<Joueur> joueurs;
    private ModeDeJeu modeDeJeu;

    // dimensions fenetre par defaut
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.joueurs = new ArrayList<>();
        this.modeDeJeu = null;

        initialiserJoueursTest();
        SoundManager.getInstance().demarrerMusique();
        afficherMenuPrincipal();

        primaryStage.setTitle("Labyrinthe");
        primaryStage.setResizable(true);
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(400);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    public void quitterApplication() {

        SoundManager.getInstance().arreterMusique();
        primaryStage.close();
    }

    // joueurs test
    private void initialiserJoueursTest() {
        joueurs.add(new Joueur("Alex", 1200, 3));
        joueurs.add(new Joueur("Matthieu", 800, 2));
        joueurs.add(new Joueur("Aliocha", 1500, 4));
        joueurs.add(new Joueur("Enzo", 600, 1));
        joueurs.add(new Joueur("Emile", 1500, 2));
    }

    public void changerScene(Scene nouvelleScene) {
        primaryStage.setScene(nouvelleScene);
    }

    public void afficherMenuPrincipal() {
        MenuPrincipalVue menuVue = new MenuPrincipalVue(this);
        changerScene(menuVue.getScene());
    }

    public void afficherMenuPrincipalConnecte() {
        MenuPrincipalConnecteVue menuVue = new MenuPrincipalConnecteVue(this);
        changerScene(menuVue.getScene());
    }

    public void afficherSelectionProfils() {
        SelectionProfilsVue profilsVue = new SelectionProfilsVue(this);
        changerScene(profilsVue.getScene());
    }

    public void afficherDefi(int etape) {
        DefisVue DefisVue = new DefisVue(this, etape);
        changerScene(DefisVue.getScene());
    }

    /**
     * affiche la creation d'un nouveau profil
     */
    public void afficherNouveauProfil() {
        NouveauProfilVue nouveauProfilVue = new NouveauProfilVue(this);
        changerScene(nouveauProfilVue.getScene());
    }

    /**
     * affiche les details d'un profil
     */
    public void afficherProfilDetaille(Joueur joueur) {
        this.joueurActuel = joueur;
        ProfilDetailleVue profilVue = new ProfilDetailleVue(this, joueur);
        changerScene(profilVue.getScene());
    }

    // ReussisVue
    public void afficherReussis() {
        ReussisVue reussisVue = new ReussisVue(this);
        changerScene(reussisVue.getScene());
    }

    public void afficherSelectionMode() {
        SelectionModeVue modeVue = new SelectionModeVue(this);
        changerScene(modeVue.getScene());
    }

    public void afficherModeLibre() {
        ModeLibreVue modeLibreVue = new ModeLibreVue(this);
        changerScene(modeLibreVue.getScene());
    }

    public void afficherModeProgression() {
        ModeProgressionVue modeProgressionVue = new ModeProgressionVue(this);
        changerScene(modeProgressionVue.getScene());
    }

    public void afficherMenuBoutique() {
        MenuBoutiqueVue vue = new MenuBoutiqueVue(this);
        primaryStage.setScene(vue.getScene());
    }

    public void afficherNouvellePartie() {
        this.modeDeJeu = new ModeProgression();
        EtapeVue etapeVue = new EtapeVue(this);
        changerScene(etapeVue.getScene());
    }

    public void afficherJeu(LabyrintheModele labyrinthe) {
        JeuVue jeuVue = new JeuVue(this, labyrinthe);
        changerScene(jeuVue.getScene());
    }

    // connecte joueur et charge sauvegarde si exists
    public void connecterJoueur(Joueur joueur) {
        this.joueurActuel = joueur;

        if (SauvegardeManager.hasSave(joueur.getNom())) {
            System.out.println("Sauvegarde détectée pour " + joueur.getNom() + ", chargement automatique...");
            chargerPartie(joueur.getNom());
        } else {
            System.out.println("Pas de sauvegarde pour " + joueur.getNom() + ", nouvelle partie.");
            afficherMenuPrincipalConnecte();
        }
    }

    public void saveGame() {
        SauvegardeManager.saveGame(joueurActuel, modeDeJeu);
    }

    public void afficherEtapes() {
        EtapeVue etapeVue = new EtapeVue(this);
        changerScene(etapeVue.getScene());
    }

    // charge sauvegarde
    public void chargerPartie(String nomJoueur) {
        Object[] data = SauvegardeManager.loadGame(nomJoueur);

        if (data != null) {
            this.joueurActuel = (Joueur) data[0];
            this.modeDeJeu = (ModeDeJeu) data[1];

            // reinitialiser observateurs
            if (this.modeDeJeu != null) {
                this.modeDeJeu.initialiserObs();
            }
        } else {
            System.err.println("Impossible de charger la partie de " + nomJoueur);
        }
    }

    public boolean hasSave(String nomJoueur) {
        return SauvegardeManager.hasSave(nomJoueur);
    }

    // continue defi sauvegarde
    public void continuerDefiEnCours() {
        if (modeDeJeu instanceof ModeProgression) {
            ModeProgression mode = (ModeProgression) modeDeJeu;
            LabyrintheModele labyrinthe = mode.getLabyrintheActuel();

            if (labyrinthe != null) {
                System.out.println("🎮 Reprise du défi en cours - Position du joueur : " +
                        labyrinthe.getPositionJoueur().getX() + "," +
                        labyrinthe.getPositionJoueur().getY());
                afficherJeu(labyrinthe);
            } else {
                System.out.println("⚠️ Aucun labyrinthe en cours, affichage des étapes");
                afficherEtapes();
            }
        }
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setJoueurActuel(Joueur joueurActuel) {
        this.joueurActuel = joueurActuel;
    }

    public void setJoueurs(List<Joueur> joueurs) {
        this.joueurs = joueurs;
    }

    public ModeDeJeu getModeDeJeu() {
        return modeDeJeu;
    }

    public void setModeDeJeu(ModeDeJeu modeDeJeu) {
        this.modeDeJeu = modeDeJeu;
    }

    public void ajouterJoueur(Joueur joueur) {
        joueurs.add(joueur);
    }

    public List<Joueur> getJoueurs() {
        return joueurs;
    }

    public Joueur getJoueurActuel() {
        return joueurActuel;
    }

    public void deconnecterJoueur() {
        this.joueurActuel = new Joueur("invité", 0, 6);
        this.modeDeJeu = null;
    }

    public int getWindowWidth() {
        return WINDOW_WIDTH;
    }

    public int getWindowHeight() {
        return WINDOW_HEIGHT;
    }
}
