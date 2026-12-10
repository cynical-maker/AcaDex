package co.edu.sena.adso.acadex.config;

import co.edu.sena.adso.acadex.modelo.Usuario;
import co.edu.sena.adso.acadex.repositorio.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

/** Expone el usuario logueado a todas las vistas (menú por rol, RF-02). */
@ControllerAdvice
public class UsuarioActualAdvice {

    private final UsuarioRepository usuarios;

    public UsuarioActualAdvice(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @ModelAttribute("usuarioActual")
    public Usuario usuarioActual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return null;
        }
        return usuarios.findByCorreo(auth.getName()).orElse(null);
    }
}
