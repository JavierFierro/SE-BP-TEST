package bp.se.prueba.domain.models;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class ReporteCuentaDto {

    private String numero_cuenta;
    private String tipo_cuenta;
    private Double saldo_inicial;
    private Boolean estado;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private List<ReporteMovimientoDto> movimientos;
}