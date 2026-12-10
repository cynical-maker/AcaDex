package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {
    List<Calificacion> findByCargaId(Long cargaId);
    List<Calificacion> findByMatriculaId(Long matriculaId);
    Optional<Calificacion> findByMatriculaIdAndCargaId(Long matriculaId, Long cargaId);
}
