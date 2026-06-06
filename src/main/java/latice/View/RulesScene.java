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
        Label rule1 = new Label("Le jeu est compose de 72 tuiles avec 36 combinaisons de forme et couleur\n"
        		+ "Il y a une pioche par joueur contenant un nombre équitable de tuiles");
        rule1.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        Label rule2 = new Label("Le jeu débute en posant une tuile sur la case Lune");
        rule2.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        Label rule3 = new Label(" Pour poser une tuile, il faut obligatoirement avoir la \nforme ou la couleur en commun avec les tuiles adjacentes.");
        rule3.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        Label rule4 = new Label(" Poser une tuile sur les cases soleil donne 2 points supplementaires");
        rule4.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        Label rule5 = new Label(" En fonction du nombre de tuile adjacente le nombre de points varie \n"
        		+ "	• 0 point pour 1 tuile adjacentes \n"
        		+ "	• 1 point pour 2 tuiles adjacentes \n"
        		+ "	• 2 points pour 3 tuiles adjacentes (Trefoil)\n"
        		+ "	• 4 points pour 4 tuiles adjacentes (Latice)");
        rule5.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        Label rule6 = new Label(" Vous avez la possibilité de passer votre tour mais il sera pris en compte ");
        rule6.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        Label rule7 = new Label(" La partie se finit une fois que les 10 cycles sont passés ou\n"
        		+ " lorsque la pioche et le rack d'un joueur est vide");
        rule7.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        Label rule8 = new Label(" Le vainqueur est le joueur ayant posé le plus de tuiles\n"
        		+ " ou ayant le plus de points en fin de partie");
        rule8.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        
        Button backButton = new Button("Retour");
        backButton.setStyle(
                "-fx-background-color: #e67e22; -fx-text-fill: black; " +
                "-fx-font-size: 14px; -fx-font-weight: bold; " +
                "-fx-background-radius: 8; -fx-padding: 8 20 8 20;"
            );
        backButton.setOnAction(e -> {
        System.out.println(view);
        stage.setScene(view);});

        VBox layout = new VBox(15, title, rule1, rule2, rule3, rule4,rule5,rule6,rule7,rule8, backButton);
        layout.setAlignment(Pos.CENTER);
        
        StackPane root = new StackPane(layout);
        
        //Image bgImage = new Image("file:C:\\Users\\thoma\\Pictures\\Background.png");
        Image bgImage = new Image(RulesScene.class.getResourceAsStream("/images/Background.png"));

        BackgroundImage bg = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, true)
        );

        root.setBackground(new Background(bg));
        stage.setFullScreen(true);
        
        return new Scene(root, 1920, 1080);
    }
}