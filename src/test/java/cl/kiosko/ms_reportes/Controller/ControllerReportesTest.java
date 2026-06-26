package cl.kiosko.ms_reportes.Controller;

import cl.kiosko.ms_reportes.DTO.ReporteRequestDTO;
import cl.kiosko.ms_reportes.DTO.ReporteResponseDTO;
import cl.kiosko.ms_reportes.Service.ReportesService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ControllerReportesTest {

    @Mock
    private ReportesService reportesService;

    @InjectMocks
    private ControllerReportes controller;

    @Test
    void crearReporte_RetornaCreatedConLinks() {
        ReporteRequestDTO request = new ReporteRequestDTO("VENTAS", "http://storage/reporte.pdf");
        when(reportesService.crearReporte(request)).thenReturn(reporteResponse());

        ResponseEntity<ReporteResponseDTO> response = controller.crearReporte(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().hasLink("self"));
    }

    @Test
    void obtenerReportes_RetornaPageConLinks() {
        Page<ReporteResponseDTO> page = new PageImpl<>(List.of(reporteResponse()));
        when(reportesService.obtenerReportes(any(Pageable.class))).thenReturn(page);

        ResponseEntity<Page<ReporteResponseDTO>> response = controller.obtenerReportes(Pageable.unpaged());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getTotalElements());
        assertTrue(response.getBody().getContent().get(0).hasLink("self"));
    }

    @Test
    void eliminarReporte_RetornaNoContent() {
        ResponseEntity<Void> response = controller.eliminarReporte(1L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(reportesService).eliminarReporte(1L);
    }

    private ReporteResponseDTO reporteResponse() {
        return new ReporteResponseDTO(1L, "VENTAS", new Date(), "http://storage/reporte.pdf");
    }
}
