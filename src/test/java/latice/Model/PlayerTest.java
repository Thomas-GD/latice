package latice.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private Player player;
    private Tile tile1;
    private Tile tile2;

    @BeforeEach
    public void set_Up() {
        player = new Player("Alice");
        tile1 = new Tile(Color.RED, Shape.BIRD);
        tile2 = new Tile(Color.GREEN, Shape.TURTLE);
    }

    @Test
    public void test_Initialization() {
        assertEquals("Alice", player.getName());
        assertEquals(0, player.getPoint());
        assertEquals(0, player.getTilesPlaced());
        assertNotNull(player.rack());
        assertNotNull(player.pool());
        assertEquals(0, player.getRackSize());
        assertEquals(0, player.getPoolSize());
    }

    @Test
    public void test_Add_Tile() {
        player.addTile(tile1);
        
        assertEquals(1, player.getPoolSize());
        assertTrue(player.getPool().contains(tile1));
    }

    @Test
    public void test_Add_Pool() {
        List<Tile> newTiles = new ArrayList<>();
        newTiles.add(tile1);
        newTiles.add(tile2);
        player.addPool(newTiles);
        assertEquals(2, player.getPoolSize());
        assertTrue(player.getPool().contains(tile1));
        assertTrue(player.getPool().contains(tile2));
        assertTrue(newTiles.isEmpty(), "La liste d'origine devrait être vidée");
    }

    @Test
    public void test_Points_Getters_And_Setters() {
        player.setPoint(15);
        assertEquals(15, player.getPoint());
    }

    @Test
    public void test_Tiles_Placed_Getters_And_Setters() {
        player.setTilesPlaced(4);
        assertEquals(4, player.getTilesPlaced());
    }
}