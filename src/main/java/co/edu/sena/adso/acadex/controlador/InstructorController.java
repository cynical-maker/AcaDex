package co.edu.sena.adso.acadex.controlador;

import co.edu.sena.adso.acadex.modelo.*;
import co.edu.sena.adso.acadex.repositorio.*;
import co.edu.sena.adso.acadex.servicio.AsistenciaService;
import co.edu.sena.adso.acadex.servicio.CalificacionService;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

/** Asistencia y calificaciones del instructor (RF-13 a RF-20). Solo cargas propias (RN-03). */
@Controller
@RequestMapping("/instructor")
public class InstructorController {

    private final CargaAcademicaRepository cargas;
    private final MatriculaEstudianteRepository matriculas;
    private final AsistenciaRepository asistencias;
    private final CalificacionRepository calificaciones;
    private final UsuarioRepository usuarios;

    public InstructorController(CargaAcademicaRepository cargas, MatriculaEstudianteRepository matriculas,
                                AsistenciaRepository asistencias, CalificacionRepository calificaciones,
                                UsuarioRepository usuarios) {
        this.cargas = cargas; this.matriculas = matriculas; this.asistencias = asistencias;
        this.calificaciones = calificaciones; this.usuarios = usuarios;
    }

    private Usuario yo() {
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        return usuarios.findByCorreo(auth.getName()).orElseThrow();
    }

    private List<CargaAcademica> misCargas() { return cargas.findByInstructorId(yo().getId()); }

    // ---- Asistencia (RF-13 a RF-15) ----
    @GetMapping("/asistencia")
    public String asistencia(@RequestParam(required = false) Long cargaId,
                             @RequestParam(required = false) String fecha, Model model) {
        model.addAttribute("misCargas", misCargas());
        model.addAttribute("estados", EstadoAsistencia.values());
        model.addAttribute("fecha", fecha != null ? fecha : LocalDate.now().toString());
        if (cargaId != null) {
            model.addAttribute("cargaId", cargaId);
            model.addAttribute("matriculas", matriculas.findByGrupoId(
                cargas.findById(cargaId).orElseThrow().getGrupo().getId()));
            model.addAttribute("registros", asistencias.findByCargaId(cargaId));
        }
        return "instructor/asistencia";
    }

    @Transactional
    @PostMapping("/asistencia")
    public String guardarAsistencia(@RequestParam Long cargaId, @RequestParam String fecha,
                                    @RequestParam Map<String, String> params, RedirectAttributes ra) {
        LocalDate dia = LocalDate.parse(fecha);
        for (MatriculaEstudiante m : matriculas.findByGrupoId(cargas.findById(cargaId).orElseThrow().getGrupo().getId())) {
            String elegido = params.getOrDefault("estado_" + m.getId(), "PRESENTE");
            var reg = asistencias.findByMatriculaIdAndCargaIdAndFecha(m.getId(), cargaId, dia)
                .orElseGet(() -> asistencias.save(new Asistencia(dia, EstadoAsistencia.PRESENTE, m, cargas.findById(cargaId).orElseThrow())));
            reg.setEstado(EstadoAsistencia.valueOf(elegido));
            asistencias.save(reg);
        }
        ra.addFlashAttribute("mensaje", "Asistencia guardada: " + fecha);
        return "redirect:/instructor/asistencia?cargaId=" + cargaId + "&fecha=" + fecha;
    }

    // ---- Calificaciones (RF-16 a RF-20) ----
    @GetMapping("/calificaciones")
    public String calificaciones(@RequestParam(required = false) Long cargaId, Model model) {
        model.addAttribute("misCargas", misCargas());
        if (cargaId != null) {
            model.addAttribute("cargaId", cargaId);
            model.addAttribute("matriculas", matriculas.findByGrupoId(
                cargas.findById(cargaId).orElseThrow().getGrupo().getId()));
            Map<Long, Calificacion> porMatricula = new HashMap<>();
            calificaciones.findByCargaId(cargaId).forEach(c -> porMatricula.put(c.getMatricula().getId(), c));
            model.addAttribute("notas", porMatricula);
            model.addAttribute("riesgoNota", CalificacionService.esRiesgoNota(null) ? null : null);
        }
        return "instructor/calificaciones";
    }

    @Transactional
    @PostMapping("/calificaciones")
    public String guardarCalificaciones(@RequestParam Long cargaId, @RequestParam Map<String, String> params,
                                        RedirectAttributes ra) {
        try {
            for (MatriculaEstudiante m : matriculas.findByGrupoId(cargas.findById(cargaId).orElseThrow().getGrupo().getId())) {
                BigDecimal d = nota(params.get("desempenio_" + m.getId()));
                BigDecimal c = nota(params.get("conocimiento_" + m.getId()));
                BigDecimal p = nota(params.get("producto_" + m.getId()));
                Calificacion cal = calificaciones.findByMatriculaIdAndCargaId(m.getId(), cargaId)
                    .orElseGet(() -> new Calificacion(m, cargas.findById(cargaId).orElseThrow()));
                cal.setNotaDesempenio(d); cal.setNotaConocimiento(c); cal.setNotaProducto(p);
                cal.setPromedioFinal(CalificacionService.calcularPromedio(d, c, p)); // RF-18: tiempo real
                calificaciones.save(cal);
            }
            ra.addFlashAttribute("mensaje", "Calificaciones guardadas");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/instructor/calificaciones?cargaId=" + cargaId;
    }

    private BigDecimal nota(String v) { return (v == null || v.isBlank()) ? null : new BigDecimal(v); }

    // ---- Panel con indicadores (RF-19/RF-20) ----
    @GetMapping("/indicadores")
    public String indicadores(@RequestParam(required = false) Long cargaId, Model model) {
        model.addAttribute("misCargas", misCargas());
        if (cargaId != null) {
            List<MatriculaEstudiante> lista = matriculas.findByGrupoId(cargas.findById(cargaId).orElseThrow().getGrupo().getId());
            model.addAttribute("matriculas", lista);
            Map<Long, Double> pct = new HashMap<>();
            Map<Long, BigDecimal> prom = new HashMap<>();
            for (MatriculaEstudiante m : lista) {
                long total = asistencias.countByMatriculaIdAndCargaId(m.getId(), cargaId);
                long fallas = asistencias.countByMatriculaIdAndCargaIdAndEstado(m.getId(), cargaId, EstadoAsistencia.FALLA);
                pct.put(m.getId(), AsistenciaService.porcentajeFallas(total, fallas));
                calificaciones.findByMatriculaIdAndCargaId(m.getId(), cargaId)
                    .ifPresent(c -> prom.put(m.getId(), c.getPromedioFinal()));
            }
            model.addAttribute("porcentajeFallas", pct);
            model.addAttribute("promedios", prom);
        }
        return "instructor/indicadores";
    }
}
