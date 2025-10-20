package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.controleur.Controleur;
import fr.univlille.iut.SAE.labyrinthe.modele.Coordonnee;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import fr.univlille.iut.SAE.labyrinthe.modele.SauvegardePartie;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vue de jeu améliorée avec statistiques
 */
public class JeuVue implements fr.univlille.iut.SAE.labyrinthe.modele.JeuObservateur {
    private Scene scene;
    private AppManager appManager;
    private LabyrintheModele labyrinthe;
    private Difficulte difficulte;
    private Controleur controleur;
    
    // Composants graphiques
    private Rectangle[][] grille;
    private GridPane gridPane;
    private Label scoreLabel;
    private Label coupsJouesLabel;
    private Label coupsRestantsLabel;
    private Label difficulteLabel;
    
    // Statistiques
    private int score = 0;
    private int coupsJoues = 0;
    private int coupsRestants;
    private int tailleCase = 30; // Réduire pour les grandes cartes
    
    public JeuVue(AppManager appManager, LabyrintheModele labyrinthe, Difficulte difficulte) {
        this.appManager = appManager;
        this.labyrinthe = labyrinthe;
        this.difficulte = difficulte;
        this.controleur = new Controleur(labyrinthe);
        // Calculer les coups restants basés sur la taille du labyrinthe
        this.coupsRestants = labyrinthe.getLargeur() * labyrinthe.getHauteur() / 2;
        
        // Générer le labyrinthe avant de créer l'interface
        labyrinthe.genererLaby();
        creerInterface();
        labyrinthe.add(this);
        
        // Sauvegarder la partie au début
        if (appManager.getJoueurActuel() != null) {
            SauvegardePartie sauvegarde = new SauvegardePartie(appManager.getJoueurActuel(), difficulte, labyrinthe);
            sauvegarde.sauvegarder();
        }
    }
    
    private void creerInterface() {
        HBox root = new HBox();
        root.setSpacing(20);
        root.setStyle("-fx-background-color: #f0f0f0;");
        
        // Zone de jeu (gauche)
        VBox jeuContainer = new VBox();
        jeuContainer.setSpacing(15);
        jeuContainer.setAlignment(Pos.CENTER);
        
        // Label de difficulté
        difficulteLabel = new Label(difficulte.toString());
        difficulteLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        difficulteLabel.setTextFill(Color.DARKGRAY);
        
        // Grille du labyrinthe
        gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        initialiserGrille();
        
        jeuContainer.getChildren().addAll(difficulteLabel, gridPane);
        
        // Zone des statistiques (droite)
        VBox statsContainer = creerStatsContainer();
        
        root.getChildren().addAll(jeuContainer, statsContainer);
        
        // Calculer la taille de la fenêtre basée sur la taille du labyrinthe
        int largeurLabyrinthe = labyrinthe.getLargeur();
        int hauteurLabyrinthe = labyrinthe.getHauteur();
        
        // Ajuster la taille des cases selon la taille du labyrinthe
        ajusterTailleCases(largeurLabyrinthe, hauteurLabyrinthe);
        
        int largeurFenetre = Math.max(800, largeurLabyrinthe * tailleCase + 300); // +300 pour les stats
        int hauteurFenetre = Math.max(600, hauteurLabyrinthe * tailleCase + 100);
        
        this.scene = new Scene(root, largeurFenetre, hauteurFenetre);
    }
    
    /**
     * Crée le container des statistiques
     */
    private VBox creerStatsContainer() {
        VBox statsContainer = new VBox();
        statsContainer.setSpacing(20);
        statsContainer.setAlignment(Pos.CENTER);
        statsContainer.setPrefWidth(200);
        
        // Titre des stats
        Label statsTitre = new Label("Vos stats");
        statsTitre.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        statsTitre.setTextFill(Color.DARKGRAY);
        
        // Statistiques
        VBox statsVBox = new VBox();
        statsVBox.setSpacing(10);
        statsVBox.setAlignment(Pos.CENTER_LEFT);
        
        scoreLabel = new Label("Score : " + score);
        scoreLabel.setFont(Font.font("Arial", 14));
        scoreLabel.setTextFill(Color.DARKGRAY);
        
        coupsJouesLabel = new Label("Nombres de coups joué : " + coupsJoues);
        coupsJouesLabel.setFont(Font.font("Arial", 14));
        coupsJouesLabel.setTextFill(Color.DARKGRAY);
        
        coupsRestantsLabel = new Label("Nombres de coups Restant : " + coupsRestants);
        coupsRestantsLabel.setFont(Font.font("Arial", 14));
        coupsRestantsLabel.setTextFill(Color.DARKGRAY);
        
        statsVBox.getChildren().addAll(scoreLabel, coupsJouesLabel, coupsRestantsLabel);
        
        // Contrôles de déplacement
        VBox controlesContainer = creerControlesContainer();
        
        // Boutons d'action
        VBox boutonsContainer = new VBox();
        boutonsContainer.setSpacing(10);
        boutonsContainer.setAlignment(Pos.CENTER);
        
        // Bouton sauvegarder
        Button sauvegarderButton = creerBouton("Sauvegarder", 150, 40);
        sauvegarderButton.setOnAction(e -> {
            if (appManager.getJoueurActuel() != null) {
                SauvegardePartie sauvegarde = new SauvegardePartie(appManager.getJoueurActuel(), difficulte, labyrinthe);
                sauvegarde.sauvegarder();
                System.out.println("Partie sauvegardée !");
            }
        });
        
        // Bouton quitter
        Button quitterButton = creerBouton("Quitter", 150, 40);
        quitterButton.setOnAction(e -> {
            labyrinthe.remove(this);
            appManager.afficherSelectionMode();
        });
        
        boutonsContainer.getChildren().addAll(sauvegarderButton, quitterButton);
        
        statsContainer.getChildren().addAll(statsTitre, statsVBox, controlesContainer, boutonsContainer);
        
        return statsContainer;
    }
    
    /**
     * Crée le container des contrôles de déplacement
     */
    private VBox creerControlesContainer() {
        VBox controlesContainer = new VBox();
        controlesContainer.setSpacing(10);
        controlesContainer.setAlignment(Pos.CENTER);
        
        // Bouton haut
        Button hautButton = creerBoutonControle("H", 40, 40);
        hautButton.setOnAction(e -> {
            controleur.seDeplacer("haut");
            coupsJoues++;
            coupsRestants--;
            mettreAJourStats();
        });
        
        // Boutons gauche, centre, droite
        HBox ligneCentrale = new HBox();
        ligneCentrale.setSpacing(10);
        ligneCentrale.setAlignment(Pos.CENTER);
        
        Button gaucheButton = creerBoutonControle("G", 40, 40);
        gaucheButton.setOnAction(e -> {
            controleur.seDeplacer("gauche");
            coupsJoues++;
            coupsRestants--;
            mettreAJourStats();
        });
        
        Button centreButton = new Button(); // Bouton vide pour l'alignement
        centreButton.setPrefSize(40, 40);
        centreButton.setDisable(true);
        centreButton.setStyle("-fx-background-color: transparent;");
        
        Button droiteButton = creerBoutonControle("D", 40, 40);
        droiteButton.setOnAction(e -> {
            controleur.seDeplacer("droite");
            coupsJoues++;
            coupsRestants--;
            mettreAJourStats();
        });
        
        ligneCentrale.getChildren().addAll(gaucheButton, centreButton, droiteButton);
        
        // Bouton bas
        Button basButton = creerBoutonControle("B", 40, 40);
        basButton.setOnAction(e -> {
            controleur.seDeplacer("bas");
            coupsJoues++;
            coupsRestants--;
            mettreAJourStats();
        });
        
        controlesContainer.getChildren().addAll(hautButton, ligneCentrale, basButton);
        
        return controlesContainer;
    }
    
    /**
     * Crée un bouton de contrôle
     */
    private Button creerBoutonControle(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
            "-fx-background-color: #e0e0e0; " +
            "-fx-text-fill: #333333; " +
            "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-border-radius: 20px; " +
            "-fx-background-radius: 20px; " +
            "-fx-border-color: #cccccc; " +
            "-fx-border-width: 1px;"
        );
        
        // Effet de survol
        bouton.setOnMouseEntered(e -> 
            bouton.setStyle(
                "-fx-background-color: #d0d0d0; " +
                "-fx-text-fill: #333333; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 20px; " +
                "-fx-background-radius: 20px; " +
                "-fx-border-color: #bbbbbb; " +
                "-fx-border-width: 1px;"
            )
        );
        
        bouton.setOnMouseExited(e -> 
            bouton.setStyle(
                "-fx-background-color: #e0e0e0; " +
                "-fx-text-fill: #333333; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-border-radius: 20px; " +
                "-fx-background-radius: 20px; " +
                "-fx-border-color: #cccccc; " +
                "-fx-border-width: 1px;"
            )
        );
        
        return bouton;
    }
    
    /**
     * Ajuste la taille des cases selon la taille du labyrinthe
     */
    private void ajusterTailleCases(int largeur, int hauteur) {
        int maxDimension = Math.max(largeur, hauteur);
        
        if (maxDimension <= 10) {
            tailleCase = 40;
        } else if (maxDimension <= 20) {
            tailleCase = 30;
        } else if (maxDimension <= 30) {
            tailleCase = 20;
        } else {
            tailleCase = 15;
        }
    }
    
    /**
     * Initialise la grille du labyrinthe
     */
    private void initialiserGrille() {
        gridPane.getChildren().clear();
        boolean[][] lab = labyrinthe.getGrille();
        Coordonnee pos = labyrinthe.getPositionJoueur();
        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();
        
        grille = new Rectangle[largeur][hauteur];
        
        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < hauteur; j++) {
                Rectangle rect = new Rectangle(tailleCase, tailleCase);
                rect.setStroke(Color.BLACK);
                rect.setStrokeWidth(1);
                
                if (i == pos.getX() && j == pos.getY()) {
                    rect.setFill(Color.RED); // Joueur
                } else if (i == largeur - 1 && j == hauteur - 1) {
                    rect.setFill(Color.BLUE); // Sortie
                } else {
                    rect.setFill(lab[i][j] ? Color.DARKGRAY : Color.WHITE);
                }
                
                grille[i][j] = rect;
                gridPane.add(rect, i, j);
            }
        }
    }
    
    /**
     * Met à jour les statistiques affichées
     */
    private void mettreAJourStats() {
        scoreLabel.setText("Score : " + score);
        coupsJouesLabel.setText("Nombres de coups joué : " + coupsJoues);
        coupsRestantsLabel.setText("Nombres de coups Restant : " + coupsRestants);
    }
    
    /**
     * Crée un bouton stylisé
     */
    private Button creerBouton(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
            "-fx-background-color: #e0e0e0; " +
            "-fx-text-fill: #333333; " +
            "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-border-radius: 5px; " +
            "-fx-background-radius: 5px; " +
            "-fx-border-color: #cccccc; " +
            "-fx-border-width: 1px;"
        );
        
        return bouton;
    }
    
    @Override
    public void update(LabyrintheModele modele) {
        boolean[][] lab = modele.getGrille();
        Coordonnee pos = modele.getPositionJoueur();
        int largeur = modele.getLargeur();
        int hauteur = modele.getHauteur();
        
        // Vérifier si le joueur a gagné
        if (modele.estReussi()) {
            System.out.println("Félicitations ! Vous avez gagné !");
            // Calculer le score basé sur les coups restants
            score += coupsRestants * 10;
            
            // Valider le défi pour le joueur connecté
            if (appManager.getJoueurActuel() != null) {
                appManager.getJoueurActuel().validerDefi(difficulte);
                
                // Sauvegarder la partie
                SauvegardePartie sauvegarde = new SauvegardePartie(appManager.getJoueurActuel(), difficulte, labyrinthe);
                sauvegarde.sauvegarder();
            }
            
            labyrinthe.remove(this);
            appManager.afficherSelectionMode();
            return;
        }
        
        // Vérifier si le joueur a perdu (plus de coups)
        if (coupsRestants <= 0) {
            System.out.println("Partie terminée ! Plus de coups disponibles.");
            labyrinthe.remove(this);
            appManager.afficherSelectionMode();
            return;
        }
        
        // Mettre à jour la grille
        for (int i = 0; i < largeur; i++) {
            for (int j = 0; j < hauteur; j++) {
                if (i == pos.getX() && j == pos.getY()) {
                    grille[i][j].setFill(Color.RED); // Joueur
                } else if (i == largeur - 1 && j == hauteur - 1) {
                    grille[i][j].setFill(Color.BLUE); // Sortie
                } else {
                    // Afficher les murs en gris foncé, les chemins en blanc
                    grille[i][j].setFill(lab[i][j] ? Color.DARKGRAY : Color.WHITE);
                }
            }
        }
    }
    
    public Scene getScene() {
        return scene;
    }
}
