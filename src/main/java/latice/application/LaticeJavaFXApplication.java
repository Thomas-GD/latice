package latice.application;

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

public class LaticeJavaFXApplication extends Application {

    @Override
    public void start(Stage primaryStage) {
    	
    	List<Player> players = new ArrayList<Player>();
		players.addAll(Arrays.asList(new Player("Bébert"), new Player("Dédé")));
		
        StandardPool standardPool = new StandardPool();
        
        standardPool.separateInEquitablePool(players);
        
        for(Player player : players) {
        	System.out.println("pool " + player.getPool());
        	player.drawRack();
        	System.out.println("rack " + player.getRack());
        	System.out.println("pool " + player.getPool());
        	System.out.println("pool " + player.getPoolSize()); 
        }
        Board board = new Board();
        
        Referee referee = new Referee(players, board);
        
        View guiView = new View(referee, primaryStage);
        guiView.displayBoard(board);
        guiView.displayRack(referee.getCurrentPlayer());
        guiView.displayCurrentPlayer(referee.getCurrentPlayer());

        Scene scene = new Scene(guiView.getRootLayout(), 750, 800);
        primaryStage.setTitle("Latice");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
//Commit de merge
