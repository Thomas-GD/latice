package latice.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private Board board;
    private Position pos;
    private Tile tile;

    @BeforeEach
    public void setUp() {
        board = new Board();
        pos = new Position(0, 0);
        tile = new Tile(Color.RED, Shape.GECKO);
    }

    @Test
    public void test_Board_Is_Empty() {
        assertTrue(board.isEmpty());
    }

    @Test
    public void test_Place_Tile() {
        boolean result = board.placeTile(pos, tile);

        assertTrue(result);
        assertTrue(board.isTileAt(pos));
    }

    @Test
    public void test_Place_Tile_Already_Exists() {
        board.placeTile(pos, tile);
        Tile tile2 = new Tile(Color.NAVY, Shape.BIRD);

        boolean result = board.placeTile(pos, tile2);

        assertFalse(result);
        assertEquals(tile, board.getTile(pos));
    }

    @Test
    public void test_Is_Tile_At_False() {
        assertFalse(board.isTileAt(pos));
    }

    @Test
    public void test_Get_Tile() {
        board.placeTile(pos, tile);

        Tile result = board.getTile(pos);

        assertEquals(tile, result);
    }

    @Test
    public void test_Get_Tile_Null() {
        assertNull(board.getTile(pos));
    }

    @Test
    public void test_Remove_Tile() {
        board.placeTile(pos, tile);

        boolean result = board.removeTileAt(pos);

        assertFalse(result);
        assertFalse(board.isTileAt(pos));
    }

    @Test
    public void test_Remove_Tile_Empty() {
        boolean result = board.removeTileAt(pos);

        assertTrue(result);
    }

    @Test
    public void test_Board_Not_Empty() {
        board.placeTile(pos, tile);

        assertFalse(board.isEmpty());
    }

    @Test
    public void test_Get_Square_Type_Default() {
        Position p = new Position(3, 3);

        assertEquals(SquareType.NORMAL, board.getSquareType(p));
    }

    @Test
    public void test_Get_Square_Type_Sun() {
        Position p = new Position(0, 0);

        assertEquals(SquareType.SUN, board.getSquareType(p));
    }

    @Test
    public void test_Get_Square_Type_Moon() {
        Position p = new Position(4, 4);

        assertEquals(SquareType.MOON, board.getSquareType(p));
    }

    @Test
    public void test_Display() {
        board.display();
    }
}