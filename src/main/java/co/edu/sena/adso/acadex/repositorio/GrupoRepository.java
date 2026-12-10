package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GrupoRepository extends JpaRepository<Grupo, Long> {
    Optional<Grupo> findByCodigoFicha(String codigoFicha);
}
