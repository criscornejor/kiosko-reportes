package cl.kiosko.ms_reportes.Controller;

import cl.kiosko.ms_reportes.DTO.ReporteRequestDTO;
import cl.kiosko.ms_reportes.DTO.ReporteResponseDTO;
import cl.kiosko.ms_reportes.Service.ReportesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/kiosko/reportes")
@RequiredArgsConstructor
public class ControllerReportes {

    private final ReportesService reportesService;

    @PostMapping
    public ResponseEntity<ReporteResponseDTO> crearReporte(@Valid @RequestBody ReporteRequestDTO requestDTO) {
        return new ResponseEntity<>(reportesService.crearReporte(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<ReporteResponseDTO>> obtenerReportes(Pageable pageable) {
        return ResponseEntity.ok(reportesService.obtenerReportes(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> obtenerReportePorId(@PathVariable Long id) {
        return ResponseEntity.ok(reportesService.obtenerReportePorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> actualizarReporte(@PathVariable Long id, @Valid @RequestBody ReporteRequestDTO requestDTO) {
        return ResponseEntity.ok(reportesService.actualizarReporte(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReporte(@PathVariable Long id) {
        reportesService.eliminarReporte(id);
        return ResponseEntity.noContent().build();
    }
}
