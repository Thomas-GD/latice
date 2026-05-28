package latice.application;

import latice.Model.Board;
import latice.Model.Pool;
import latice.Model.Rack;

public class LaticeApplicationConsole {

	public static void main(String[] args) {
<<<<<<< HEAD
		System.out.println("--------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu latice ! --");
		System.out.println("-- Développé par Thomas                         --");
		System.out.println("-- Et par Nathan                                --");
		System.out.println("-- Et par Trystan                               --");
		System.out.println("-- Et par Mathis                                --");
		System.out.println("--------------------------------------------------");
		
		Pool pool = new Pool();
		System.out.println(pool.getSize());
		pool.separateInTwoPool();
		System.out.println(pool.getSize());
		Rack rackPlayerOne = new Rack();
		Rack rackPlayerTwo = new Rack();
		
		pool.drawInitialRacks(rackPlayerOne, rackPlayerTwo);
		System.out.println("Rack1 = " + rackPlayerOne.getRack());
		System.out.println("Rack2 = " + rackPlayerTwo.getRack());
=======
System.out.println("--------------------------------------------------");
System.out.println("-- Bienvenue dans notre magnifique jeu latice ! --");
System.out.println("-- Développé par Thomas                         --");
System.out.println("-- Et par Nathan                                --");
System.out.println("-- Et par Trystan                               --");
System.out.println("-- Et par Mathis                                --");
System.out.println("--------------------------------------------------");
/*
Pool pool = new Pool();
System.out.println(pool.getSize());
pool.separateInTwoPool();
System.out.println(pool.getSize());
Rack rackPlayerOne = new Rack();
Rack rackPlayerTwo = new Rack();

pool.drawInitialRacks(rackPlayerOne, rackPlayerTwo);
System.out.println("Rack1 = " + rackPlayerOne.getRack());
System.out.println("Rack2 = " + rackPlayerTwo.getRack());
*/
Board board = new Board();
board.displayInConsole();
>>>>>>> refs/heads/ReworkPool
	}
}

