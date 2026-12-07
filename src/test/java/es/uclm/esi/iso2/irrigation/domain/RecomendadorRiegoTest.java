package es.uclm.esi.iso2.irrigation.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import es.uclm.esi.iso2.irrigation.exceptions.DatosEntradaInvalidoException;

/**
 * Pruebas unitarias parametrizadas para
 * {@link RecomendadorRiego#recomendarRiego(int, float, PrevisionLluvia, int)}
 * a partir de los casos definidos en {@code casos_riego.csv}.
 */
class RecomendadorRiegoTest {

    private static final Map<String, Class<? extends Throwable>> EXCEPCIONES = Map.of(
            "DatosEntradaInvalidoException", DatosEntradaInvalidoException.class
    );

    private RecomendadorRiego recomendadorRiego;

    @BeforeEach
    void setUp() {
        recomendadorRiego = new RecomendadorRiego();
    }

    @ParameterizedTest(name = "[{0}] {1} -> {6}")
    @CsvFileSource(resources = "/casos_riego.csv", numLinesToSkip = 1, nullValues = "null")
    void testRecomendarRiego(String conjunto, String id,
                             Integer humedad, Float temperatura,
                             String prevision, Integer horario,
                             String esperado) {

        PrevisionLluvia previsionLluvia = (prevision == null)
                ? null
                : PrevisionLluvia.valueOf(prevision);

        Class<? extends Throwable> excepcionEsperada = EXCEPCIONES.get(esperado);
        if (excepcionEsperada != null) {
            assertThrows(excepcionEsperada,
                    () -> recomendadorRiego.recomendarRiego(humedad, temperatura, previsionLluvia, horario),
                    () -> conjunto + " " + id + " debería lanzar " + esperado);
        } else {
            Riego riegoEsperado = Riego.valueOf(esperado);
            assertEquals(riegoEsperado,
                    recomendadorRiego.recomendarRiego(humedad, temperatura, previsionLluvia, horario),
                    () -> conjunto + " " + id + " debería devolver " + esperado);
        }
    }
}