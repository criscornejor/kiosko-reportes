package cl.kiosko.ms_reportes.DTO;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ExceptionDTO {
    private HttpStatus status;
    private String message;
    private LocalDateTime timestamp;

    public ExceptionDTO(HttpStatus status, Exception exception) {
        this.status = status;
        this.message = exception.getMessage();
        this.timestamp = LocalDateTime.now();
    }
}
