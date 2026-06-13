package cl.kiosko.ms_reportes.Service;

import cl.kiosko.ms_reportes.DTO.ReporteRequestDTO;
import cl.kiosko.ms_reportes.DTO.ReporteResponseDTO;
import cl.kiosko.ms_reportes.Exception.ReporteNoEncontradoException;
import cl.kiosko.ms_reportes.Model.Reporte;
import cl.kiosko.ms_reportes.Repository.ReporteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReportesServiceTest {

    @Mock
    private ReporteRepository reporteRepository;

    @InjectMocks
    private ReportesService reportesService;

    private Reporte reporteMock;

    @BeforeEach
    void setUp() {
        reporteMock = new Reporte();
        reporteMock.setId(1L);
        reporteMock.setTipoReporte("Ventas Semanales");
        reporteMock.setUrlArchivoGenerado("http://storage/reporte-1.pdf");
        reporteMock.setFechaGeneracion(new Date());
    }

    @Test
    void obtenerReportePorId_Exito() {
        // Arrange
        when(reporteRepository.findById(1L)).thenReturn(Optional.of(reporteMock));

        // Act
        ReporteResponseDTO response = reportesService.obtenerReportePorId(1L);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Ventas Semanales", response.getTipoReporte());
        verify(reporteRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerReportePorId_NoEncontrado() {
        // Arrange
        when(reporteRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ReporteNoEncontradoException.class, () -> {
            reportesService.obtenerReportePorId(99L);
        });
        verify(reporteRepository, times(1)).findById(99L);
    }

    @Test
    void crearReporte_Exito() {
        // Arrange
        ReporteRequestDTO request = new ReporteRequestDTO();
        request.setTipoReporte("Inventario Mensual");
        request.setUrlArchivoGenerado("http://storage/inventario-mensual.pdf");

        Reporte guardado = new Reporte();
        guardado.setId(2L);
        guardado.setTipoReporte("Inventario Mensual");
        guardado.setUrlArchivoGenerado("http://storage/inventario-mensual.pdf");
        guardado.setFechaGeneracion(new Date());

        when(reporteRepository.save(any(Reporte.class))).thenReturn(guardado);

        // Act
        ReporteResponseDTO response = reportesService.crearReporte(request);

        // Assert
        assertNotNull(response);
        assertEquals(2L, response.getId());
        assertEquals("Inventario Mensual", response.getTipoReporte());
        verify(reporteRepository, times(1)).save(any(Reporte.class));
    }
}
