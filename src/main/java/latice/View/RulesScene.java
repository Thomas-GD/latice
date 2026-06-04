package latice.View;

import javafx.scene.control.Button;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RulesScene {

    public static Scene create(Stage stage, Scene view) {

        Label title = new Label("RÈGLES DU JEU");
        title.setStyle("-fx-font-size: 50px; -fx-text-fill: white;");

        Label rule1 = new Label("Placer une tuile adjacente à une autre.");
        rule1.setStyle("-fx-font-size: 50px; -fx-text-fill: white;");
        Label rule2 = new Label("Les tuiles doivent partager la couleur ou la forme.");
        rule2.setStyle("-fx-font-size: 50px; -fx-text-fill: white;");
        Label rule3 = new Label("Plus tu connectes de tuiles, plus tu gagnes de points.");
        rule3.setStyle("-fx-font-size: 50px; -fx-text-fill: white;");
        Label rule4 = new Label("Le joueur avec le plus de points gagne.");
        rule4.setStyle("-fx-font-size: px; -fx-text-fill: white;");

        Button backButton = new Button("Retour");
        backButton.setStyle(
                "-fx-background-color: #e67e22; -fx-text-fill: black; " +
                "-fx-font-size: 14px; -fx-font-weight: bold; " +
                "-fx-background-radius: 8; -fx-padding: 8 20 8 20;"
            );
        backButton.setOnAction(e -> {
        System.out.println(view);
        stage.setScene(view);});

        VBox layout = new VBox(15, title, rule1, rule2, rule3, rule4, backButton);
        layout.setAlignment(Pos.CENTER);
        
        StackPane root = new StackPane(layout);
        
        Image bgImage = new Image("file:C:\\Users\\thoma\\Pictures\\Background.png");

        BackgroundImage bg = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, true)
        );

        root.setBackground(new Background(bg));
        
        return new Scene(root, 800, 600);
    }
}