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
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Background;
import javafx.scene.transform.Rotate;

public class JeuVue implements fr.univlille.iut.SAE.labyrinthe.modele.JeuObservateur {
    private Scene scene;
    private AppManager appManager;
    private LabyrintheModele labyrinthe;
    private Controleur controleur;

    private Rectangle[][] grille;
    private GridPane gridPane;
    private Label scoreLabel;
    private Label coupsJouesLabel;
    private Label coupsRestantsLabel;
    private Pane canvas;

    private int score = 0;
    private int coupsJoues = 0;
    private int tailleCase = 30;
    private String directionActuelle = "droite";
    private Image bobImage;

    public JeuVue(AppManager appManager, LabyrintheModele labyrinthe) {
        this.appManager = appManager;
        this.labyrinthe = labyrinthe;
        this.controleur = new Controleur(labyrinthe);

        this.coupsJoues = labyrinthe.getCoupsJoues();
        System.out.println("🎮 Démarrage du jeu - Coups joués : " + this.coupsJoues);

        try {
            this.bobImage = new Image(getClass().getResourceAsStream("/images/bob.png"));
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de l'image de Bob : " + e.getMessage());
            this.bobImage = null;
        }

        creerInterface();
        labyrinthe.add(this);
    }

    private void creerInterface() {
        HBox root = new HBox();
        root.setSpacing(20);

        try {
            Image bgImage = new Image(getClass().getResourceAsStream("/images/arriere-plan1.jpg"));
            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false,
                    true);
            BackgroundImage backgroundImage = new BackgroundImage(bgImage, BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
            root.setBackground(new Background(backgroundImage));
        } catch (Exception e) {
            root.setStyle("-fx-background-color: #87CEEB;");
            e.printStackTrace();
        }

        VBox jeuContainer = new VBox();
        jeuContainer.setSpacing(15);
        jeuContainer.setAlignment(Pos.CENTER);

        canvas = new Pane();
        System.out.println("Redessin du labyrinthe avec direction : " + directionActuelle);
        if (appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 3
                || labyrinthe.getEtapeActuelle() == 5) {
            dessinerGrilleAvecVisionReduite();
        } else if (appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 6) {
            dessinerLabyrintheCarte();
        } else {
            dessinerLabyrinthe();
        }
        jeuContainer.getChildren().addAll(canvas);

        VBox statsContainer = creerStatsContainer();
        root.getChildren().addAll(jeuContainer, statsContainer);
        int largeurLabyrinthe = labyrinthe.getLargeur();
        int hauteurLabyrinthe = labyrinthe.getHauteur();
        int largeurFenetre = Math.max(800, largeurLabyrinthe * tailleCase + 300);
        int hauteurFenetre = Math.max(600, hauteurLabyrinthe * tailleCase + 100);

        this.scene = new Scene(root, largeurFenetre, hauteurFenetre);

        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case Z:
                case UP:
                    deplacerEtMettreAJourStats("haut");
                    break;
                case Q:
                case LEFT:
                    deplacerEtMettreAJourStats("gauche");
                    break;
                case S:
                case DOWN:
                    deplacerEtMettreAJourStats("bas");
                    break;
                case D:
                case RIGHT:
                    deplacerEtMettreAJourStats("droite");
                    break;
                default:
                    break;
            }
            event.consume();
        });

    }

    public void deplacerEtMettreAJourStats(String direction) {
        directionActuelle = direction;
        System.out.println("Direction mise à jour : " + directionActuelle + " (rotation: "
                + getRotationPourDirection(directionActuelle) + "°)");
        controleur.seDeplacer(direction);
        coupsJoues++;
        labyrinthe.enelverCoupsRestants(1);
        mettreAJourStats();
    }

    private void dessinerLabyrinthe() {
        canvas.getChildren().clear();
        double size = tailleCase;
        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();

        Rectangle fond = new Rectangle(0, 0, largeur * size, hauteur * size);
        fond.setFill(Color.rgb(255, 255, 255, 0.65));
        canvas.getChildren().add(fond);

        boolean[][] mursV = labyrinthe.getMurVerticaux();
        boolean[][] mursH = labyrinthe.getMurHorizontaux();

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

        Line top = new Line(0, 0, largeur * size, 0);
        Line bottom = new Line(0, hauteur * size, largeur * size, hauteur * size);
        Line left = new Line(0, 0, 0, hauteur * size);
        Line right = new Line(largeur * size, 0, largeur * size, hauteur * size);
        top.setStroke(Color.BLACK);
        bottom.setStroke(Color.BLACK);
        left.setStroke(Color.BLACK);
        right.setStroke(Color.BLACK);
        canvas.getChildren().addAll(top, bottom, left, right);

        Coordonnee entree = labyrinthe.getEntree();
        try {
            Image departImage = new Image(getClass().getResourceAsStream("/images/depart.png"));
            ImageView departView = new ImageView(departImage);
            departView.setFitWidth(size);
            departView.setFitHeight(size);
            departView.setX(entree.getY() * size);
            departView.setY(entree.getX() * size);
            canvas.getChildren().add(departView);
        } catch (Exception e) {
            Circle start = new Circle(entree.getY() * size + size / 2, entree.getX() * size + size / 2, size / 3,
                    Color.GREEN);
            canvas.getChildren().add(start);
        }

        Coordonnee sortie = labyrinthe.getSortie();
        try {
            Image arriveImage = new Image(getClass().getResourceAsStream("/images/Arrive.jpg"));
            ImageView arriveView = new ImageView(arriveImage);
            arriveView.setFitWidth(size);
            arriveView.setFitHeight(size);
            arriveView.setX(sortie.getY() * size);
            arriveView.setY(sortie.getX() * size);
            canvas.getChildren().add(arriveView);
        } catch (Exception e) {
            Circle end = new Circle(sortie.getY() * size + size / 2, sortie.getX() * size + size / 2, size / 3,
                    Color.RED);
            canvas.getChildren().add(end);
        }

        Coordonnee positionJoueur = labyrinthe.getPositionJoueur();
        if (bobImage != null) {
            Group bobGroup = new Group();

            Rectangle clip = new Rectangle(0, 0, size, size);
            bobGroup.setClip(clip);

            ImageView bobView = new ImageView(bobImage);
            bobView.setFitWidth(size);
            bobView.setFitHeight(size);
            bobView.setSmooth(true);

            bobView.setX(0);
            bobView.setY(0);

            double rotation = getRotationPourDirection(directionActuelle);
            Rotate rotate = new Rotate(rotation, size / 2, size / 2);
            bobView.getTransforms().clear();
            bobView.getTransforms().add(rotate);

            bobGroup.getChildren().add(bobView);

            double x = positionJoueur.getY() * size;
            double y = positionJoueur.getX() * size;
            bobGroup.setLayoutX(x);
            bobGroup.setLayoutY(y);

            System.out.println("Dessin de Bob à (" + positionJoueur.getX() + "," + positionJoueur.getY()
                    + ") direction=" + directionActuelle + " rotation=" + rotation);

            canvas.getChildren().add(bobGroup);
        } else {
            Circle joueur = new Circle(positionJoueur.getY() * size + size / 2, positionJoueur.getX() * size + size / 2,
                    size / 3, Color.BLUE);
            canvas.getChildren().add(joueur);
        }

        canvas.setPrefSize(largeur * size, hauteur * size);
    }

    private void dessinerGrilleAvecVisionReduite() {
        canvas.getChildren().clear();
        double size = tailleCase;
        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();
        Coordonnee posJoueur = labyrinthe.getPositionJoueur();
        int visionRayon = 1;

        boolean[][] mursV = labyrinthe.getMurVerticaux();
        boolean[][] mursH = labyrinthe.getMurHorizontaux();

        for (int i = 0; i < largeur - 1; i++) {
            for (int j = 0; j < hauteur; j++) {
                if (mursV[i][j]
                        && (Math.abs(i - posJoueur.getY()) <= visionRayon
                                || Math.abs(i + 1 - posJoueur.getY()) <= visionRayon)
                        && Math.abs(j - posJoueur.getX()) <= visionRayon) {
                    Line line = new Line((i + 1) * size, j * size, (i + 1) * size, j * size + size);
                    line.setStroke(Color.BLACK);
                    canvas.getChildren().add(line);
                }
            }
        }

        for (int j = 0; j < hauteur - 1; j++) {
            for (int i = 0; i < largeur; i++) {
                if (mursH[j][i]
                        && (Math.abs(j - posJoueur.getX()) <= visionRayon
                                || Math.abs(j + 1 - posJoueur.getX()) <= visionRayon)
                        && Math.abs(i - posJoueur.getY()) <= visionRayon) {
                    Line line = new Line(i * size, (j + 1) * size, i * size + size, (j + 1) * size);
                    line.setStroke(Color.BLACK);
                    canvas.getChildren().add(line);
                }
            }
        }

        try {
            Image departImage = new Image(getClass().getResourceAsStream("/images/depart.png"));
            ImageView departView = new ImageView(departImage);
            departView.setFitWidth(size);
            departView.setFitHeight(size);
            departView.setX(labyrinthe.getEntree().getY() * size);
            departView.setY(labyrinthe.getEntree().getX() * size);
            canvas.getChildren().add(departView);
        } catch (Exception e) {
            Circle start = new Circle(labyrinthe.getEntree().getY() * size + size / 2,
                    labyrinthe.getEntree().getX() * size + size / 2, size / 3, Color.GREEN);
            canvas.getChildren().add(start);
        }

        try {
            Image arriveImage = new Image(getClass().getResourceAsStream("/images/Arrive.jpg"));
            ImageView arriveView = new ImageView(arriveImage);
            arriveView.setFitWidth(size);
            arriveView.setFitHeight(size);
            arriveView.setX(labyrinthe.getSortie().getY() * size);
            arriveView.setY(labyrinthe.getSortie().getX() * size);
            canvas.getChildren().add(arriveView);
        } catch (Exception e) {
            Circle end = new Circle(labyrinthe.getSortie().getY() * size + size / 2,
                    labyrinthe.getSortie().getX() * size + size / 2, size / 3, Color.RED);
            canvas.getChildren().add(end);
        }

        if (bobImage != null) {
            Group bobGroup = new Group();

            Rectangle clip = new Rectangle(0, 0, size, size);
            bobGroup.setClip(clip);

            ImageView bobView = new ImageView(bobImage);
            bobView.setFitWidth(size);
            bobView.setFitHeight(size);
            bobView.setSmooth(true);

            bobView.setX(0);
            bobView.setY(0);

            double rotation = getRotationPourDirection(directionActuelle);
            Rotate rotate = new Rotate(rotation, size / 2, size / 2);
            bobView.getTransforms().clear();
            bobView.getTransforms().add(rotate);

            bobGroup.getChildren().add(bobView);

            double x = posJoueur.getY() * size;
            double y = posJoueur.getX() * size;
            bobGroup.setLayoutX(x);
            bobGroup.setLayoutY(y);

            System.out.println("Dessin de Bob (vision réduite) à (" + posJoueur.getX() + "," + posJoueur.getY()
                    + ") direction=" + directionActuelle + " rotation=" + rotation);

            canvas.getChildren().add(bobGroup);
        } else {
            Circle joueur = new Circle(posJoueur.getY() * size + size / 2, posJoueur.getX() * size + size / 2, size / 3,
                    Color.BLUE);
            canvas.getChildren().add(joueur);
        }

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

    private VBox creerStatsContainer() {
        VBox statsContainer = new VBox();
        statsContainer.setSpacing(20);
        statsContainer.setAlignment(Pos.CENTER);
        statsContainer.setPrefWidth(250);
        statsContainer.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.8); -fx-padding: 15px; -fx-background-radius: 10px;");

        Label statsTitre = new Label("Vos stats");
        statsTitre.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        statsTitre.setTextFill(Color.web("#FF1493"));

        VBox statsVBox = new VBox();
        statsVBox.setSpacing(10);
        statsVBox.setAlignment(Pos.CENTER_LEFT);

        scoreLabel = new Label("Score : " + score);
        coupsJouesLabel = new Label("Nombres de coups joué : " + coupsJoues);
        coupsRestantsLabel = new Label("Nombres de coups Restant : " + labyrinthe.getCoupsRestants());
        statsVBox.getChildren().addAll(scoreLabel, coupsJouesLabel, coupsRestantsLabel);

        VBox controlesContainer = creerControlesContainer();
        VBox boutonsContainer = new VBox();
        boutonsContainer.setSpacing(10);
        boutonsContainer.setAlignment(Pos.CENTER);

        Label erreurLabel = new Label("");

        Button sauvegarderButton = creerBouton("Sauvegarder", 150, 40);
        sauvegarderButton.setOnAction(e -> {
            if (!appManager.getJoueurActuel().getNom().equals("invité")
                    && appManager.getModeDeJeu() instanceof ModeProgression) {
                labyrinthe.setCoupsJoues(coupsJoues);
                appManager.saveGame();
                System.out.println("Partie sauvegardée ! Coups joués : " + coupsJoues);
            } else {
                erreurLabel.setText("Erreur, vous devez être connecté pour sauvegarder.");
                erreurLabel.setTextFill(Color.RED);
            }
        });

        Button recommencerButton = creerBouton("Recommencer", 150, 40);
        recommencerButton.setOnAction(e -> {
            labyrinthe.reinitialiser();
            coupsJoues = 0;

            System.out.println("Redessin du labyrinthe avec direction : " + directionActuelle);
            if (appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 3
                    || labyrinthe.getEtapeActuelle() == 5) {
                dessinerGrilleAvecVisionReduite();
            } else if (appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 6) {
                dessinerLabyrintheCarte();
            } else {
                dessinerLabyrinthe();
            }
            mettreAJourStats();
            System.out.println("Défi recommencé");
        });

        Button quitterButton = creerBouton("Quitter", 150, 40);
        quitterButton.setOnAction(e -> quitterJeu());

        boutonsContainer.getChildren().addAll(sauvegarderButton, recommencerButton, quitterButton, erreurLabel);

        Button inventaireButton = creerBouton("Inventaire", 150, 40);
        inventaireButton.setOnAction(e -> ouvrirInventaire());
        boutonsContainer.getChildren().add(inventaireButton);

        Button parametresButton = creerBouton("⚙ Audio", 150, 40);
        parametresButton.setOnAction(e -> new ParametresAudioVue());
        boutonsContainer.getChildren().add(parametresButton);

        statsContainer.getChildren().addAll(statsTitre, statsVBox, controlesContainer, boutonsContainer);

        return statsContainer;
    }

    public void quitterJeu() {
        labyrinthe.remove(this);

        if (appManager.getModeDeJeu() instanceof ModeProgression &&
                !appManager.getJoueurActuel().getNom().equals("invité")) {
            labyrinthe.setCoupsJoues(coupsJoues);
            appManager.saveGame();
            System.out.println("sauvegarde automatique - coups joués : " + coupsJoues);
        }

        if (appManager.getModeDeJeu() instanceof ModeLibre) {
            appManager.afficherSelectionMode();
        } else {
            EtapeVue etapeVue = new EtapeVue(appManager);
            appManager.changerScene(etapeVue.getScene());
        }
    }

    private VBox creerControlesContainer() {
        VBox controlesContainer = new VBox();
        controlesContainer.setSpacing(10);
        controlesContainer.setAlignment(Pos.CENTER);

        Button hautButton = creerBoutonControle("^", 40, 40);
        hautButton.setOnAction(e -> {
            directionActuelle = "haut";
            controleur.seDeplacer("haut");
            coupsJoues++;
            labyrinthe.enelverCoupsRestants(1);
            mettreAJourStats();
        });

        HBox ligneCentrale = new HBox();
        ligneCentrale.setSpacing(10);
        ligneCentrale.setAlignment(Pos.CENTER);

        Button gaucheButton = creerBoutonControle("<", 40, 40);
        gaucheButton.setOnAction(e -> {
            directionActuelle = "gauche";
            controleur.seDeplacer("gauche");
            coupsJoues++;
            labyrinthe.enelverCoupsRestants(1);
            mettreAJourStats();
        });

        Button centreButton = new Button();
        centreButton.setPrefSize(40, 40);
        centreButton.setDisable(true);
        centreButton.setStyle("-fx-background-color: transparent;");

        Button droiteButton = creerBoutonControle(">", 40, 40);
        droiteButton.setOnAction(e -> {
            directionActuelle = "droite";
            controleur.seDeplacer("droite");
            coupsJoues++;
            labyrinthe.enelverCoupsRestants(1);
            mettreAJourStats();
        });

        ligneCentrale.getChildren().addAll(gaucheButton, centreButton, droiteButton);

        Button basButton = creerBoutonControle("v", 40, 40);
        basButton.setOnAction(e -> {
            directionActuelle = "bas";
            controleur.seDeplacer("bas");
            coupsJoues++;
            labyrinthe.enelverCoupsRestants(1);
            mettreAJourStats();
        });

        controlesContainer.getChildren().addAll(hautButton, ligneCentrale, basButton);
        return controlesContainer;
    }

    private Button creerBoutonControle(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
                "-fx-background-color: #FFD700; -fx-text-fill: #8B4513; -fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-border-radius: 20px; -fx-background-radius: 20px; -fx-border-color: #FFA500; -fx-border-width: 2px;");

        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #FFA500; -fx-text-fill: #8B4513; -fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-border-radius: 20px; -fx-background-radius: 20px; -fx-border-color: #FF8C00; -fx-border-width: 2px;"));

        bouton.setOnMouseExited(e -> bouton.setStyle(
                "-fx-background-color: #FFD700; -fx-text-fill: #8B4513; -fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-border-radius: 20px; -fx-background-radius: 20px; -fx-border-color: #FFA500; -fx-border-width: 2px;"));

        return bouton;
    }

    private void mettreAJourStats() {
        scoreLabel.setText("Score : " + score);
        coupsJouesLabel.setText("Nombres de coups joué : " + coupsJoues);
        coupsRestantsLabel.setText("Nombres de coups Restant : " + labyrinthe.getCoupsRestants());
    }

    private double getRotationPourDirection(String direction) {
        switch (direction.toLowerCase()) {
            case "haut":
            case "up":
                return 0; // Rotation vers le haut
            case "bas":
            case "down":
                return 180; // Rotation vers le bas
            case "gauche":
            case "left":
                return -90; // Rotation vers la gauche
            case "droite":
            case "right":
            default:
                return 90; // Pas de rotation (vers la droite)
        }
    }

    private Button creerBouton(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
                "-fx-background-color: #87CEEB; -fx-text-fill: #000080; -fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-border-color: #4682B4; -fx-border-width: 2px;");

        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #4682B4; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-border-color: #000080; -fx-border-width: 2px;"));

        bouton.setOnMouseExited(e -> bouton.setStyle(
                "-fx-background-color: #87CEEB; -fx-text-fill: #000080; -fx-font-size: 16px; -fx-font-weight: bold; " +
                        "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-border-color: #4682B4; -fx-border-width: 2px;"));

        return bouton;
    }

    @Override
    public void update(LabyrintheModele modele) {
        Joueur joueur = appManager.getJoueurActuel();

        if (modele.estReussi()) {
            SoundManager.getInstance().jouerEffet("victoire");

            labyrinthe.setReussi(true);
            int pointsGagnes = labyrinthe.getCoupsRestants() * 10;
            score += pointsGagnes;
            int argentGagne = pointsGagnes / 2;
            joueur.ajouterArgent(argentGagne);

            if (appManager.getModeDeJeu() instanceof ModeProgression) {
                for (Etape etape : appManager.getModeDeJeu().getEtapes()) {
                    etape.UpdateDefis();
                }

                int numeroEtapeActuelle = labyrinthe.getEtapeActuelle();

                Etape etapeActuelle = null;
                for (Etape e : appManager.getModeDeJeu().getEtapes()) {
                    if (e.getNumero() == numeroEtapeActuelle) {
                        etapeActuelle = e;
                        break;
                    }
                }

                if (etapeActuelle != null && etapeActuelle.estComplete()) {
                    joueur.updateEtapeMax(numeroEtapeActuelle + 1);
                    System.out.println("Étape " + numeroEtapeActuelle + " complétée ! Étape "
                            + (numeroEtapeActuelle + 1) + " débloquée !");
                } else if (etapeActuelle != null) {
                    int defisReussis = etapeActuelle.getNombreDefisReussis();
                    int defisTotal = etapeActuelle.getNombreTotalDefis();
                    System.out.println("Progression étape " + numeroEtapeActuelle + " : " + defisReussis + "/"
                            + defisTotal + " défis réussis");
                }

                if (!joueur.getNom().equals("invité")) {
                    labyrinthe.setCoupsJoues(coupsJoues);
                    appManager.saveGame();
                    System.out.println("progression sauvegardée - coups joués : " + coupsJoues);
                }
            }

            labyrinthe.remove(this);
            appManager.afficherReussis();
            return;
        }

        if (labyrinthe.getCoupsRestants() <= 0) {
            SoundManager.getInstance().jouerEffet("defaite");

            labyrinthe.remove(this);
            appManager.afficherSelectionMode();
            return;
        }

        System.out.println("Redessin du labyrinthe avec direction : " + directionActuelle);
        if (appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 3
                || labyrinthe.getEtapeActuelle() == 5) {
            dessinerGrilleAvecVisionReduite();
        } else if (appManager.getModeDeJeu() instanceof ModeProgression && labyrinthe.getEtapeActuelle() == 6) {
            dessinerLabyrintheCarte();
        } else {
            dessinerLabyrinthe();
        }

        mettreAJourStats();
    }

    private void dessinerLabyrintheCarte() {
        canvas.getChildren().clear();

        double size = tailleCase; // taille normale des cases

        int largeur = labyrinthe.getLargeur();
        int hauteur = labyrinthe.getHauteur();

        boolean[][] mursV = labyrinthe.getMurVerticaux();
        boolean[][] mursH = labyrinthe.getMurHorizontaux();

        Rectangle fondCarte = new Rectangle(0, 0, largeur * size, hauteur * size);
        fondCarte.setFill(Color.rgb(255, 255, 255, 0.7));
        canvas.getChildren().add(fondCarte);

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

        Line top = new Line(0, 0, largeur * size, 0);
        Line bottom = new Line(0, hauteur * size, largeur * size, hauteur * size);
        Line left = new Line(0, 0, 0, hauteur * size);
        Line right = new Line(largeur * size, 0, largeur * size, hauteur * size);
        top.setStroke(Color.BLACK);
        bottom.setStroke(Color.BLACK);
        left.setStroke(Color.BLACK);
        right.setStroke(Color.BLACK);
        canvas.getChildren().addAll(top, bottom, left, right);

        Coordonnee entree = labyrinthe.getEntree();
        try {
            Image departImage = new Image(getClass().getResourceAsStream("/images/depart.png"));
            ImageView departView = new ImageView(departImage);
            departView.setFitWidth(size);
            departView.setFitHeight(size);
            departView.setX(entree.getY() * size);
            departView.setY(entree.getX() * size);
            canvas.getChildren().add(departView);
        } catch (Exception e) {
            Circle start = new Circle(
                    entree.getY() * size + size / 2,
                    entree.getX() * size + size / 2,
                    size / 3,
                    Color.GREEN);
            canvas.getChildren().add(start);
        }

        Coordonnee sortie = labyrinthe.getSortie();
        try {
            Image arriveImage = new Image(getClass().getResourceAsStream("/images/Arrive.jpg"));
            ImageView arriveView = new ImageView(arriveImage);
            arriveView.setFitWidth(size);
            arriveView.setFitHeight(size);
            arriveView.setX(sortie.getY() * size);
            arriveView.setY(sortie.getX() * size);
            canvas.getChildren().add(arriveView);
        } catch (Exception e) {
            Circle end = new Circle(
                    sortie.getY() * size + size / 2,
                    sortie.getX() * size + size / 2,
                    size / 3,
                    Color.RED);
            canvas.getChildren().add(end);
        }

        Coordonnee posJoueur = labyrinthe.getPositionJoueur();
        int jx = posJoueur.getX();
        int jy = posJoueur.getY();

        double miniOffsetX = largeur * size + 40;
        double miniOffsetY = 40;
        double miniCase = size;

        Rectangle fondMini = new Rectangle(
                miniOffsetX - 10,
                miniOffsetY - 10,
                miniCase * 3 + 20,
                miniCase * 3 + 20);
        fondMini.setArcWidth(10);
        fondMini.setArcHeight(10);
        fondMini.setFill(Color.rgb(255, 255, 255, 0.9));
        fondMini.setStroke(Color.BLACK);
        canvas.getChildren().add(fondMini);

        Label miniTitre = new Label("Autour de vous");
        miniTitre.setLayoutX(miniOffsetX - 5);
        miniTitre.setLayoutY(miniOffsetY - 30);
        canvas.getChildren().add(miniTitre);

        int visionRayon = 1;

        for (int dy = -visionRayon; dy <= visionRayon; dy++) {
            for (int dx = -visionRayon; dx <= visionRayon; dx++) {
                int cellMazeX = jx + dy;
                int cellMazeY = jy + dx;
                int rowMini = dy + visionRayon;
                int colMini = dx + visionRayon;

                double cellX = miniOffsetX + colMini * miniCase;
                double cellY = miniOffsetY + rowMini * miniCase;

                Rectangle caseRect = new Rectangle(cellX, cellY, miniCase, miniCase);
                caseRect.setFill(Color.TRANSPARENT);
                caseRect.setStroke(Color.LIGHTGRAY);
                canvas.getChildren().add(caseRect);

                if (cellMazeX < 0 || cellMazeX >= hauteur || cellMazeY < 0 || cellMazeY >= largeur) {
                    Rectangle caseNoire = new Rectangle(cellX, cellY, miniCase, miniCase);
                    caseNoire.setFill(Color.DARKGRAY);
                    canvas.getChildren().add(caseNoire);
                    continue;

                }

                if (cellMazeY < largeur - 1 && mursV[cellMazeY][cellMazeX]) {
                    double x = cellX + miniCase;
                    Line lineV = new Line(x - 1, cellY, x - 1, cellY + miniCase);
                    lineV.setStroke(Color.BLACK);
                    canvas.getChildren().add(lineV);
                }

                if (cellMazeX < hauteur - 1 && mursH[cellMazeX][cellMazeY]) {
                    double y = cellY + miniCase;
                    Line lineH = new Line(cellX, y + 1, cellX + miniCase, y + 1);
                    lineH.setStroke(Color.BLACK);
                    canvas.getChildren().add(lineH);
                }

                if (cellMazeY == 0) {
                    Line lineV = new Line(cellX, cellY, cellX, cellY + miniCase);
                    lineV.setStroke(Color.BLACK);
                    canvas.getChildren().add(lineV);
                }
                if (cellMazeY == largeur - 1) {
                    Line lineV = new Line(cellX + miniCase, cellY, cellX + miniCase, cellY + miniCase);
                    lineV.setStroke(Color.BLACK);
                    canvas.getChildren().add(lineV);
                }
                if (cellMazeX == 0) {
                    Line lineH = new Line(cellX, cellY, cellX + miniCase, cellY);
                    lineH.setStroke(Color.BLACK);
                    canvas.getChildren().add(lineH);
                }
                if (cellMazeX == hauteur - 1) {
                    Line lineH = new Line(cellX, cellY + miniCase, cellX + miniCase, cellY + miniCase);
                    lineH.setStroke(Color.BLACK);
                    canvas.getChildren().add(lineH);
                }
            }
        }

        double joueurMiniX = miniOffsetX + visionRayon * miniCase + miniCase / 2;
        double joueurMiniY = miniOffsetY + visionRayon * miniCase + miniCase / 2;
        try {
            Image joueurImage = bobImage;
            ImageView joueurView = new ImageView(joueurImage);
            joueurView.setFitWidth(miniCase);
            joueurView.setFitHeight(miniCase);
            joueurView.setX(joueurMiniX - miniCase / 2);
            joueurView.setY(joueurMiniY - miniCase / 2);
            canvas.getChildren().add(joueurView);
        } catch (Exception e) {
            Circle joueurPoint = new Circle(joueurMiniX, joueurMiniY, miniCase / 4, Color.BLUE);
            canvas.getChildren().add(joueurPoint);
        }

        double totalWidth = miniOffsetX + miniCase * 3 + 60;
        double totalHeight = Math.max(hauteur * size, miniOffsetY + miniCase * 3 + 60);
        canvas.setPrefSize(totalWidth, totalHeight);
    }

    public Scene getScene() {
        return scene;
    }

    private void ouvrirInventaire() {
        Joueur joueur = appManager.getJoueurActuel();

        javafx.stage.Stage inventaireStage = new javafx.stage.Stage();
        inventaireStage.setTitle("Inventaire de " + joueur.getNom());

        VBox root = new VBox();
        root.setSpacing(10);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0; -fx-padding: 20px;");

        Label titre = new Label("Vos objets");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        titre.setTextFill(Color.DARKGRAY);
        root.getChildren().add(titre);

        if (joueur.getInventaire().isEmpty()) {
            root.getChildren().add(new Label("Inventaire vide."));
        } else {
            VBox articlesBox = new VBox(10);
            articlesBox.setAlignment(Pos.CENTER);

            for (int i = 0; i < joueur.getInventaire().size(); i++) {
                Article article = joueur.getInventaire().get(i);
                Button articleBtn = new Button(article.getNom() + " (" + article.getPrix() + "€)");
                articleBtn.setPrefWidth(200);
                articleBtn.setStyle(
                        "-fx-background-color: #e0e0e0; -fx-text-fill: #333333; -fx-font-size: 14px; " +
                                "-fx-border-radius: 5px; -fx-background-radius: 5px; -fx-border-color: #cccccc;");

                int index = i;
                articleBtn.setOnAction(ev -> {
                    articleBtn.setDisable(true);
                    boolean utilise = article.utilisation(joueur, labyrinthe);
                    if (utilise) {
                        joueur.getInventaire().remove(article);
                        System.out.println("Vous avez utilisé : " + article.getNom());
                        articlesBox.getChildren().remove(articleBtn);
                    } else {
                        System.out.println("Impossible d’utiliser cet article.");
                        articleBtn.setDisable(false);
                    }
                });

                articlesBox.getChildren().add(articleBtn);
            }

            root.getChildren().add(articlesBox);
        }

        Button fermerBtn = new Button("Fermer");
        fermerBtn.setOnAction(e -> inventaireStage.close());
        fermerBtn.setStyle("-fx-background-color: #d0d0d0; -fx-text-fill: #333; -fx-font-weight: bold;");
        root.getChildren().add(fermerBtn);

        Scene scene = new Scene(root, 300, 300);
        inventaireStage.setScene(scene);
        inventaireStage.show();
    }

}
