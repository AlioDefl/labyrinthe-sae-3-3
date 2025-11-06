package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.Article;
import fr.univlille.iut.SAE.labyrinthe.modele.Joueur;
import fr.univlille.iut.SAE.labyrinthe.modele.PotionVitesse;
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

        // Liste d'articles disponibles
        articlesDispo = new ArrayList<>();
        articlesDispo.add(new PotionVitesse());
        // Tu pourras en ajouter d’autres ici : articlesDispo.add(new PotionVie()); etc.

        VBox root = new VBox();
        root.setSpacing(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #f8f8f8;");

        Label titre = new Label("Boutique");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        titre.setTextFill(Color.DARKBLUE);

        Label argentLabel = new Label("Argent du joueur : " + joueur.getArgent() + " pièces");
        argentLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        VBox articlesBox = new VBox();
        articlesBox.setSpacing(15);
        articlesBox.setAlignment(Pos.CENTER);

        for (Article article : articlesDispo) {
            HBox ligne = new HBox();
            ligne.setSpacing(20);
            ligne.setAlignment(Pos.CENTER);

            Label nom = new Label(article.getNom() + " - " + article.getPrix() + " pièces");
            nom.setFont(Font.font("Arial", 14));

            Button acheter = new Button("Acheter");
            acheter.setOnAction(e -> {
                boolean succes = joueur.acheterArticle(article);
                if (succes) {
                    argentLabel.setText("Argent du joueur : " + joueur.getArgent() + " pièces");
                    System.out.println("Achat réussi de " + article.getNom());
                } else {
                    System.out.println("Pas assez d’argent !");
                }
            });

            ligne.getChildren().addAll(nom, acheter);
            articlesBox.getChildren().add(ligne);
        }

        Button retourButton = new Button("Retour");
        retourButton.setOnAction(e -> appManager.afficherSelectionMode());

        root.getChildren().addAll(titre, argentLabel, articlesBox, retourButton);

        this.scene = new Scene(root, appManager.getWindowWidth(), appManager.getWindowHeight());
    }

    public Scene getScene() {
        return scene;
    }
}
