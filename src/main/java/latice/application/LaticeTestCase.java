package latice.application;

import latice.Model.Pool;
import latice.Model.Rack;

public class LaticeTestCase {

	public static void main(String[] args) {
		System.out.println("=== DÉBUT DES TESTS UNITAIRES ===");

        Pool pool = new Pool();
        System.out.println("Taille initiale de la pioche : " + pool.getSize()); 

        pool.separateInTwoPool();
        System.out.println("Après séparation :");
        System.out.println("- Pool 1 : " + pool.getSize());
        System.out.println("- Pool 2 : " + pool.getSizeTwo());

        Rack rack1 = new Rack();
        Rack rack2 = new Rack();
        pool.drawInitialRacks(rack1, rack2);

        System.out.println("\n=== VÉRIFICATION DES RACKS ===");
        System.out.println("Rack Joueur 1 : " + rack1.getRack());
        System.out.println("Rack Joueur 2 : " + rack2.getRack());
        System.out.println("Taille rack Joueur 1 : " + rack1.getSize());
        System.out.println("Taille rack Joueur 2 : " + rack2.getSize());

    }
}


