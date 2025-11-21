package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

/**
 * Crée la vue de la boutique et initialise tous les composants UI associés.
 *
 * Cette construction :
 * - récupère le joueur courant via l'AppManager fourni,
 * - prépare la liste d'articles disponibles (PotionVitesse, Marteau, Teleporteur),
 * - construit la hiérarchie JavaFX (VBox racine, titres, étiquette de l'argent, liste d'articles,
 *   boutons d'achat et bouton de retour),
 * - charge une image d'arrière-plan si elle est disponible (sinon applique une couleur de fond par défaut),
 * - configure les styles et effets visuels des éléments (polices, couleurs, bordures, comportements au survol),
 * - attache les handlers des actions : achat d'un article (met à jour l'étiquette d'argent du joueur et affiche
 *   des messages dans la console) et retour (sauvegarde via AppManager.saveGame() et navigation vers la sélection
 *   de mode via AppManager.afficherSelectionMode()).
 *
 * Effets de bord :
 * - Enregistre des handlers d'événements qui interagissent avec l'AppManager et le Joueur (achat, sauvegarde, navigation).
 * - Peut écrire des traces d'erreur dans la console si le chargement de l'image d'arrière-plan échoue.
 *
 * Remarques :
 * - La taille de la scène est initialisée à partir des dimensions fournies par l'AppManager.
 *
 * @param appManager le gestionnaire d'application utilisé pour accéder au joueur courant, aux dimensions de fenêtre,
 *                   et pour gérer la navigation/sauvegarde. Doit être non null.
 */
 
/**
 * Retourne la Scene JavaFX représentant la vue de la boutique.
 *
 * @return la Scene initialisée par le constructeur et contenant l'interface de la boutique.
 */
public class MenuBoutiqueVue {
    private final Scene scene;
    private final AppManager appManager;
    private final Joueur joueur;
    private final List<Article> articlesDispo;

    public MenuBoutiqueVue(AppManager appManager) {
        this.appManager = appManager;
        this.joueur = appManager.getJoueurActuel();

        // Liste des articles disponibles dans la boutique
        articlesDispo = new ArrayList<>();
        articlesDispo.add(new PotionVitesse());
        articlesDispo.add(new Marteau());
        articlesDispo.add(new Teleporteur());

        VBox root = new VBox();
        root.setSpacing(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        
        // Charger l'image d'arrière-plan
        try {
            Image bgImage = new Image(getClass().getResourceAsStream("/images/arriere-plan1.jpg"));
            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);
            BackgroundImage backgroundImage = new BackgroundImage(bgImage, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
            root.setBackground(new Background(backgroundImage));
        } catch (Exception e) {
            root.setStyle("-fx-background-color: #87CEEB;");
            e.printStackTrace();
        }

        Label titre = new Label("Boutique");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 40));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick

        Label argentLabel = new Label("Argent du joueur : " + joueur.getArgent() + " pièces");
        argentLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        argentLabel.setTextFill(Color.web("#8B4513")); // Marron

        VBox articlesBox = new VBox();
        articlesBox.setSpacing(20);
        articlesBox.setAlignment(Pos.CENTER);

        for (Article article : articlesDispo) {
            HBox ligne = new HBox();
            ligne.setSpacing(25);
            ligne.setAlignment(Pos.CENTER);
            ligne.setStyle("-fx-background-color: rgba(255, 255, 255, 0.7); -fx-padding: 15; -fx-border-radius: 10; -fx-background-radius: 10; -fx-border-color: #FFA500; -fx-border-width: 2px;");

            Label nom = new Label(article.getNom() + " - " + article.getPrix() + " pièces");
            nom.setFont(Font.font("Arial", FontWeight.BOLD, 16));
            nom.setTextFill(Color.web("#8B4513")); // Marron

            Button acheter = new Button("Acheter");
            acheter.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            acheter.setStyle(
                    "-fx-background-color: #FFD700; " +
                            "-fx-text-fill: #8B4513; " +
                            "-fx-border-color: #FFA500; " +
                            "-fx-border-radius: 8px; " +
                            "-fx-background-radius: 8px; " +
                            "-fx-border-width: 2px;"
            );

            acheter.setOnMouseEntered(e -> acheter.setStyle(
                    "-fx-background-color: #FFA500; " +
                            "-fx-text-fill: #8B4513; " +
                            "-fx-border-color: #FF8C00; " +
                            "-fx-border-radius: 8px; " +
                            "-fx-background-radius: 8px; " +
                            "-fx-border-width: 2px;"
            ));
            acheter.setOnMouseExited(e -> acheter.setStyle(
                    "-fx-background-color: #FFD700; " +
                            "-fx-text-fill: #8B4513; " +
                            "-fx-border-color: #FFA500; " +
                            "-fx-border-radius: 8px; " +
                            "-fx-background-radius: 8px; " +
                            "-fx-border-width: 2px;"
            ));

            acheter.setOnAction(e -> {
                boolean succes = joueur.acheterArticle(article);
                if (succes) {
                    argentLabel.setText("Argent du joueur : " + joueur.getArgent() + " pièces");
                    System.out.println("Achat réussi : " + article.getNom());
                } else {
                    System.out.println("Pas assez d’argent pour acheter " + article.getNom());
                }
            });

            ligne.getChildren().addAll(nom, acheter);
            articlesBox.getChildren().add(ligne);
        }

        Button retourButton = new Button("Retour");
        retourButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        retourButton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-width: 2px;"
        );
        retourButton.setOnMouseEntered(e -> retourButton.setStyle(
                "-fx-background-color: #FFA500; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-border-color: #FF8C00; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-width: 2px;"
        ));
        retourButton.setOnMouseExited(e -> retourButton.setStyle(
                "-fx-background-color: #FFD700; " +
                        "-fx-text-fill: #8B4513; " +
                        "-fx-border-color: #FFA500; " +
                        "-fx-border-radius: 10px; " +
                        "-fx-background-radius: 10px; " +
                        "-fx-border-width: 2px;"
        ));
        retourButton.setOnAction(e -> {
            appManager.saveGame(); // permet de sauvegarder l'inventaire du joueur
            appManager.afficherSelectionMode();
        });

        root.getChildren().addAll(titre, argentLabel, articlesBox, retourButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    public Scene getScene() {
        return scene;
    }
}
