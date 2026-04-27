package bp.se.prueba.domain.models;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ReporteMovimientoDto {

    private String tipo_movimiento;
    private Double valor;
    private Double saldo;
    private LocalDateTime createdDate;
}