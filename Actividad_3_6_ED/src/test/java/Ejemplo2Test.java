import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class Ejemplo2Test {

    private static Ejemplo2 ejemplo2;

    @BeforeAll
    static void beforeAll() {
        ejemplo2 = new Ejemplo2();
    }

    @AfterAll
    static void afterAll() {
        ejemplo2 = null;
    }

    @Test
    void clasesEquivalencia() {
        assertEquals("SI", ejemplo2.esAdmitido("apto"));
        assertEquals("NO", ejemplo2.esAdmitido("no apto"));
        assertThrows(IllegalArgumentException.class, () -> {
            ejemplo2.esAdmitido("otro");
        });

    }

    @ParameterizedTest
    @CsvSource({
            "apto , SI",
    })
    void admitido(String apto){assertEquals("SI", ejemplo2.esAdmitido(apto));}

    @ParameterizedTest
    @CsvSource({
            "no apto, NO",
    })
    void noAdmitido(String apto){assertEquals("NO", ejemplo2.esAdmitido(apto));}


    @Test
    void error(){
        assertThrows(IllegalArgumentException.class, () ->{
            ejemplo2.esAdmitido("otro");
        });
    }

}
