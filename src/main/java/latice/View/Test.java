package latice.View;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import latice.Model.Board;
import latice.Model.Player;
import latice.Model.Referee;
import latice.Model.StandardPool;
import latice.View.View;

public class Test extends Application {

	@Override
	public void start(Stage primaryStage) {

	    Scene menuScene;
	    Scene rulesScene;

	    menuScene = MenuScene.create(primaryStage, null, null);

	    rulesScene = RulesScene.create(primaryStage, menuScene);

	    menuScene = MenuScene.create(primaryStage, null, rulesScene);

	    primaryStage.setScene(menuScene);
	    primaryStage.show();
	}
    public static void main(String[] args) {
        launch(args);
    }
}