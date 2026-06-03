package latice.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RackTest {

    private Rack rack;

    @BeforeEach
    void setUp() {
        rack = new Rack();
    }

    @Test
    void test_Initialisation_Rack_Est_Vide() {
        assertEquals(0, rack.getSize(), "Le rack devrait être vide à l'initialisation.");
        assertTrue(rack.getRack().isEmpty(), "La liste des tuiles devrait être vide.");
        assertEquals(5, rack.getMAX_SIZE(), "La taille maximale devrait être de 5.");
    }

    @Test
    void test_Add_Tile_En_Dessous_De_La_Limite() {
        Tile tile = new Tile(Color.NAVY, Shape.BIRD); // En supposant que la classe Tile existe
        rack.addTile(tile);

        assertEquals(1, rack.getSize(), "Le rack devrait contenir 1 tuile.");
        assertTrue(rack.getRack().contains(tile), "Le rack devrait contenir la tuile ajoutée.");
    }

    @Test
    void test_Add_Tile_Au_Dela_De_La_Limite_Maximale() {
        for (int i = 0; i < Rack.MAX_SIZE; i++) {
            rack.addTile(new Tile(Color.NAVY, Shape.BIRD));
        }
        assertEquals(5, rack.getSize(), "Le rack devrait être plein (5 tuiles).");
        Tile extraTile = new Tile(Color.NAVY, Shape.BIRD);
        rack.addTile(extraTile);

        assertEquals(5, rack.getSize(), "Le rack ne devrait pas dépasser MAX_SIZE (5).");
        assertTrue(rack.getRack().contains(extraTile), "La 6ème tuile ne devrait pas avoir été ajoutée.");
    }

    @Test
    void test_Remove_Tile() {
        Tile tile = new Tile(Color.NAVY, Shape.BIRD);
        rack.addTile(tile);
        assertEquals(1, rack.getSize());
        rack.revomeTile(tile); 

        assertEquals(0, rack.getSize(), "Le rack devrait être vide après suppression de la tuile.");
        assertFalse(rack.getRack().contains(tile), "La tuile ne devrait plus être dans le rack.");
    }

    @Test
    void test_Clear() {
        rack.addTile(new Tile(Color.NAVY, Shape.BIRD));
        rack.addTile(new Tile(Color.YELLOW, Shape.TURTLE));
        assertNotEquals(0, rack.getSize());
        rack.clear();

        assertEquals(0, rack.getSize(), "Le rack devrait être complètement vide après un clear.");
        assertTrue(rack.getRack().isEmpty(), "La liste interne devrait être vide.");
    }
}