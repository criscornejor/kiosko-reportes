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
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("v1/kiosko/reportes")
@RequiredArgsConstructor
public class ControllerReportes {

    private final ReportesService reportesService;

    @PostMapping
    public ResponseEntity<ReporteResponseDTO> crearReporte(@Valid @RequestBody ReporteRequestDTO requestDTO) {
        ReporteResponseDTO response = reportesService.crearReporte(requestDTO);
        response.add(linkTo(methodOn(ControllerReportes.class).obtenerReportePorId(response.getId())).withSelfRel());
        response.add(linkTo(methodOn(ControllerReportes.class).obtenerReportes(null)).withRel("reportes"));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<ReporteResponseDTO>> obtenerReportes(Pageable pageable) {
        Page<ReporteResponseDTO> reportes = reportesService.obtenerReportes(pageable);
        reportes.forEach(reporte -> 
            reporte.add(linkTo(methodOn(ControllerReportes.class).obtenerReportePorId(reporte.getId())).withSelfRel())
        );
        return ResponseEntity.ok(reportes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> obtenerReportePorId(@PathVariable Long id) {
        ReporteResponseDTO response = reportesService.obtenerReportePorId(id);
        response.add(linkTo(methodOn(ControllerReportes.class).obtenerReportePorId(id)).withSelfRel());
        response.add(linkTo(methodOn(ControllerReportes.class).obtenerReportes(null)).withRel("reportes"));
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReporteResponseDTO> actualizarReporte(@PathVariable Long id, @Valid @RequestBody ReporteRequestDTO requestDTO) {
        ReporteResponseDTO response = reportesService.actualizarReporte(id, requestDTO);
        response.add(linkTo(methodOn(ControllerReportes.class).obtenerReportePorId(id)).withSelfRel());
        response.add(linkTo(methodOn(ControllerReportes.class).obtenerReportes(null)).withRel("reportes"));
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReporte(@PathVariable Long id) {
        reportesService.eliminarReporte(id);
        return ResponseEntity.noContent().build();
    }
}
