package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.Asistencia;
import co.edu.sena.adso.acadex.modelo.EstadoAsistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
    List<Asistencia> findByCargaId(Long cargaId);
    List<Asistencia> findByMatriculaId(Long matriculaId);
    Optional<Asistencia> findByMatriculaIdAndCargaIdAndFecha(Long matriculaId, Long cargaId, LocalDate fecha);
    long countByMatriculaIdAndCargaId(Long matriculaId, Long cargaId);
    long countByMatriculaIdAndCargaIdAndEstado(Long matriculaId, Long cargaId, EstadoAsistencia estado);
}
