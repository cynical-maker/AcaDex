package co.edu.sena.adso.acadex.config;

import co.edu.sena.adso.acadex.modelo.Usuario;
import co.edu.sena.adso.acadex.repositorio.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/** Usuarios de la BD (tabla usuarios). Login por correo. */
@Service
public class AcadexUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarios;

    public AcadexUserDetailsService(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) {
        Usuario u = usuarios.findByCorreo(correo)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario o contraseña incorrectos"));
        boolean activo = u.isActivo(); // RN-02: inactivo no puede iniciar sesión
        return User.withUsername(u.getCorreo())
            .password(u.getContraseniaHash())
            .disabled(!activo)
            .roles(u.getRol().name())
            .build();
    }
}
