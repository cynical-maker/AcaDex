package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.MatriculaEstudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface MatriculaEstudianteRepository extends JpaRepository<MatriculaEstudiante, Long> {
    List<MatriculaEstudiante> findByGrupoId(Long grupoId);
    List<MatriculaEstudiante> findByEstudianteId(Long estudianteId);
    Optional<MatriculaEstudiante> findByEstudianteIdAndGrupoId(Long estudianteId, Long grupoId);
    boolean existsByEstudianteIdAndGrupoId(Long estudianteId, Long grupoId);
}
