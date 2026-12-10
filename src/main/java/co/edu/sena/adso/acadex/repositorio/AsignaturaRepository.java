package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AsignaturaRepository extends JpaRepository<Asignatura, Long> {
    Optional<Asignatura> findByNombreMateria(String nombreMateria);
}
