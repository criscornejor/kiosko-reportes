package cl.kiosko.ms_reportes.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "ReporteGenerado")
public class Reporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    @NotBlank(message = "El tipo de reporte es obligatorio")
    private String tipoReporte;

    @Column(nullable = false)
    @NotNull(message = "La fecha de generación es obligatoria")
    private Date fechaGeneracion;

    @Column(length = 512, nullable = false, unique = true)
    @NotBlank(message = "La URL del archivo generado es obligatoria")
    private String urlArchivoGenerado;
}
