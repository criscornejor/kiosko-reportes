package cl.kiosko.ms_reportes.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReporteResponseDTO {
    private Long id;
    private String tipoReporte;
    private Date fechaGeneracion;
    private String urlArchivoGenerado;
}
