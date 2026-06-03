package latice.View;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import latice.Model.Board;
import latice.Model.Player;
import latice.Model.Referee;
import latice.Model.StandardPool;
import latice.View.View;

public class Test extends Application {

	@Override
	public void start(Stage primaryStage) {

	    Scene[] menuScene = new Scene[1];
	    Scene[] rulesScene = new Scene[1];

	    //rulesScene[0] = RulesScene.create(primaryStage, null);
	    menuScene[0] = MenuScene.create(primaryStage, null, rulesScene[0]);
	    //rulesScene[0] = RulesScene.create(primaryStage, menuScene[0]);

	    primaryStage.setTitle("Latice");
	    primaryStage.setScene(menuScene[0]);
	    primaryStage.show();
	}

    public static void main(String[] args) {
        launch(args);
    }
}