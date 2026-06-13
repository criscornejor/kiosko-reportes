package cl.kiosko.ms_reportes.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
public class ReporteResponseDTO extends RepresentationModel<ReporteResponseDTO> {
    private Long id;
    private String tipoReporte;
    private Date fechaGeneracion;
    private String urlArchivoGenerado;
}
