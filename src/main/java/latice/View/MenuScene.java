package latice.View;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundSize;
import javafx.stage.Stage;

public class MenuScene {

    public static Scene create(Stage stage, Scene View, Scene rulesScene) {

        Label title = new Label("LATICE");
        title.setStyle("-fx-font-size: 50px; -fx-text-fill: white;");

        Button playButton = new Button("Jouer");
        Button rulesButton = new Button("Règles");
        Button quitButton = new Button("Quitter");

        playButton.setOnAction(e -> stage.setScene(View));
        rulesButton.setOnAction(e -> stage.setScene(rulesScene));
        quitButton.setOnAction(e -> stage.close());

        VBox layout = new VBox(20, title, playButton, rulesButton, quitButton);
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