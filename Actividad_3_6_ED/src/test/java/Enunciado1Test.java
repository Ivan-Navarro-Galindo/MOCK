import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.lang.ref.SoftReference;

import static org.junit.jupiter.api.Assertions.*;

class Enunciado1Test {
    private static Enunciado1 enunciado1;

    @BeforeAll
    static void beforeAll(){
        enunciado1 = new Enunciado1();
    }

    @AfterAll
    static void afterAll(){
        enunciado1 = null;
    }

    @Test
    void clasesEquivalencia() {
        assertEquals("P4", enunciado1.asignaPrima(20, "fernando", 10, '-'));
        assertEquals("P3", enunciado1.asignaPrima(20, "fernando", 8, '+'));
        assertEquals("P2", enunciado1.asignaPrima(20, "fernando", 18, '-'));
        assertEquals("P1", enunciado1.asignaPrima(20, "fernando", 30, '+'));

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(-2, "fernando", 10, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(1111, "fernando", 10, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(20, "minombreesaitor", 10, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(20, "", 10, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(20, "fernando", -3, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(20, "fernando", 1004, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(20, "fernando", 1004, '*');
        });
    }
    @ParameterizedTest
    @CsvSource({
            "P4, 10, -",
            "P3,  8, +",
            "P2, 18,-",
            "P1, 30, +"
    })
    void admitido(String expected, int mesesTrabajo, char directivo){
        assertEquals(expected, enunciado1.asignaPrima(20,"fernando", mesesTrabajo, directivo));
    }
    @ParameterizedTest
    @CsvSource({
            "-2, fernando, 10, -,",
            "1111, fernando, 10, -,",
            "20, minombreesaitor, 10, -,",
            "20, '', 10, -,",
            "20, fernando, -3, -",
            "20, fernando, 1004, -",
            "20, fernando, 1004, *"
    })
    void error(int numEmpleado, String nombreEmpleado,int mesesTrabajo, char directivo ){
        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(numEmpleado, nombreEmpleado, mesesTrabajo, directivo);
        });
    }


    @Test
    void valoresLimites(){
        assertEquals("P4", enunciado1.asignaPrima(1, "a", 0, '-'));
        assertEquals("P3", enunciado1.asignaPrima(2, "ai", 1, '+'));
        assertEquals("P2", enunciado1.asignaPrima(998, "aitoraitor", 998, '-'));
        assertEquals("P1", enunciado1.asignaPrima(999, "aitoraito", 999, '+'));

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(0, "fernando", 0, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(1000, "fernando", 0, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(1, "fernando", -1, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(1, "fernando", 1000, '-');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(2, "", 1, '+');
        });

        assertThrows(IllegalArgumentException.class, () -> {
            enunciado1.asignaPrima(2, "aitoraitora", 1, '+');
        });

    }
    @ParameterizedTest
    @CsvSource({
          "P4,1,a,0,-",
          "P3, 2,ai,1,+",
          "P2,998,aitoraitor,998,-",
          "P1, 999, aitoraito,999,+",
    })
    void valoresLimiteTest(String expected, int numEmpleado, String nombreEmpleado, int mesesTrabajo, char directivo){
        assertEquals(expected, enunciado1.asignaPrima(numEmpleado, nombreEmpleado, mesesTrabajo, directivo));
    }

    @ParameterizedTest
    @CsvSource({
            "0,fernando,0,-",
            "1000, fernando, 0, -",
            "1, fernando, 1000, -",
            "2, '',1,+",
            "2,aitoraitora,1,+",
    })
    void errorLimite(int numEmpleado, String nombreEmpleado, int mesesTrabajo, char directivo) {
        assertThrows(IllegalArgumentException.class, () ->{
            enunciado1.asignaPrima(numEmpleado,nombreEmpleado,mesesTrabajo,directivo);
        });
    }

}