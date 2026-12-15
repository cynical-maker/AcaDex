package co.edu.sena.adso.acadex.controlador;

import co.edu.sena.adso.acadex.modelo.*;
import co.edu.sena.adso.acadex.repositorio.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;

/** Foros Acadex-Debate (RF-22 a RF-25, issues GitHub). */
@Controller
@RequestMapping("/foros")
public class ForoController {

    private final ForoRepository foros;
    private final ComentarioForoRepository comentarios;
    private final CargaAcademicaRepository cargas;
    private final MatriculaEstudianteRepository matriculas;
    private final UsuarioRepository usuarios;

    public ForoController(ForoRepository foros, ComentarioForoRepository comentarios,
                          CargaAcademicaRepository cargas, MatriculaEstudianteRepository matriculas,
                          UsuarioRepository usuarios) {
        this.foros = foros; this.comentarios = comentarios; this.cargas = cargas;
        this.matriculas = matriculas; this.usuarios = usuarios;
    }

    private Usuario yo() {
        return usuarios.findByCorreo(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow();
    }

    private List<CargaAcademica> cargasVisibles() {
        Usuario u = yo();
        if (u.getRol() == Rol.INSTRUCTOR) return cargas.findByInstructorId(u.getId());
        // estudiante: cargas de los grupos donde está matriculado
        return matriculas.findByEstudianteId(u.getId()).stream()
            .flatMap(m -> cargas.findByGrupoId(m.getGrupo().getId()).stream()).distinct().toList();
    }

    /** Solo el instructor dueno de la carga o un estudiante matriculado en ese grupo (RF-22/RF-23). */
    private boolean puedeVer(Foro foro) {
        Usuario u = yo();
        if (u.getRol() == Rol.INSTRUCTOR) {
            return foro.getCarga().getInstructor().getId().equals(u.getId());
        }
        return matriculas.existsByEstudianteIdAndGrupoId(u.getId(), foro.getCarga().getGrupo().getId());
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("misCargas", cargasVisibles());
        var visibles = cargasVisibles().stream().map(CargaAcademica::getId).toList();
        model.addAttribute("foros", foros.findAllByOrderByFechaLimiteDesc().stream()
            .filter(f -> visibles.contains(f.getCarga().getId())).toList());
        return "foros/lista";
    }

    @PostMapping
    public String crear(@RequestParam Long cargaId, @RequestParam String titulo,
                        @RequestParam(required = false) String descripcion,
                        @RequestParam String fechaLimite, RedirectAttributes ra) {
        if (yo().getRol() != Rol.INSTRUCTOR) { ra.addFlashAttribute("error", "Solo el instructor crea foros"); return "redirect:/foros"; }
        foros.save(new Foro(titulo, descripcion, LocalDateTime.parse(fechaLimite.replace("T", "T")),
            cargas.findById(cargaId).orElseThrow()));
        ra.addFlashAttribute("mensaje", "Foro creado correctamente");
        return "redirect:/foros";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Foro foro = foros.findById(id).orElseThrow();
        if (!puedeVer(foro)) {
            ra.addFlashAttribute("error", "Ese foro no pertenece a tus grupos");
            return "redirect:/foros";
        }
        model.addAttribute("foro", foro);
        model.addAttribute("comentarios", comentarios.findByForoIdOrderByFechaPublicacionAsc(id)); // RF-23 cronológico
        model.addAttribute("esInstructorDueno", yo().getRol() == Rol.INSTRUCTOR
            && foro.getCarga().getInstructor().getId().equals(yo().getId()));
        return "foros/detalle";
    }

    @Transactional
    @PostMapping("/{id}/comentar")
    public String comentar(@PathVariable Long id, @RequestParam String contenido, RedirectAttributes ra) {
        Foro foro = foros.findById(id).orElseThrow();
        if (!puedeVer(foro)) {
            ra.addFlashAttribute("error", "No puedes participar en este foro (RF-23)");
            return "redirect:/foros";
        }
        if (foro.isCerrado() || LocalDateTime.now().isAfter(foro.getFechaLimite())) {
            ra.addFlashAttribute("error", "Este foro está cerrado o vencido: no acepta respuestas (RF-24)");
        } else {
            comentarios.save(new ComentarioForo(contenido, foro, yo()));
            ra.addFlashAttribute("mensaje", "Comentario publicado correctamente");
        }
        return "redirect:/foros/" + id;
    }

    @PostMapping("/{id}/cerrar")
    public String cerrar(@PathVariable Long id, RedirectAttributes ra) {
        Foro foro = foros.findById(id).orElseThrow();
        if (!puedeVer(foro) || yo().getRol() != Rol.INSTRUCTOR) {
            ra.addFlashAttribute("error", "Solo el instructor dueno del foro puede cerrarlo (RF-24)");
            return "redirect:/foros";
        }
        foro.setCerrado(true); foros.save(foro); // RF-24: historial sigue visible
        ra.addFlashAttribute("mensaje", "Foro cerrado correctamente");
        return "redirect:/foros/" + id;
    }

    @PostMapping("/{foroId}/comentarios/{comentarioId}/eliminar")
    public String eliminarComentario(@PathVariable Long foroId, @PathVariable Long comentarioId, RedirectAttributes ra) {
        Foro foro = foros.findById(foroId).orElseThrow();
        if (!(foro.getCarga().getInstructor().getId().equals(yo().getId()))) {
            ra.addFlashAttribute("error", "Solo el instructor dueño del foro puede moderar (RF-25)");
        } else {
            comentarios.deleteById(comentarioId); // RF-25
            ra.addFlashAttribute("mensaje", "Comentario eliminado correctamente");
        }
        return "redirect:/foros/" + foroId;
    }
}
