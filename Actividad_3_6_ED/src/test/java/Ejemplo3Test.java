import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class Ejemplo3Test {
    private static Ejemplo3 ejemplo3;

    @BeforeAll
    static void beforeAll(){
        ejemplo3 = new Ejemplo3();
    }

    @AfterAll
    static void afterAll(){
        ejemplo3 = null;
    }

    @Test
    void clasesEquivalencia() {
        assertEquals(18, ejemplo3.calcula(12, 6, '+'));
        assertEquals(6, ejemplo3.calcula(12, 6, '-'));
        assertEquals(2, ejemplo3.calcula(12, 6, '/'));
        assertEquals(72, ejemplo3.calcula(12, 6, '*'));
        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(-4, 5, '+');
        });
        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(1002, 5, '+');
        });
        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(6, -5, '+');
        });
        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(6, 1222, '+');
        });
        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(6, 5, '?');
        });
    }

    @ParameterizedTest
    @CsvSource({
            "18, 12, 6, '+'",
            "6, 12, 6, '-'",
            "2, 12, 6, '/'",
            "72, 12, 6, '*'"
    })
    void admitidos(int expected, int numero, int numero2, char operador){
        assertEquals(expected , ejemplo3.calcula(numero, numero2, operador));
    }

    @ParameterizedTest
    @CsvSource({
            "-4, 5, +",
            "1002, 5, +",
            "6, 1222, +",
            "6, 5, ?",
    })
    void error(int numero, int numero2, char operador){
        assertThrows(IllegalArgumentException.class, () ->{
            ejemplo3.calcula(numero, numero2, operador);
//            ejemplo3.calcula(-4, 5, '+');
//            ejemplo3.calcula(1002, 5, '+');
//            ejemplo3.calcula(6, 1222, '+');
//            ejemplo3.calcula(6, 5, '?');
        });
    }

    @Test
    void valoresLimites() {
        assertEquals(2, ejemplo3.calcula(1, 1, '+'));
        assertEquals(0, ejemplo3.calcula(2, 2, '-'));
        assertEquals(1, ejemplo3.calcula(999, 999, '/'));
        assertEquals(996004, ejemplo3.calcula(998, 998, '*'));
        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(0, 1, '+');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(1000, 1, '+');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(1, 0, '+');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(1, 1000, '+');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo3.calcula(1, 1, '?');
        });
    }

    @ParameterizedTest
    @CsvSource({
            "2, 1,1, +",
            "0, 2, 2, -",
            "1, 999, 999, /",
            "996004, 998, 998, *",
    })
    void valoresLimiteTest(int expected, int numero, int numero2, char operador){
        assertEquals(expected, ejemplo3.calcula(numero, numero2, operador));
    }

    @ParameterizedTest
    @CsvSource({
            "0,1,+",
            "1000, 1, +",
            "1,0,+",
            "1,1,?"
    })
    void errorLimite(int numero, int numero2, char operador){
        assertThrows(IllegalArgumentException.class, () ->{
            ejemplo3.calcula(numero, numero2,operador);
        });
    }

}