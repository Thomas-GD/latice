package latice.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class PoolTest {

    private Pool pool;

    @BeforeEach
    public void setUp() {
        pool = new Pool();
    }

    @Test
    public void test_Pool_Initialement_Vide() {
        assertTrue(pool.isEmpty(), "Le pool devrait être vide à l'initialisation.");
        assertEquals(0, pool.getSize(), "La taille du pool devrait être de 0.");
    }

    @Test
    public void test_Add_Tile() {
        Tile tile = new Tile(Color.NAVY, Shape.BIRD); // On suppose l'existence d'un constructeur par défaut
        pool.addTile(tile);

        assertFalse(pool.isEmpty(), "Le pool ne devrait plus être vide après l'ajout d'une tuile.");
        assertEquals(1, pool.getSize(), "La taille du pool devrait être de 1.");
        assertEquals(tile, pool.getPool().get(0), "La tuile récupérée devrait être celle ajoutée.");
    }

    @Test
    public void test_Shuffle() {
        Tile t1 = new Tile(Color.GREEN, Shape.BIRD);
        Tile t2 = new Tile(Color.GREEN, Shape.BIRD);
        Tile t3 = new Tile(Color.GREEN, Shape.BIRD);
        
        pool.addTile(t1);
        pool.addTile(t2);
        pool.addTile(t3);
        List<Tile> ordreInitial = new ArrayList<>(pool.getPool());
        pool.shuffle();
        assertEquals(3, pool.getSize());
        assertTrue(pool.getPool().contains(t1));
        assertTrue(pool.getPool().contains(t2));
        assertTrue(pool.getPool().contains(t3));
    }

    @Test
    public void test_DrawRack_Rack_Vide_Et_Pool_Assez_Grand() {
        for (int i = 0; i < 10; i++) {
            pool.addTile(new Tile(Color.GREEN, Shape.BIRD));
        }

        Rack rack = new Rack(); // On suppose que la taille initiale du rack est 0
        
        pool.drawRack(rack);
        assertEquals(5, rack.getSize(), "Le rack devrait avoir pioché 5 tuiles.");
        assertEquals(5, pool.getSize(), "Le pool devrait avoir 5 tuiles de moins.");
    }

    @Test
    public void test_Draw_Rack_Pool_Insuffisant() {
        pool.addTile(new Tile(Color.GREEN, Shape.GECKO));
        pool.addTile(new Tile(Color.RED, Shape.DOLPHIN));
        pool.addTile(new Tile(Color.YELLOW, Shape.TURTLE));

        Rack rack = new Rack();
        
        pool.drawRack(rack);
        assertEquals(3, rack.getSize(), "Le rack aurait dû prendre les 3 tuiles disponibles.");
        assertTrue(pool.isEmpty(), "Le pool devrait être complètement vide.");
    }
}