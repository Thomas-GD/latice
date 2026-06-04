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

    public static Scene create(Stage stage, Scene MenuScene) {

        Label title = new Label("RÈGLES DU JEU");
        title.setStyle("-fx-font-size: 50px; -fx-text-fill: white;");

        Label rule1 = new Label("Placer une tuile adjacente à une autre.");
        Label rule2 = new Label("Les tuiles doivent partager la couleur ou la forme.");
        Label rule3 = new Label("Plus tu connectes de tuiles, plus tu gagnes de points.");
        Label rule4 = new Label("Le joueur avec le plus de points gagne.");

        Button backButton = new Button("Retour");
        backButton.setOnAction(e -> {
        System.out.println(MenuScene);
        stage.setScene(MenuScene);});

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