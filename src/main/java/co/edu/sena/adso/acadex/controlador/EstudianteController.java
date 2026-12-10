package co.edu.sena.adso.acadex.controlador;

import co.edu.sena.adso.acadex.modelo.*;
import co.edu.sena.adso.acadex.repositorio.*;
import co.edu.sena.adso.acadex.servicio.AsistenciaService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.*;

/** Boletín digital del estudiante (RF-21). Solo su propia información (RN-04). */
@Controller
@RequestMapping("/estudiante")
public class EstudianteController {

    private final UsuarioRepository usuarios;
    private final MatriculaEstudianteRepository matriculas;
    private final CalificacionRepository calificaciones;
    private final AsistenciaRepository asistencias;
    private final CargaAcademicaRepository cargas;

    public EstudianteController(UsuarioRepository usuarios, MatriculaEstudianteRepository matriculas,
                                CalificacionRepository calificaciones, AsistenciaRepository asistencias,
                                CargaAcademicaRepository cargas) {
        this.usuarios = usuarios; this.matriculas = matriculas; this.calificaciones = calificaciones;
        this.asistencias = asistencias; this.cargas = cargas;
    }

    @GetMapping("/boletin")
    public String boletin(Model model) {
        Usuario yo = usuarios.findByCorreo(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow();
        List<Map<String, Object>> filas = new ArrayList<>();
        for (MatriculaEstudiante m : matriculas.findByEstudianteId(yo.getId())) {
            for (CargaAcademica carga : cargas.findByGrupoId(m.getGrupo().getId())) {
                Map<String, Object> fila = new HashMap<>();
                fila.put("materia", carga.getMateria().getNombreMateria());
                fila.put("instructor", carga.getInstructor().nombreCompleto());
                fila.put("desempenio", null); fila.put("conocimiento", null);
                fila.put("producto", null); fila.put("promedio", null);
                calificaciones.findByMatriculaIdAndCargaId(m.getId(), carga.getId()).ifPresent(c -> {
                    fila.put("desempenio", c.getNotaDesempenio());
                    fila.put("conocimiento", c.getNotaConocimiento());
                    fila.put("producto", c.getNotaProducto());
                    fila.put("promedio", c.getPromedioFinal());
                });
                long total = asistencias.countByMatriculaIdAndCargaId(m.getId(), carga.getId());
                long fallas = asistencias.countByMatriculaIdAndCargaIdAndEstado(m.getId(), carga.getId(), EstadoAsistencia.FALLA);
                fila.put("porcentajeFallas", AsistenciaService.porcentajeFallas(total, fallas));
                filas.add(fila);
            }
        }
        model.addAttribute("filas", filas);
        return "estudiante/boletin";
    }
}
