package latice.Model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ColorTest {

    @ParameterizedTest(name = "La couleur {0} doit avoir le code {1}")
    @CsvSource({
        "NAVY, n",
        "MAGENTA, m",
        "RED, r",
        "GREEN, g",
        "TEAL, t",
        "YELLOW, y"
    })
    void test_Get_Code(Color color, String expectedCode) {
        assertEquals(expectedCode, color.getCode(), "Le code associé à " + color + " est incorrect.");
    }

    @Test
    void test_Enum_Length() {
        assertEquals(6, Color.values().length, "Le nombre total de couleurs dans l'enum a changé.");
    }

    @Test
    void test_Value_Of() {
        assertEquals(Color.RED, Color.valueOf("RED"));
    }
}