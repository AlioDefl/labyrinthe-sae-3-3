package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestionnaire principal de l'application qui gère la navigation entre les différentes vues
 */
public class AppManager extends Application implements Serializable {
    private Stage primaryStage;
    private Joueur joueurActuel = new Joueur("invité", 0, 0);
    private List<Joueur> joueurs;
    private ModeDeJeu modeDeJeu;
    
    // Constantes pour les dimensions des fenêtres
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    
    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.joueurs = new ArrayList<>();
        this.modeDeJeu = null;
        
        // Initialiser avec quelques joueurs de test
        initialiserJoueursTest();
        
        // Démarrer avec le menu principal
        afficherMenuPrincipal();
        
        primaryStage.setTitle("Labyrinthe");
        primaryStage.setResizable(true);
        primaryStage.setMinWidth(600);
        primaryStage.setMinHeight(400);
        primaryStage.show();
    }


    public void quitterApplication() {
        primaryStage.close();
    }

    /**
     * Initialise quelques joueurs de test pour la démonstration
     */
    private void initialiserJoueursTest() {
        joueurs.add(new Joueur("Alex", 1200, 3));
        joueurs.add(new Joueur("Matthieu", 800, 2));
        joueurs.add(new Joueur("Aliocha", 1500, 4));
        joueurs.add(new Joueur("Enzo", 600, 1));
        joueurs.add(new Joueur("Emile", 1500, 2));
    }
    
    /**
     * Change la scène actuelle
     */
    public void changerScene(Scene nouvelleScene) {
        primaryStage.setScene(nouvelleScene);
    }
    
    // ========== MÉTHODES DE NAVIGATION ==========
    
    /**
     * Affiche le menu principal (non connecté)
     */
    public void afficherMenuPrincipal() {
        MenuPrincipalVue menuVue = new MenuPrincipalVue(this);
        changerScene(menuVue.getScene());
    }
    
    /**
     * Affiche le menu principal avec un joueur connecté
     */
    public void afficherMenuPrincipalConnecte() {
        MenuPrincipalConnecteVue menuVue = new MenuPrincipalConnecteVue(this);
        changerScene(menuVue.getScene());
    }
    
    /**
     * Affiche la sélection des profils
     */
    public void afficherSelectionProfils() {
        SelectionProfilsVue profilsVue = new SelectionProfilsVue(this);
        changerScene(profilsVue.getScene());
    }

    //Afficher les defis d'une etapes
    public void afficherDefi(int etape) {
        defisVue defisVue = new defisVue(this, etape);
        changerScene(defisVue.getScene());
    }
    
    /**
     * Affiche la création d'un nouveau profil
     */
    public void afficherNouveauProfil() {
        NouveauProfilVue nouveauProfilVue = new NouveauProfilVue(this);
        changerScene(nouveauProfilVue.getScene());
    }
    
    /**
     * Affiche les détails d'un profil
     */
    public void afficherProfilDetaille(Joueur joueur) {
        this.joueurActuel = joueur;
        ProfilDetailleVue profilVue = new ProfilDetailleVue(this, joueur);
        changerScene(profilVue.getScene());
    }

    //ReussisVue
    public void afficherReussis() {
        ReussisVue reussisVue = new ReussisVue(this);
        changerScene(reussisVue.getScene());
    }
    
    /**
     * Affiche la sélection du mode de jeu
     */
    public void afficherSelectionMode() {
        SelectionModeVue modeVue = new SelectionModeVue(this);
        changerScene(modeVue.getScene());
    }
    
    /**
     * Affiche le mode libre avec paramètres
     */
    public void afficherModeLibre() {
        ModeLibreVue modeLibreVue = new ModeLibreVue(this);
        changerScene(modeLibreVue.getScene());
    }
    
    /**
     * Affiche le mode progression
     */
    public void afficherModeProgression() {
        ModeProgressionVue modeProgressionVue = new ModeProgressionVue(this);
        changerScene(modeProgressionVue.getScene());
    }
    
    /**
     * Affiche la sélection de difficulté pour une nouvelle partie
     */
    public void afficherNouvellePartie() {
        this.modeDeJeu = new ModeProgression();
        EtapeVue etapeVue = new EtapeVue(this);
        changerScene(etapeVue.getScene());
    }
    
    /**
     * Affiche la sélection de partie à charger
     */
    public void afficherChargerPartie() {
        ChargerPartieVue chargerPartieVue = new ChargerPartieVue(this);
        changerScene(chargerPartieVue.getScene());
    }
    
    /**
     * Affiche l'interface de jeu
     */
    public void afficherJeu(LabyrintheModele labyrinthe) {
        JeuVue jeuVue = new JeuVue(this, labyrinthe);
        changerScene(jeuVue.getScene());
    }
    
    /**
     * Connecte un joueur et affiche le menu principal connecté
     */
    public void connecterJoueur(Joueur joueur) {
        this.joueurActuel = joueur;
        afficherMenuPrincipalConnecte();
    }



    // ========== MÉTHODES UTILITAIRES ==========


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

    /**
     * Ajoute un nouveau joueur à la liste
     */
    public void ajouterJoueur(Joueur joueur) {
        joueurs.add(joueur);
    }
    
    /**
     * Retourne la liste des joueurs
     */
    public List<Joueur> getJoueurs() {
        return joueurs;
    }
    
    /**
     * Retourne le joueur actuellement connecté
     */
    public Joueur getJoueurActuel() {
        return joueurActuel;
    }
    
    /**
     * Déconnecte le joueur actuel
     */
    public void deconnecterJoueur() {
        this.joueurActuel = null;
    }
    
    /**
     * Retourne les dimensions de la fenêtre
     */
    public int getWindowWidth() {
        return WINDOW_WIDTH;
    }
    
    public int getWindowHeight() {
        return WINDOW_HEIGHT;
    }
}
