package latice.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SquareTest {

    private Tile testTile;

    @BeforeEach
    void setUp() {
        testTile = new Tile(Color.RED, Shape.FEATHER); 
    }

    @Test
    void test_To_String_When_Empty_Default() {

        SquareType defaultType = SquareType.NORMAL; 
        Square square = new Square(defaultType);
        String result = square.toString();
        assertEquals("[     ]", result, "Une case de type standard vide doit afficher 5 espaces entre crochets.");
    }
    
    @Test
    void test_Constructor_And_Getters() {
        SquareType expectedType = SquareType.SUN;
        Square square = new Square(expectedType);
        assertEquals(expectedType, square.getType(), "Le type doit correspondre.");
        assertNull(square.getTile(), "La case doit être vide au début.");
        assertTrue(square.isEmpty(), "isEmpty doit renvoyer true.");
    }

    @Test
    void test_Set_Tile() {
        Square square = new Square(SquareType.SUN);
        square.setTile(testTile);
        assertFalse(square.isEmpty(), "La case ne doit plus être vide.");
        assertEquals(testTile, square.getTile(), "Le getter doit renvoyer la tuile ajoutée.");
    }

    @Test
    void test_Remove_Tile() {
        Square square = new Square(SquareType.SUN);
        square.setTile(testTile);
        square.removeTile();
        assertTrue(square.isEmpty(), "La case doit redevenir vide.");
        assertNull(square.getTile(), "Le getter doit renvoyer null.");
    }

    @Test
    void test_To_String_When_Tile_Is_Present() {
        Square square = new Square(SquareType.SUN);
        square.setTile(testTile);
        String result = square.toString();
        assertEquals(testTile.toString(), result, "Si la case contient une tuile, elle doit renvoyer le toString de la tuile.");
    }

    @Test
    void test_To_String_When_Empty_Sun() {
        Square square = new Square(SquareType.SUN);
        String result = square.toString();
        assertEquals("[ SUN ]", result);
    }

    @Test
    void test_To_String_When_Empty_Moon() {
        Square square = new Square(SquareType.MOON);
        String result = square.toString();
        assertEquals("[MOON ]", result);
    }
}

