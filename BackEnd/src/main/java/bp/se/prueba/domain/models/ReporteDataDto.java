package bp.se.prueba.domain.models;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ReporteDataDto {

    private ReporteClienteDto cliente;
    private List<ReporteCuentaDto> cuentas;
}