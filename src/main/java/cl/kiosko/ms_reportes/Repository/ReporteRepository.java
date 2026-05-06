package cl.kiosko.ms_reportes.Repository;

import cl.kiosko.ms_reportes.Model.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReporteRepository extends JpaRepository<Reporte, Long> {
}
