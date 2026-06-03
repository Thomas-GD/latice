package latice.Model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void test_Getters() {
        Position pos = new Position(3, 5);
        assertEquals(3, pos.getX());
        assertEquals(5, pos.getY());
    }

    @ParameterizedTest
    @CsvSource({
        "0, 0",                         // Coin haut gauche
        "0, 8",                         // Remplacer 8 par Board.SIZE - 1 si la taille est différente
        "8, 0",
        "8, 8",                         // Coin bas droite
        "4, 4"                          // Milieu
    })
    void test_Is_Valid_Valid_Positions(int x, int y) {
        Position pos = new Position(x, y);
        assertTrue(pos.isValid(), "La position (" + x + "," + y + ") devrait être valide.");
    }

    @ParameterizedTest
    @CsvSource({
        "-1, 5",                        // En dehors à gauche
        "5, -1",                        // En dehors en haut
        "9, 5",                         // En dehors à droite (si SIZE = 9)
        "5, 9"                          // En dehors en bas (si SIZE = 9)
    })
    void test_Is_Valid_Invalid_Positions(int x, int y) {
        Position pos = new Position(x, y);
        assertFalse(pos.isValid(), "La position (" + x + "," + y + ") devrait être invalide.");
    }

    @Test
    void test_Get_Pos_Top_Success() {
        Position pos = new Position(4, 4);
        Position top = pos.getPosTop();
        assertEquals(4, top.getX());
        assertEquals(3, top.getY());
    }

    @Test
    void test_Get_Pos_Bottom_Success() {
        Position pos = new Position(4, 4);
        Position bottom = pos.getPosBottom();
        assertEquals(4, bottom.getX());
        assertEquals(5, bottom.getY());
    }

    @Test
    void test_Get_Pos_Left_Success() {
        Position pos = new Position(4, 4);
        Position left = pos.getPosLeft();
        assertEquals(3, left.getX());
        assertEquals(4, left.getY());
    }

    @Test
    void test_Get_Pos_Right_Success() {
        Position pos = new Position(4, 4);
        Position right = pos.getPosRight();
        assertEquals(5, right.getX());
        assertEquals(4, right.getY());
    }

    @Test
    void test_Get_Pos_Top_Throws_Exception_When_On_Top_Border() {
        Position pos = new Position(4, 0); // Tout en haut
        Exception exception = assertThrows(IllegalArgumentException.class, pos::getPosTop);
        assertEquals("Immpossible de recuperer une position en dehors du plateau", exception.getMessage());
    }

    @Test
    void test_Get_Pos_Left_Throws_Exception_When_On_Left_Border() {
        Position pos = new Position(0, 4); // Tout à gauche
        Exception exception = assertThrows(IllegalArgumentException.class, pos::getPosLeft);
        assertEquals("Immpossible de recuperer une position en dehors du plateau", exception.getMessage());
    }

    @Test
    void test_Get_Neighbours_In_Middle() {
        Position pos = new Position(4, 4);
        List<Position> neighbours = pos.getNeighbours();

        assertEquals(4, neighbours.size());
        assertTrue(neighbours.contains(new Position(4, 3))); // Top
        assertTrue(neighbours.contains(new Position(5, 4))); // Right
        assertTrue(neighbours.contains(new Position(4, 5))); // Bottom
        assertTrue(neighbours.contains(new Position(3, 4))); // Left
    }

    @Test
    void test_Equals_And_Hash_Code() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(2, 3);
        Position pos3 = new Position(4, 5);
        assertEquals(pos1, pos1);
        assertEquals(pos1, pos2);
        assertEquals(pos1.hashCode(), pos2.hashCode());
        assertNotEquals(pos1, pos3);
        assertNotEquals(pos1, null);
        assertNotEquals(pos1, "Une chaîne de caractères");
    }
    
    @Test
    void test_Get_Pos_Bottom_Throws_Exception_When_On_Bottom_Border() {
        Position pos = new Position(4, 8); // Tout en bas (si SIZE = 9, l'index max est 8)
        Exception exception = assertThrows(IllegalArgumentException.class, pos::getPosBottom);
        assertEquals("Immpossible de recuperer une position en dehors du plateau", exception.getMessage());
    }

    @Test
    void test_Get_Pos_Right_Throws_Exception_When_On_Right_Border() {
        Position pos = new Position(8, 4); // Tout à droite (si SIZE = 9, l'index max est 8)
        Exception exception = assertThrows(IllegalArgumentException.class, pos::getPosRight);
        assertEquals("Immpossible de recuperer une position en dehors du plateau", exception.getMessage());
    }
}