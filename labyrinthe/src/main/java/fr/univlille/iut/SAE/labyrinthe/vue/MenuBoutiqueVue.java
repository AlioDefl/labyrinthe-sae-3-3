package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Article;
import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import fr.univlille.iut.SAE.labyrinthe.modele.PotionVitesse;
import fr.univlille.iut.SAE.labyrinthe.modele.Marteau;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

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
        articlesDispo.add(new Marteau()); // ✅ Nouveau produit ajouté ici

        VBox root = new VBox();
        root.setSpacing(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));
        root.setStyle("-fx-background-color: #f8f8f8;");

        Label titre = new Label("Boutique");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        titre.setTextFill(Color.DARKBLUE);

        Label argentLabel = new Label("Argent du joueur : " + joueur.getArgent() + " pièces");
        argentLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        argentLabel.setTextFill(Color.DARKGRAY);

        VBox articlesBox = new VBox();
        articlesBox.setSpacing(20);
        articlesBox.setAlignment(Pos.CENTER);

        for (Article article : articlesDispo) {
            HBox ligne = new HBox();
            ligne.setSpacing(25);
            ligne.setAlignment(Pos.CENTER);
            ligne.setStyle("-fx-background-color: #eaeaea; -fx-padding: 10; -fx-border-radius: 8; -fx-background-radius: 8;");

            Label nom = new Label(article.getNom() + " - " + article.getPrix() + " pièces");
            nom.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
            nom.setTextFill(Color.DARKSLATEGRAY);

            Button acheter = new Button("Acheter");
            acheter.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            acheter.setStyle(
                    "-fx-background-color: #d0d0ff; " +
                            "-fx-text-fill: #222; " +
                            "-fx-border-color: #888; " +
                            "-fx-border-radius: 6; " +
                            "-fx-background-radius: 6;"
            );

            acheter.setOnMouseEntered(e -> acheter.setStyle(
                    "-fx-background-color: #b0b0ff; " +
                            "-fx-text-fill: #000; " +
                            "-fx-border-color: #666; " +
                            "-fx-border-radius: 6; " +
                            "-fx-background-radius: 6;"
            ));
            acheter.setOnMouseExited(e -> acheter.setStyle(
                    "-fx-background-color: #d0d0ff; " +
                            "-fx-text-fill: #222; " +
                            "-fx-border-color: #888; " +
                            "-fx-border-radius: 6; " +
                            "-fx-background-radius: 6;"
            ));

            acheter.setOnAction(e -> {
                boolean succes = joueur.acheterArticle(article);
                if (succes) {
                    argentLabel.setText("Argent du joueur : " + joueur.getArgent() + " pièces");
                    System.out.println("✅ Achat réussi : " + article.getNom());
                } else {
                    System.out.println("❌ Pas assez d’argent pour acheter " + article.getNom());
                }
            });

            ligne.getChildren().addAll(nom, acheter);
            articlesBox.getChildren().add(ligne);
        }

        Button retourButton = new Button("Retour");
        retourButton.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        retourButton.setStyle(
                "-fx-background-color: #e0e0e0; " +
                        "-fx-text-fill: #333; " +
                        "-fx-border-color: #bbb; " +
                        "-fx-border-radius: 6; " +
                        "-fx-background-radius: 6;"
        );
        retourButton.setOnMouseEntered(e -> retourButton.setStyle(
                "-fx-background-color: #d0d0d0; " +
                        "-fx-text-fill: #111; " +
                        "-fx-border-color: #999; " +
                        "-fx-border-radius: 6; " +
                        "-fx-background-radius: 6;"
        ));
        retourButton.setOnMouseExited(e -> retourButton.setStyle(
                "-fx-background-color: #e0e0e0; " +
                        "-fx-text-fill: #333; " +
                        "-fx-border-color: #bbb; " +
                        "-fx-border-radius: 6; " +
                        "-fx-background-radius: 6;"
        ));
        retourButton.setOnAction(e -> appManager.afficherSelectionMode());

        root.getChildren().addAll(titre, argentLabel, articlesBox, retourButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    public Scene getScene() {
        return scene;
    }
}
