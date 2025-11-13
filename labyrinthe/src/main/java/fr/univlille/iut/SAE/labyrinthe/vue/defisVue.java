package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Defi;
import fr.univlille.iut.SAE.labyrinthe.modele.Difficulte;
import fr.univlille.iut.SAE.labyrinthe.modele.LabyrintheModele;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

/**
 * Vue affichant la liste des défis pour une étape donnée.
 * <p>
 * Chaque défi est représenté par un bouton indiquant son nom et son état de réussite.
 * L'utilisateur peut sélectionner un défi pour commencer à jouer.
 * </p>
 */
public class defisVue {
    private Scene scene; // scène principale de la vue
    AppManager appManager; // référence au gestionnaire principal de l'application
    int etape; // numéro de l'étape sélectionnée

    /**
     * Constructeur de la vue.
     *
     * @param appManager référence au gestionnaire principal
     * @param etape numéro de l'étape pour laquelle afficher les défis
     */
    public defisVue(AppManager appManager, int etape) {
        this.appManager = appManager;
        this.etape = etape;
        creerInterface();
    }

    /**
     * Crée l'interface graphique de la vue avec les boutons des défis.
     */
    public void creerInterface() {
        // Vérifier que le mode de jeu est bien défini
        if (appManager.getModeDeJeu() == null) {
            System.err.println("Erreur : Le mode de jeu n'est pas défini !");
            return;
        }
        
        // récupération de la liste des défis pour l'étape
        List<Defi> defis = appManager.getModeDeJeu().getEtape(etape).getDefis();
        
        if (defis == null || defis.isEmpty()) {
            System.err.println("Erreur : Aucun défi trouvé pour l'étape " + etape);
            return;
        }

        // conteneur principal vertical
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        
        // Charger l'image d'arrière-plan
        try {
            Image bgImage = new Image(getClass().getResourceAsStream("/images/arriere-plan1.jpg"));
            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);
            BackgroundImage backgroundImage = new BackgroundImage(bgImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
            root.setBackground(new Background(backgroundImage));
        } catch (Exception e) {
            // Si l'image ne charge pas, utiliser une couleur de fond marine
            root.setStyle("-fx-background-color: #87CEEB;");
            e.printStackTrace();
        }

        // affichage du nom du joueur actuel
        Label joueurLabel = new Label("Joueur : " + appManager.getJoueurActuel().getNom());
        joueurLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        joueurLabel.setTextFill(Color.web("#8B4513")); // Marron
        root.getChildren().addAll(joueurLabel);

        // titre de la vue
        Label titre = new Label("Choisissez un défi");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick
        root.getChildren().add(titre);

        // création des boutons pour les trois défis
        for (int i = 0; i < defis.size(); i++) {
            final Defi defi = defis.get(i); // Variable finale pour la lambda
            String texteBouton = defi.getNomDifficulte() + " - " + (defi.estReussi().equals("Réussi") ? "✓" : "✗");
            Button defiButton = creerBoutonDefi(texteBouton, 250, 60);
            
            // lance le labyrinthe du défi sélectionné
            defiButton.setOnAction(e -> {
                try {
                    LabyrintheModele labyrinthe = defi.getLabyrinthe();
                    if (labyrinthe != null) {
                        // Réinitialiser la position du joueur à l'entrée
                        labyrinthe.setPositionJoueur(labyrinthe.getEntree());
                        labyrinthe.setReussi(false);
                        
                        // Réinitialiser les coups restants si nécessaire
                        if (labyrinthe.getCoupsRestants() <= 0) {
                            labyrinthe.setCoupsRestants(labyrinthe.getLargeur() * labyrinthe.getHauteur() / 2);
                        }
                        
                        // Réinitialiser les observateurs du labyrinthe
                        labyrinthe.reinitialiserObservateurs();
                        
                        System.out.println("Lancement du défi : " + defi.getNomDifficulte());
                        System.out.println("Labyrinthe : " + labyrinthe.getLargeur() + "x" + labyrinthe.getHauteur());
                        System.out.println("Étape : " + labyrinthe.getEtapeActuelle());
                        
                        appManager.afficherJeu(labyrinthe);
                    } else {
                        System.err.println("Erreur : Le labyrinthe du défi est null !");
                    }
                } catch (Exception ex) {
                    System.err.println("Erreur lors du lancement du défi : " + ex.getMessage());
                    ex.printStackTrace();
                }
            });
            root.getChildren().add(defiButton);
        }

        // bouton pour revenir au menu précédent
        Button backButton = creerBoutonDefi("Retour au menu précédent", 250, 50);
        backButton.setOnAction(e -> {
            retourAuMenuPrecedent();
        });
        root.getChildren().add(backButton);

        // création de la scène avec les dimensions de l'application
        scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    /**
     * Crée un bouton stylisé Bob l'Éponge.
     */
    private Button creerBoutonDefi(String texte, double largeur, double hauteur) {
        Button bouton = new Button(texte);
        bouton.setPrefSize(largeur, hauteur);
        bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 3px;"
        );

        bouton.setOnMouseEntered(e -> bouton.setStyle(
                "-fx-background-color: #FFA500; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FF8C00; " +
                        "-fx-border-width: 3px;"
        ));

        bouton.setOnMouseExited(e -> bouton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-font-size: 16px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-width: 3px;"
        ));

        return bouton;
    }

    /**
     * Retourne au menu précédent (sélection des étapes)
     */
    public void retourAuMenuPrecedent() {
        EtapeVue etapeVue = new EtapeVue(appManager);
        appManager.changerScene(etapeVue.getScene());
    }

    public Scene getScene() {
        return scene;
    }
}
