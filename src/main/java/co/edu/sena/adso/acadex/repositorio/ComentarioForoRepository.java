package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.ComentarioForo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ComentarioForoRepository extends JpaRepository<ComentarioForo, Long> {
    List<ComentarioForo> findByForoIdOrderByFechaPublicacionAsc(Long foroId);
}
