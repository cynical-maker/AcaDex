package co.edu.sena.adso.acadex.servicio;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Reglas de calificación (RF-16 a RF-20). Pesos iguales entre evidencias. */
public final class CalificacionService {

    public static final BigDecimal NOTA_MINIMA = new BigDecimal("3.00");
    public static final BigDecimal NOTA_MAXIMA = new BigDecimal("5.00");

    private CalificacionService() {}

    /** Promedio de las evidencias registradas (no nulas). null si ninguna. */
    public static BigDecimal calcularPromedio(BigDecimal desempenio, BigDecimal conocimiento, BigDecimal producto) {
        BigDecimal suma = BigDecimal.ZERO;
        int n = 0;
        for (BigDecimal nota : new BigDecimal[]{desempenio, conocimiento, producto}) {
            if (nota != null) {
                validar(nota);
                suma = suma.add(nota);
                n++;
            }
        }
        if (n == 0) return null;
        return suma.divide(BigDecimal.valueOf(n), 2, RoundingMode.HALF_UP);
    }

    public static void validar(BigDecimal nota) {
        if (nota != null && (nota.compareTo(BigDecimal.ZERO) < 0 || nota.compareTo(NOTA_MAXIMA) > 0)) {
            throw new IllegalArgumentException("La nota debe estar entre 0.0 y 5.0: " + nota);
        }
    }

    /** RF-19: riesgo por nota baja. */
    public static boolean esRiesgoNota(BigDecimal promedio) {
        return promedio != null && promedio.compareTo(NOTA_MINIMA) < 0;
    }
}
