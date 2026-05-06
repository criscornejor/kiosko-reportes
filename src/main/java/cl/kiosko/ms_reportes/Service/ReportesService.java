package cl.kiosko.ms_reportes.Service;

import cl.kiosko.ms_reportes.DTO.ReporteRequestDTO;
import cl.kiosko.ms_reportes.DTO.ReporteResponseDTO;
import cl.kiosko.ms_reportes.Exception.ReporteNoEncontradoException;
import cl.kiosko.ms_reportes.Model.Reporte;
import cl.kiosko.ms_reportes.Repository.ReporteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportesService {

    private final ReporteRepository reporteRepository;

    @Transactional(readOnly = true)
    public Page<ReporteResponseDTO> obtenerReportes(Pageable pageable) {
        log.info("Obteniendo lista de reportes (paginada)");
        return reporteRepository.findAll(pageable).map(this::mapToResponseDTO);
    }

    @Transactional(readOnly = true)
    public ReporteResponseDTO obtenerReportePorId(Long id) {
        log.info("Buscando reporte con ID: {}", id);
        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new ReporteNoEncontradoException("Reporte no encontrado con id: " + id));
        return mapToResponseDTO(reporte);
    }

    @Transactional
    public ReporteResponseDTO crearReporte(ReporteRequestDTO requestDTO) {
        log.info("Iniciando creación de reporte tipo: {}", requestDTO.getTipoReporte());
        Reporte reporte = new Reporte();
        reporte.setTipoReporte(requestDTO.getTipoReporte());
        reporte.setUrlArchivoGenerado(requestDTO.getUrlArchivoGenerado());
        reporte.setFechaGeneracion(new Date());

        Reporte guardado = reporteRepository.save(reporte);
        log.info("Reporte creado exitosamente con ID: {}", guardado.getId());
        return mapToResponseDTO(guardado);
    }

    @Transactional
    public ReporteResponseDTO actualizarReporte(Long id, ReporteRequestDTO requestDTO) {
        log.info("Actualizando reporte con ID: {}", id);
        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new ReporteNoEncontradoException("Reporte no encontrado con id: " + id));

        reporte.setTipoReporte(requestDTO.getTipoReporte());
        reporte.setUrlArchivoGenerado(requestDTO.getUrlArchivoGenerado());

        Reporte actualizado = reporteRepository.save(reporte);
        log.info("Reporte ID {} actualizado exitosamente", id);
        return mapToResponseDTO(actualizado);
    }

    @Transactional
    public void eliminarReporte(Long id) {
        log.info("Eliminando reporte con ID: {}", id);
        if (!reporteRepository.existsById(id)) {
            log.error("Fallo al eliminar: Reporte ID {} no existe", id);
            throw new ReporteNoEncontradoException("Reporte no encontrado con id: " + id);
        }
        reporteRepository.deleteById(id);
        log.info("Reporte ID {} eliminado", id);
    }

    private ReporteResponseDTO mapToResponseDTO(Reporte reporte) {
        return new ReporteResponseDTO(
                reporte.getId(),
                reporte.getTipoReporte(),
                reporte.getFechaGeneracion(),
                reporte.getUrlArchivoGenerado()
        );
    }
}
