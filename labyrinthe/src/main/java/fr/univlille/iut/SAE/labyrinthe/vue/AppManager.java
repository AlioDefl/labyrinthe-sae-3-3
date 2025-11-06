package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * gestionnaire principal de l'application qui gere la navigation entre les differentes vues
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
     * initialise quelques joueurs de test pour la demonstration
     */
    private void initialiserJoueursTest() {
        joueurs.add(new Joueur("Alex", 1200, 3));
        joueurs.add(new Joueur("Matthieu", 800, 2));
        joueurs.add(new Joueur("Aliocha", 1500, 4));
        joueurs.add(new Joueur("Enzo", 600, 1));
        joueurs.add(new Joueur("Emile", 1500, 2));
    }
    
    /**
     * change la scene actuelle
     */
    public void changerScene(Scene nouvelleScene) {
        primaryStage.setScene(nouvelleScene);
    }
    
    // ========== MÉTHODES DE NAVIGATION ==========
    
    /**
     * affiche le menu principal (non connecte)
     */
    public void afficherMenuPrincipal() {
        MenuPrincipalVue menuVue = new MenuPrincipalVue(this);
        changerScene(menuVue.getScene());
    }
    
    /**
     * affiche le menu principal avec un joueur connecte
     */
    public void afficherMenuPrincipalConnecte() {
        MenuPrincipalConnecteVue menuVue = new MenuPrincipalConnecteVue(this);
        changerScene(menuVue.getScene());
    }
    
    /**
     * affiche la selection des profils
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

    //ReussisVue
    public void afficherReussis() {
        ReussisVue reussisVue = new ReussisVue(this);
        changerScene(reussisVue.getScene());
    }
    
    /**
     * affiche la selection du mode de jeu
     */
    public void afficherSelectionMode() {
        SelectionModeVue modeVue = new SelectionModeVue(this);
        changerScene(modeVue.getScene());
    }
    
    /**
     * affiche le mode libre avec parametres
     */
    public void afficherModeLibre() {
        ModeLibreVue modeLibreVue = new ModeLibreVue(this);
        changerScene(modeLibreVue.getScene());
    }
    
    /**
     * affiche le mode progression
     */
    public void afficherModeProgression() {
        ModeProgressionVue modeProgressionVue = new ModeProgressionVue(this);
        changerScene(modeProgressionVue.getScene());
    }

    public void afficherMenuBoutique() {
        MenuBoutiqueVue vue = new MenuBoutiqueVue(this);
        primaryStage.setScene(vue.getScene());
    }


    /**
     * affiche la selection de difficulte pour une nouvelle partie
     */
    public void afficherNouvellePartie() {
        this.modeDeJeu = new ModeProgression();
        EtapeVue etapeVue = new EtapeVue(this);
        changerScene(etapeVue.getScene());
    }
    
    /**
     * affiche la selection de partie a charger
     */
    public void afficherChargerPartie() {
        ChargerPartieVue chargerPartieVue = new ChargerPartieVue(this);
        changerScene(chargerPartieVue.getScene());
    }
    
    /**
     * affiche l'interface de jeu
     */
    public void afficherJeu(LabyrintheModele labyrinthe) {
        JeuVue jeuVue = new JeuVue(this, labyrinthe);
        changerScene(jeuVue.getScene());
    }


    
    /**
     * connecte un joueur et affiche le menu principal connecte
     */
    public void connecterJoueur(Joueur joueur) {
        this.joueurActuel = joueur;
        afficherMenuPrincipalConnecte();
    }

    public void saveGame() {
        SauvegardeManager.saveGame(joueurActuel, modeDeJeu);
    }

    public void chargerPartie(String nomFichier) {
        SauvegardeManager.SauvegardeData data = SauvegardeManager.loadGame(nomFichier);
        if (data != null) {
            this.joueurActuel = data.joueurActuel();
            this.modeDeJeu = data.modeDeJeu();
            this.modeDeJeu.initialiserObs();
            System.out.println("Partie chargée pour le joueur : " + joueurActuel.getNom());
            System.out.println("Mode de jeu : " + modeDeJeu.getClass().getSimpleName());
            EtapeVue etapeVue = new EtapeVue(this);
            changerScene(etapeVue.getScene());

        }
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
     * ajoute un nouveau joueur a la liste
     */
    public void ajouterJoueur(Joueur joueur) {
        joueurs.add(joueur);
    }
    
    /**
     * retourne la liste des joueurs
     */
    public List<Joueur> getJoueurs() {
        return joueurs;
    }
    
    /**
     * retourne le joueur actuellement connecte
     */
    public Joueur getJoueurActuel() {
        return joueurActuel;
    }
    
    /**
     * deconnecte le joueur actuel
     */
    public void deconnecterJoueur() {
        this.joueurActuel = null;
    }
    
    /**
     * retourne les dimensions de la fenetre
     */
    public int getWindowWidth() {
        return WINDOW_WIDTH;
    }
    
    public int getWindowHeight() {
        return WINDOW_HEIGHT;
    }
}
