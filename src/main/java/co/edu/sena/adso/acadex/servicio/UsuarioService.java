package co.edu.sena.adso.acadex.servicio;

import co.edu.sena.adso.acadex.modelo.Usuario;
import co.edu.sena.adso.acadex.repositorio.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Registro/actualización/inactivación de usuarios (RF-05 a RF-08, RN-02). */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarios;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarios, PasswordEncoder passwordEncoder) {
        this.usuarios = usuarios;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Usuario registrar(Usuario nuevo, String contraseniaTemporal) {
        if (usuarios.existsByCorreo(nuevo.getCorreo())) {
            throw new IllegalArgumentException("El correo ya está registrado: " + nuevo.getCorreo());
        }
        if (usuarios.existsByDocumento(nuevo.getDocumento())) {
            throw new IllegalArgumentException("El documento ya está registrado: " + nuevo.getDocumento());
        }
        nuevo.setContraseniaHash(passwordEncoder.encode(contraseniaTemporal));
        nuevo.setActivo(true);
        return usuarios.save(nuevo);
    }

    @Transactional
    public void inactivar(Long id) {
        Usuario u = usuarios.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario no existe: " + id));
        u.setActivo(false); // RN-02: nunca se borra, se conserva el historial
    }

    @Transactional
    public void reactivar(Long id) {
        Usuario u = usuarios.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario no existe: " + id));
        u.setActivo(true);
    }
}
