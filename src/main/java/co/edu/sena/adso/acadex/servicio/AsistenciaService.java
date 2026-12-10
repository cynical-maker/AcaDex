package co.edu.sena.adso.acadex.servicio;

/** Reglas de asistencia (RF-13 a RF-15, RN-07/RN-08). */
public final class AsistenciaService {

    public static final double UMBRAL_RIESGO_PORCENTAJE = 15.0;

    private AsistenciaService() {}

    /** % fallas = (clases con FALLA / total de clases registradas) x 100. EXCUSA no suma como falla. */
    public static double porcentajeFallas(long totalClases, long fallas) {
        if (totalClases <= 0) return 0.0;
        return Math.round((fallas * 10000.0 / totalClases)) / 100.0;
    }

    /** RF-20: riesgo si inasistencia > 15% (estrictamente mayor). */
    public static boolean esRiesgoFallas(double porcentaje) {
        return porcentaje > UMBRAL_RIESGO_PORCENTAJE;
    }
}
