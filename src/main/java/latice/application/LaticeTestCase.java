package latice.application;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import latice.Model.Player;
import latice.Model.Pool;
import latice.Model.Rack;
import latice.Model.StandardPool;

public class LaticeTestCase {

	public static void main(String[] args) {
		System.out.println("=== DÉBUT DES TESTS UNITAIRES ===");

		List<Player> players = new ArrayList<Player>();
		players.addAll(Arrays.asList(new Player("Bebert"), new Player("dédé")));
		
        StandardPool standardPool = new StandardPool();
        
        standardPool.separateInEquitablePool(players);
        
        for(Player player : players) {
        	System.out.println("pool " + player.getPool());
        	player.drawRack();
        	System.out.println("rack " + player.getRack());
        	System.out.println("pool " + player.getPool());
        	System.out.println("pool " + player.getPoolSize());
        }
        
        
    }
}


