package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.CargaAcademica;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CargaAcademicaRepository extends JpaRepository<CargaAcademica, Long> {
    List<CargaAcademica> findByInstructorId(Long instructorId);
    List<CargaAcademica> findByGrupoId(Long grupoId);
}
