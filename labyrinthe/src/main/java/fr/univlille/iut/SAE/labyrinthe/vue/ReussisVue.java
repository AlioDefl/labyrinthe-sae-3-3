package fr.univlille.iut.SAE.labyrinthe.vue;

import fr.univlille.iut.SAE.labyrinthe.modele.ModeLibre;
import fr.univlille.iut.SAE.labyrinthe.modele.SoundManager;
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

public class ReussisVue {
    
    private Scene scene;

    
    private AppManager appManager;

    
    public ReussisVue(AppManager appManager) {
        this.appManager = appManager;
        creerInterface();
    }

    
    private void creerInterface() {
        StackPane root = new StackPane();
        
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

        VBox container = new VBox(30);
        container.setAlignment(Pos.CENTER);
        container.setPadding(new Insets(50));

        Label titre = new Label("Félicitations ! Vous avez réussi le labyrinthe dans un mode " + appManager.getModeDeJeu().getClass().getSimpleName());
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titre.setTextFill(Color.web("#FF1493")); // Rose Patrick

        Button revenir;
        if(appManager.getModeDeJeu() instanceof ModeLibre) {
            revenir = new Button("Revenir au menu principal");
            revenir.setOnAction(e -> {appManager.afficherMenuPrincipalConnecte();});
        } else {
            revenir = new Button("Revenir au menu du mode progression");
            revenir.setOnAction(e -> {
                EtapeVue etapeVue = new EtapeVue(appManager);
                appManager.changerScene(etapeVue.getScene());
            });
        }

        // Style du bouton Bob l'Éponge
        revenir.setPrefSize(300, 50);
        revenir.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        revenir.setStyle(
                "-fx-background-color: #FFD700; " +
                "-fx-text-fill: #8B4513; " +
                "-fx-border-color: #FFA500; " +
                "-fx-border-radius: 10px; " +
                "-fx-background-radius: 10px; " +
                "-fx-border-width: 3px;"
        );
        
        revenir.setOnMouseEntered(e -> revenir.setStyle(
                "-fx-background-color: #FFA500; " +
                "-fx-text-fill: #8B4513; " +
                "-fx-border-color: #FF8C00; " +
                "-fx-border-radius: 10px; " +
                "-fx-background-radius: 10px; " +
                "-fx-border-width: 3px;"
        ));
        
        revenir.setOnMouseExited(e -> revenir.setStyle(
                "-fx-background-color: #FFD700; " +
                "-fx-text-fill: #8B4513; " +
                "-fx-border-color: #FFA500; " +
                "-fx-border-radius: 10px; " +
                "-fx-background-radius: 10px; " +
                "-fx-border-width: 3px;"
        ));

        container.getChildren().addAll(titre, revenir);

        root.getChildren().add(container);

        scene = new Scene(root, 800, 600);
    }

    
    public Scene getScene() {
        return scene;
    }
}
