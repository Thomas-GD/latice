package latice.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TileTest {

    private Color color1;
    private Color color2;
    private Shape shape1;
    private Shape shape2;
    private Tile baseTile;

    @BeforeEach
    void setUp() {
        color1 = Color.NAVY;
        color2 = Color.MAGENTA;
        shape1 = Shape.FEATHER;
        shape2 = Shape.BIRD;

        baseTile = new Tile(color1, shape1);
    }

    @Test
    void test_Constructor_And_Getters() {
        assertEquals(color1, baseTile.getColor(), "Le getter de couleur doit renvoyer la bonne couleur.");
        assertEquals(shape1, baseTile.getShape(), "Le getter de forme doit renvoyer la bonne forme.");
    }

    @Test
    void test_Matches() {
        Tile sameColorAndShape = new Tile(color1, shape1);
        Tile sameColorOnly = new Tile(color1, shape2);
        Tile sameShapeOnly = new Tile(color2, shape1);
        Tile completelyDifferent = new Tile(color2, shape2);

        assertTrue(baseTile.matches(sameColorAndShape), "Doit matcher si couleur et forme sont identiques.");
        assertTrue(baseTile.matches(sameColorOnly), "Doit matcher si seule la couleur est identique.");
        assertTrue(baseTile.matches(sameShapeOnly), "Doit matcher si seule la forme est identique.");

        assertFalse(baseTile.matches(completelyDifferent), "Ne doit pas matcher si tout est différent.");
        assertFalse(baseTile.matches(null), "Ne doit pas matcher si l'autre tuile est null (évite le NullPointerException).");
    }

    @Test
    void test_To_String() {
        String expectedString = color1.getCode() + " " + shape1.getCode();
        assertEquals(expectedString, baseTile.toString(), "Le format d'affichage du toString() doit correspondre.");
    }

    @Test
    void test_Hash_Code() {
        Tile identicalTile = new Tile(color1, shape1);
        Tile differentTile = new Tile(color2, shape2);

        assertEquals(baseTile.hashCode(), identicalTile.hashCode(), "Deux tuiles identiques doivent générer le même hashCode.");
        assertNotEquals(baseTile.hashCode(), differentTile.hashCode(), "Deux tuiles différentes doivent avoir un hashCode différent.");
    }

    @Test
    void test_Equals() {
        Tile identicalTile = new Tile(color1, shape1);
        Tile differentColor = new Tile(color2, shape1);
        Tile differentShape = new Tile(color1, shape2);
        String separateObject = "Je suis un String, pas une Tile";

        assertTrue(baseTile.equals(baseTile), "Une tuile doit être égale à elle-même (this == obj).");
        assertTrue(baseTile.equals(identicalTile), "Deux tuiles avec mêmes attributs doivent être égales.");
        
        assertFalse(baseTile.equals(null), "Une tuile ne peut pas être égale à null.");
        assertFalse(baseTile.equals(separateObject), "Une tuile ne peut pas être égale à un objet d'une autre classe.");
        assertFalse(baseTile.equals(differentColor), "Faux si la couleur diffère.");
        assertFalse(baseTile.equals(differentShape), "Faux si la forme diffère.");
    }
}