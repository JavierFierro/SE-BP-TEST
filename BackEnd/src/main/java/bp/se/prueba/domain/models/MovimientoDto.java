package bp.se.prueba.domain.models;

import bp.se.prueba.domain.enums.TipoMovimientoEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class MovimientoDto {

    @NotNull
    private TipoMovimientoEnum tipo_movimiento;

    @NotNull
    private Double valor;

    @NotNull
    private UUID id_cuenta;
}