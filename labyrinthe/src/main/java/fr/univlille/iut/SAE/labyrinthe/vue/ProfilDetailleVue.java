package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Article;
import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class ProfilDetailleVue {
    private Scene scene;
    private AppManager appManager;
    private Joueur joueur;

    public ProfilDetailleVue(AppManager appManager, Joueur joueur) {
        this.appManager = appManager;
        this.joueur = joueur;
        creerInterface();
    }

    private void creerInterface() {
        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f0f0f0;");

        // titre avec le nom du joueur
        Label titre = new Label(joueur.getNom());
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        titre.setTextFill(Color.DARKGRAY);

        // statistiques du joueur
        VBox statsContainer = new VBox();
        statsContainer.setSpacing(10);
        statsContainer.setAlignment(Pos.CENTER);

        Label scoreLabel = new Label("Score total : " + joueur.getScore());
        scoreLabel.setFont(Font.font("Arial", 16));
        scoreLabel.setTextFill(Color.DARKGRAY);

        Label niveauxLabel = new Label("Nombre de niveaux terminés : " + joueur.getEtapeMax());
        niveauxLabel.setFont(Font.font("Arial", 16));
        niveauxLabel.setTextFill(Color.DARKGRAY);

        String difficulteMax = determinerDifficulteMax(joueur.getEtapeMax());
        Label difficulteLabel = new Label("Difficulté maximale atteinte : " + difficulteMax);
        difficulteLabel.setFont(Font.font("Arial", 16));
        difficulteLabel.setTextFill(Color.DARKGRAY);

        statsContainer.getChildren().addAll(scoreLabel, niveauxLabel, difficulteLabel);

        // argent et inventaire
        VBox argentInventaireContainer = new VBox();
        argentInventaireContainer.setSpacing(10);
        argentInventaireContainer.setAlignment(Pos.CENTER);

        Label argentLabel = new Label("Argent : " + joueur.getArgent() + " pièces");
        argentLabel.setFont(Font.font("Arial", 16));
        argentLabel.setTextFill(Color.DARKGRAY);

        VBox articlesContainer = new VBox();
        articlesContainer.setAlignment(Pos.CENTER);
        articlesContainer.setSpacing(5);

        if (joueur.getInventaire().isEmpty()) {
            Label inventaireVide = new Label("Inventaire : Vide");
            inventaireVide.setFont(Font.font("Arial", 16));
            inventaireVide.setTextFill(Color.DARKGRAY);
            articlesContainer.getChildren().add(inventaireVide);
        } else {
            Label inventaireLabel = new Label("Inventaire :");
            inventaireLabel.setFont(Font.font("Arial", 16));
            inventaireLabel.setTextFill(Color.DARKGRAY);
            articlesContainer.getChildren().add(inventaireLabel);

            for (Article article : joueur.getInventaire()) {
                Label articleLabel = new Label("- " + article.getNom() + " (Prix : " + article.getPrix() + ")");
                articleLabel.setFont(Font.font("Arial", 16));
                articleLabel.setTextFill(Color.DARKGRAY);
                articlesContainer.getChildren().add(articleLabel);
            }
        }

        argentInventaireContainer.getChildren().addAll(argentLabel, articlesContainer);

        // bouton retour
        Button retourButton = creerBouton("Retour", 150, 40);
        retourButton.setOnAction(e -> appManager.afficherMenuPrincipalConnecte());

        root.getChildren().addAll(titre, statsContainer, argentInventaireContainer, retourButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    private String determinerDifficulteMax(int etapeMax) {
        if (etapeMax == 0) {
            return "Aucune";
        } else if (etapeMax <= 2) {
            return "Facile";
        } else if (etapeMax <= 4) {
            return "Moyen";
        } else {
            return "Difficile";
        }
    }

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

        bouton.setOnMouseEntered(e ->
                bouton.setStyle(
                        "-fx-background-color: #d0d0d0; " +
                                "-fx-text-fill: #333333; " +
                                "-fx-font-size: 16px; " +
                                "-fx-font-weight: bold; " +
                                "-fx-border-radius: 5px; " +
                                "-fx-background-radius: 5px; " +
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
                                "-fx-border-radius: 5px; " +
                                "-fx-background-radius: 5px; " +
                                "-fx-border-color: #cccccc; " +
                                "-fx-border-width: 1px;"
                )
        );

        return bouton;
    }

    public Scene getScene() {
        return scene;
    }
}
