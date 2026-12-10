package co.edu.sena.adso.acadex.repositorio;

import co.edu.sena.adso.acadex.modelo.Foro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ForoRepository extends JpaRepository<Foro, Long> {
    List<Foro> findByCargaId(Long cargaId);
    List<Foro> findAllByOrderByFechaLimiteDesc();
}
