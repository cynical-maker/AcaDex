package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.Rol;
import co.edu.sena.adso.acadex.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
    boolean existsByDocumento(String documento);
    List<Usuario> findByRol(Rol rol);
    List<Usuario> findByRolAndActivo(Rol rol, boolean activo);
    List<Usuario> findByActivo(boolean activo);
    Optional<Usuario> findByDocumento(String documento);
}
