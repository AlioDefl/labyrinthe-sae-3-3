package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.controleur.Controleur;
import fr.univlille.iut.SAE.labyrinthe.modele.*;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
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
    private Pane canvas;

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
        canvas = new Pane();
        if(appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 3) {
            dessinerGrilleAvecVisionReduite();
        } else {
            dessinerLabyrinthe();
        }
        jeuContainer.getChildren().addAll(difficulteLabel, canvas);



        // Zone des statistiques (droite)
        VBox statsContainer = creerStatsContainer();

        root.getChildren().addAll(jeuContainer, statsContainer);

        // Calculer la taille de la fenêtre basée sur la taille du labyrinthe
        int largeurLabyrinthe = labyrinthe.getLargeur();
        int hauteurLabyrinthe = labyrinthe.getHauteur();



        int largeurFenetre = Math.max(800, largeurLabyrinthe * tailleCase + 300); // +300 pour les stats
        int hauteurFenetre = Math.max(600, hauteurLabyrinthe * tailleCase + 100);

        this.scene = new Scene(root, largeurFenetre, hauteurFenetre);
    }



    private void dessinerLabyrinthe() {
        canvas.getChildren().clear();
        double size = tailleCase; // utiliser la taille des cases dynamique
        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();

        boolean[][] mursV = labyrinthe.getMurVerticaux();
        boolean[][] mursH = labyrinthe.getMurHorizontaux();

        int visionRayon = 1; // rayon autour du joueur
        Coordonnee pos = labyrinthe.getPositionJoueur();

        // murs verticaux
        for (int i = 0; i < largeur - 1; i++) {
            for (int j = 0; j < hauteur; j++) {
                if (mursV[i][j]) {
                    double x = (i + 1) * size;
                    double y1 = j * size;
                    double y2 = y1 + size;
                    Line line = new Line(x, y1, x, y2);
                    line.setStroke(Color.BLACK);
                    canvas.getChildren().add(line);
                }
            }
        }

        // murs horizontaux
        for (int j = 0; j < hauteur - 1; j++) {
            for (int i = 0; i < largeur; i++) {
                if (mursH[j][i]) {
                    double x1 = i * size;
                    double x2 = x1 + size;
                    double y = (j + 1) * size;
                    Line line = new Line(x1, y, x2, y);
                    line.setStroke(Color.BLACK);
                    canvas.getChildren().add(line);
                }
            }
        }

        // bordures extérieures
        Line top = new Line(0, 0, largeur * size, 0);
        Line bottom = new Line(0, hauteur * size, largeur * size, hauteur * size);
        Line left = new Line(0, 0, 0, hauteur * size);
        Line right = new Line(largeur * size, 0, largeur * size, hauteur * size);

        top.setStroke(Color.BLACK);
        bottom.setStroke(Color.BLACK);
        left.setStroke(Color.BLACK);
        right.setStroke(Color.BLACK);

        canvas.getChildren().addAll(top, bottom, left, right);

        // Ajouter le joueur au départ
        Coordonnee positionJoueur = labyrinthe.getPositionJoueur();
        Circle joueur = new Circle(positionJoueur.getY() * size + size / 2, positionJoueur.getX() * size + size / 2, size / 3, Color.BLUE);
        canvas.getChildren().add(joueur);

        // entrée (vert)
        Coordonnee entree = labyrinthe.getEntree();
        Circle start = new Circle(entree.getY() * size + size / 2, entree.getX() * size + size / 2, size / 3, Color.GREEN);
        canvas.getChildren().add(start);

        // sortie (rouge)
        Coordonnee sortie = labyrinthe.getSortie();
        Circle end = new Circle(
                sortie.getY() * tailleCase + tailleCase / 2, // x = colonne * taille
                sortie.getX() * tailleCase + tailleCase / 2, // y = ligne * taille
                size/3,
                Color.RED
        );



        canvas.getChildren().add(end);

        canvas.setPrefSize(largeur * size, hauteur * size);
    }

    /**
     * Dessine uniquement les murs visibles autour du joueur pour l'étape 3
     */
    private void dessinerGrilleAvecVisionReduite() {
        canvas.getChildren().clear();
        double size = tailleCase;
        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();
        Coordonnee posJoueur = labyrinthe.getPositionJoueur();
        int visionRayon = 1; // nombre de cases visibles autour du joueur

        boolean[][] mursV = labyrinthe.getMurVerticaux();
        boolean[][] mursH = labyrinthe.getMurHorizontaux();

        // Dessiner les murs verticaux visibles
        for (int i = 0; i < largeur - 1; i++) {
            for (int j = 0; j < hauteur; j++) {
                if (mursV[i][j]) {
                    if (Math.abs(i - posJoueur.getY()) <= visionRayon || Math.abs(i+1 - posJoueur.getY()) <= visionRayon) {
                        if (Math.abs(j - posJoueur.getX()) <= visionRayon) {
                            double x = (i + 1) * size;
                            double y1 = j * size;
                            double y2 = y1 + size;
                            Line line = new Line(x, y1, x, y2);
                            line.setStroke(Color.BLACK);
                            canvas.getChildren().add(line);
                        }
                    }
                }
            }
        }

        // Dessiner les murs horizontaux visibles
        for (int j = 0; j < hauteur - 1; j++) {
            for (int i = 0; i < largeur; i++) {
                if (mursH[j][i]) {
                    if (Math.abs(j - posJoueur.getX()) <= visionRayon || Math.abs(j+1 - posJoueur.getX()) <= visionRayon) {
                        if (Math.abs(i - posJoueur.getY()) <= visionRayon) {
                            double x1 = i * size;
                            double x2 = x1 + size;
                            double y = (j + 1) * size;
                            Line line = new Line(x1, y, x2, y);
                            line.setStroke(Color.BLACK);
                            canvas.getChildren().add(line);
                        }
                    }
                }
            }
        }

        // Ajouter le joueur
        Circle joueur = new Circle(posJoueur.getY() * size + size / 2, posJoueur.getX() * size + size / 2, size / 3, Color.BLUE);
        canvas.getChildren().add(joueur);

        // Entrée
        Coordonnee entree = labyrinthe.getEntree();
        Circle start = new Circle(entree.getY() * size + size / 2, entree.getX() * size + size / 2, size / 3, Color.GREEN);
        canvas.getChildren().add(start);

        // Sortie
        Coordonnee sortie = labyrinthe.getSortie();
        Circle end = new Circle(sortie.getY() * size + size / 2, sortie.getX() * size + size / 2, size / 3, Color.RED);
        canvas.getChildren().add(end);

        // bordures extérieures
        Line top = new Line(0, 0, largeur * size, 0);
        Line bottom = new Line(0, hauteur * size, largeur * size, hauteur * size);
        Line left = new Line(0, 0, 0, hauteur * size);
        Line right = new Line(largeur * size, 0, largeur * size, hauteur * size);

        top.setStroke(Color.BLACK);
        bottom.setStroke(Color.BLACK);
        left.setStroke(Color.BLACK);
        right.setStroke(Color.BLACK);

        canvas.getChildren().addAll(top, bottom, left, right);
        canvas.setPrefSize(largeur * size, hauteur * size);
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
        Label erreurLabel = new Label("");

        // Bouton sauvegarder
        Button sauvegarderButton = creerBouton("Sauvegarder", 150, 40);
        sauvegarderButton.setOnAction(e -> {
            if (appManager.getJoueurActuel().getNom() != "invité") {
                SauvegardePartie sauvegarde = new SauvegardePartie(appManager.getJoueurActuel(), difficulte, labyrinthe);
                sauvegarde.sauvegarder();
                System.out.println("Partie sauvegardée !");
            }else {
                erreurLabel.setText("Erreur, vous devez être connecté pour sauvegarder.");
                erreurLabel.setTextFill(Color.RED);
            }
        });

        // Bouton quitter
        Button quitterButton = creerBouton("Quitter", 150, 40);
        quitterButton.setOnAction(e -> {
            quitterJeu();
        });

        boutonsContainer.getChildren().addAll(sauvegarderButton, quitterButton, erreurLabel);

        statsContainer.getChildren().addAll(statsTitre, statsVBox, controlesContainer, boutonsContainer);

        return statsContainer;
    }

    //Quitter
    public void quitterJeu() {
        labyrinthe.remove(this);
        if(appManager.getModeDeJeu() instanceof ModeLibre) {
            appManager.afficherSelectionMode();
        } else {
            EtapeVue etapeVue = new EtapeVue(appManager);
            appManager.changerScene(etapeVue.getScene());
        }
    }


    /**
     * Crée le container des contrôles de déplacement
     */
    private VBox creerControlesContainer() {
        VBox controlesContainer = new VBox();
        controlesContainer.setSpacing(10);
        controlesContainer.setAlignment(Pos.CENTER);

        // Bouton haut
        Button hautButton = creerBoutonControle("^", 40, 40);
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

        Button gaucheButton = creerBoutonControle("<", 40, 40);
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

        Button droiteButton = creerBoutonControle(">", 40, 40);
        droiteButton.setOnAction(e -> {
            controleur.seDeplacer("droite");
            coupsJoues++;
            coupsRestants--;
            mettreAJourStats();
        });

        ligneCentrale.getChildren().addAll(gaucheButton, centreButton, droiteButton);

        // Bouton bas
        Button basButton = creerBoutonControle("v", 40, 40);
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
        int largeur = modele.getLargeur();
        int hauteur = modele.getHauteur();
        Coordonnee pos = modele.getPositionJoueur();

        if (modele.estReussi()) {
            labyrinthe.setReussi(true);
            score += coupsRestants * 10;

            if (appManager.getJoueurActuel() != null) {
                appManager.getJoueurActuel().validerDefi(difficulte);
                SauvegardePartie sauvegarde = new SauvegardePartie(appManager.getJoueurActuel(), difficulte, labyrinthe);
                sauvegarde.sauvegarder();
            }

            labyrinthe.remove(this);
            appManager.afficherReussis();
            return;
        }

        if (coupsRestants <= 0) {
            labyrinthe.remove(this);
            appManager.afficherSelectionMode();
            return;
        }

        // Mettre à jour le joueur et le labyrinthe selon l'étape
        if (appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 3) {
            dessinerGrilleAvecVisionReduite();
        } else {
            dessinerLabyrinthe();
        }

        // Mettre à jour les statistiques
        mettreAJourStats();
    }




    public Scene getScene() {
        return scene;
    }
}
