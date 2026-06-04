package latice.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StandardPoolTest {

    private StandardPool standardPool;

    @BeforeEach
    void setUp() {
        standardPool = new StandardPool();
    }

    @Test
    void test_Constructor_Initializes_Correct_Amount_Of_Tiles() {
        int expectedSize = 6 * 6 * 2;
        assertEquals(expectedSize, standardPool.getSize(), "Le pool initial doit contenir 72 tuiles.");
        assertFalse(standardPool.isEmpty(), "Le pool ne doit pas être vide après l'initialisation.");
    }

    @Test
    void test_Is_Empty() {
        assertFalse(standardPool.isEmpty());
        standardPool.removeRange(standardPool.getSize());
        
        assertTrue(standardPool.isEmpty(), "Le pool devrait être vide après avoir retiré toutes les tuiles.");
    }

    @Test
    void test_Remove_Range() {
        int initialSize = standardPool.getSize();
        int amountToRemove = 5;

        List<Tile> removedTiles = standardPool.removeRange(amountToRemove);
        assertEquals(amountToRemove, removedTiles.size(), "Le nombre de tuiles retirées doit être égal à l'index spécifié.");
        assertEquals(initialSize - amountToRemove, standardPool.getSize(), "La taille du pool doit être diminuée du nombre de tuiles retirées.");
    }

    @Test
    void test_Separate_In_Equitable_Pool() {
        Player player1 = new Player("Joueur 1");
        Player player2 = new Player("Joueur 2");
        List<Player> players = Arrays.asList(player1, player2);

        int initialPoolSize = standardPool.getSize(); // 72
        int expectedTilesPerPlayer = initialPoolSize / 2; // 36
        standardPool.separateInEquitablePool(players);
        assertEquals(expectedTilesPerPlayer, player1.getPool().size(), "Le joueur 1 doit recevoir 36 tuiles.");
        assertEquals(expectedTilesPerPlayer, player2.getPool().size(), "Le joueur 2 doit recevoir 36 tuiles.");
        assertTrue(standardPool.isEmpty(), "Le pool principal doit être vide après une distribution équitable entre 2 joueurs.");
    }
    /*
    @Test
    void test_get_standardPool() {
    	List<Tile> sP = new ArrayList<Tile>();
    	sP = standardPool.pool();
    	assertEquals(standardPool, sP);
    }*/
}