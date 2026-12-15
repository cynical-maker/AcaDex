package co.edu.sena.adso.acadex.controlador;

import co.edu.sena.adso.acadex.modelo.*;
import co.edu.sena.adso.acadex.repositorio.*;
import co.edu.sena.adso.acadex.servicio.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/** Administración (RF-05 a RF-12). Solo ADMIN (SecurityConfig). */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UsuarioRepository usuarios;
    private final AsignaturaRepository materias;
    private final GrupoRepository grupos;
    private final CargaAcademicaRepository cargas;
    private final MatriculaEstudianteRepository matriculas;
    private final UsuarioService usuarioService;

    public AdminController(UsuarioRepository usuarios, AsignaturaRepository materias, GrupoRepository grupos,
                           CargaAcademicaRepository cargas, MatriculaEstudianteRepository matriculas,
                           UsuarioService usuarioService) {
        this.usuarios = usuarios; this.materias = materias; this.grupos = grupos;
        this.cargas = cargas; this.matriculas = matriculas; this.usuarioService = usuarioService;
    }

    // ---- Usuarios (RF-05 a RF-08) ----
    @GetMapping("/usuarios")
    public String usuarios(@RequestParam(required = false) String rol,
                            @RequestParam(required = false) String estado, Model model) {
        // Filtro por rol y estado (RF-08)
        List<Usuario> lista;
        Rol rolFiltro = rol == null || rol.isBlank() ? null : Rol.valueOf(rol);
        Boolean activoFiltro = estado == null || estado.isBlank() ? null : estado.equalsIgnoreCase("activo");
        if (rolFiltro != null && activoFiltro != null) lista = usuarios.findByRolAndActivo(rolFiltro, activoFiltro);
        else if (rolFiltro != null) lista = usuarios.findByRol(rolFiltro);
        else if (activoFiltro != null) lista = usuarios.findByActivo(activoFiltro);
        else lista = usuarios.findAll();
        model.addAttribute("lista", lista);
        model.addAttribute("roles", Rol.values());
        model.addAttribute("rolSel", rol);
        model.addAttribute("estadoSel", estado);
        return "admin/usuarios";
    }

    @GetMapping("/usuarios/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", Rol.values());
        return "admin/usuario-form";
    }

    @GetMapping("/usuarios/{id}")
    public String editarUsuario(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", usuarios.findById(id).orElseThrow());
        model.addAttribute("roles", Rol.values());
        return "admin/usuario-form";
    }

    @PostMapping("/usuarios")
    public String guardarUsuario(@Valid Usuario usuario, BindingResult errores,
                                 @RequestParam(defaultValue = "acadex123") String contraseniaTemporal,
                                 RedirectAttributes ra) {
        if (errores.hasErrors()) return "admin/usuario-form";
        try {
            if (usuario.getId() == null) {
                usuarioService.registrar(usuario, contraseniaTemporal);
            } else {
                Usuario actual = usuarios.findById(usuario.getId()).orElseThrow();
                var correoOtro = usuarios.findByCorreo(usuario.getCorreo());
                if (correoOtro.isPresent() && !correoOtro.get().getId().equals(actual.getId())) {
                    ra.addFlashAttribute("error", "Ese correo ya lo usa otro usuario");
                    return "redirect:/admin/usuarios/" + actual.getId();
                }
                var docOtro = usuarios.findByDocumento(usuario.getDocumento());
                if (docOtro.isPresent() && !docOtro.get().getId().equals(actual.getId())) {
                    ra.addFlashAttribute("error", "Ese documento ya lo usa otro usuario");
                    return "redirect:/admin/usuarios/" + actual.getId();
                }
                actual.setDocumento(usuario.getDocumento()); actual.setNombre(usuario.getNombre());
                actual.setApellido(usuario.getApellido()); actual.setCorreo(usuario.getCorreo());
                actual.setRol(usuario.getRol());
                usuarios.save(actual);
            }
            ra.addFlashAttribute("mensaje", "Usuario guardado correctamente");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/usuarios";
    }

    @PostMapping("/usuarios/{id}/inactivar")
    public String inactivar(@PathVariable Long id, RedirectAttributes ra) {
        usuarioService.inactivar(id);
        ra.addFlashAttribute("mensaje", "Usuario inactivado correctamente (ya no puede iniciar sesión)");
        return "redirect:/admin/usuarios";
    }

    @PostMapping("/usuarios/{id}/reactivar")
    public String reactivar(@PathVariable Long id, RedirectAttributes ra) {
        usuarioService.reactivar(id);
        ra.addFlashAttribute("mensaje", "Usuario reactivado correctamente");
        return "redirect:/admin/usuarios";
    }

    // ---- Asignaturas (RF-09) ----
    @GetMapping("/materias")
    public String materias(Model model) {
        model.addAttribute("lista", materias.findAll());
        model.addAttribute("nueva", new Asignatura());
        return "admin/materias";
    }

    @GetMapping("/materias/{id}/editar")
    public String editarMateria(@PathVariable Long id, Model model) {
        model.addAttribute("lista", materias.findAll());
        model.addAttribute("nueva", materias.findById(id).orElseThrow());
        return "admin/materias";
    }

    @PostMapping("/materias")
    public String guardarMateria(@Valid Asignatura materia, BindingResult errores, RedirectAttributes ra) {
        if (errores.hasErrors()) { ra.addFlashAttribute("error", "Datos de la materia inválidos"); return "redirect:/admin/materias"; }
        var existente = materias.findByNombreMateria(materia.getNombreMateria());
        if (existente.isPresent() && !existente.get().getId().equals(materia.getId())) {
            ra.addFlashAttribute("error", "Ya existe una asignatura con ese nombre");
            return "redirect:/admin/materias";
        }
        boolean editando = materia.getId() != null;
        if (editando) { // editar (configurar, RF-09)
            Asignatura actual = materias.findById(materia.getId()).orElseThrow();
            actual.setNombreMateria(materia.getNombreMateria()); actual.setDescripcion(materia.getDescripcion());
            materias.save(actual);
        } else materias.save(materia);
        ra.addFlashAttribute("mensaje", editando ? "Asignatura actualizada correctamente" : "Asignatura agregada correctamente");
        return "redirect:/admin/materias";
    }

    // ---- Grupos (RF-10) ----
    @GetMapping("/grupos")
    public String grupos(Model model) {
        model.addAttribute("lista", grupos.findAll());
        model.addAttribute("nuevo", new Grupo());
        return "admin/grupos";
    }

    @GetMapping("/grupos/{id}/editar")
    public String editarGrupo(@PathVariable Long id, Model model) {
        model.addAttribute("lista", grupos.findAll());
        model.addAttribute("nuevo", grupos.findById(id).orElseThrow());
        return "admin/grupos";
    }

    @PostMapping("/grupos")
    public String guardarGrupo(@Valid Grupo grupo, BindingResult errores, RedirectAttributes ra) {
        if (errores.hasErrors()) { ra.addFlashAttribute("error", "Datos del grupo inválidos"); return "redirect:/admin/grupos"; }
        var existente = grupos.findByCodigoFicha(grupo.getCodigoFicha());
        if (existente.isPresent() && !existente.get().getId().equals(grupo.getId())) {
            ra.addFlashAttribute("error", "Ya existe un grupo con ese código de ficha");
            return "redirect:/admin/grupos";
        }
        boolean editando = grupo.getId() != null;
        if (editando) { // editar (configurar, RF-10)
            Grupo actual = grupos.findById(grupo.getId()).orElseThrow();
            actual.setCodigoFicha(grupo.getCodigoFicha()); actual.setNombreGrupo(grupo.getNombreGrupo());
            grupos.save(actual);
        } else grupos.save(grupo);
        ra.addFlashAttribute("mensaje", editando ? "Grupo actualizado correctamente" : "Grupo agregado correctamente");
        return "redirect:/admin/grupos";
    }

    // ---- Matrículas (RF-11) ----
    @GetMapping("/matriculas")
    public String matriculas(Model model) {
        model.addAttribute("lista", matriculas.findAll());
        model.addAttribute("estudiantes", usuarios.findByRol(Rol.ESTUDIANTE));
        model.addAttribute("grupos", grupos.findAll());
        return "admin/matriculas";
    }

    @PostMapping("/matriculas")
    public String guardarMatricula(@RequestParam Long estudianteId, @RequestParam Long grupoId, RedirectAttributes ra) {
        if (matriculas.existsByEstudianteIdAndGrupoId(estudianteId, grupoId)) {
            ra.addFlashAttribute("error", "Ese estudiante ya está matriculado en ese grupo (RN-12)");
        } else {
            matriculas.save(new MatriculaEstudiante(
                usuarios.findById(estudianteId).orElseThrow(), grupos.findById(grupoId).orElseThrow()));
            ra.addFlashAttribute("mensaje", "Estudiante matriculado correctamente");
        }
        return "redirect:/admin/matriculas";
    }

    // ---- Carga académica (RF-12) ----
    @GetMapping("/carga-academica")
    public String carga(Model model) {
        model.addAttribute("lista", cargas.findAll());
        model.addAttribute("instructores", usuarios.findByRol(Rol.INSTRUCTOR));
        model.addAttribute("materias", materias.findAll());
        model.addAttribute("grupos", grupos.findAll());
        return "admin/carga";
    }

    @PostMapping("/carga-academica")
    public String guardarCarga(@RequestParam Long instructorId, @RequestParam Long materiaId,
                               @RequestParam Long grupoId, RedirectAttributes ra) {
        CargaAcademica nueva = new CargaAcademica(
            usuarios.findById(instructorId).orElseThrow(),
            materias.findById(materiaId).orElseThrow(),
            grupos.findById(grupoId).orElseThrow());
        boolean duplicada = cargas.findAll().stream().anyMatch(c ->
            c.getInstructor().getId().equals(instructorId) && c.getMateria().getId().equals(materiaId)
            && c.getGrupo().getId().equals(grupoId));
        if (duplicada) { ra.addFlashAttribute("error", "Esa carga académica ya existe"); }
        else { cargas.save(nueva); ra.addFlashAttribute("mensaje", "Carga académica asignada correctamente"); }
        return "redirect:/admin/carga-academica";
    }
}
