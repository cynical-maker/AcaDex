package co.edu.sena.adso.acadex;

import co.edu.sena.adso.acadex.servicio.AsistenciaService;
import co.edu.sena.adso.acadex.servicio.CalificacionService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ReglasNegocioTest {

    // RF-18: promedio en tiempo real, pesos iguales
    @Test
    void promedioDeTresEvidencias() {
        var p = CalificacionService.calcularPromedio(new BigDecimal("4.0"), new BigDecimal("5.0"), new BigDecimal("3.0"));
        assertEquals(new BigDecimal("4.00"), p);
    }

    @Test
    void promedioConEvidenciaPendienteUsaLasRegistradas() {
        var p = CalificacionService.calcularPromedio(new BigDecimal("2.0"), null, null);
        assertEquals(new BigDecimal("2.00"), p);
        assertNull(CalificacionService.calcularPromedio(null, null, null));
    }

    // RF-16: notas fuera de 0.0-5.0 se rechazan
    @Test
    void notaFueraDeRangoSeRechaza() {
        assertThrows(IllegalArgumentException.class,
            () -> CalificacionService.calcularPromedio(new BigDecimal("5.5"), null, null));
    }

    // RF-19: riesgo por promedio < 3.0
    @Test
    void riesgoPorNotaBaja() {
        assertTrue(CalificacionService.esRiesgoNota(new BigDecimal("2.99")));
        assertFalse(CalificacionService.esRiesgoNota(new BigDecimal("3.00")));
    }

    // RF-14/RN-07: % fallas sobre total de clases
    @Test
    void porcentajeFallas() {
        assertEquals(20.0, AsistenciaService.porcentajeFallas(10, 2));
        assertEquals(0.0, AsistenciaService.porcentajeFallas(0, 0));
    }

    // RF-20: riesgo solo si > 15% (15.0 exacto no es riesgo)
    @Test
    void riesgoPorFallasMayorA15() {
        assertFalse(AsistenciaService.esRiesgoFallas(15.0));
        assertTrue(AsistenciaService.esRiesgoFallas(15.01));
    }
}
