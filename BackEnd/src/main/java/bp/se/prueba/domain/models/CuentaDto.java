package bp.se.prueba.domain.models;

import bp.se.prueba.domain.enums.TipoCuentaEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class CuentaDto {

    @NotNull
    private String numero_cuenta;

    @NotNull
    private TipoCuentaEnum tipo_cuenta;

    @NotNull
    private Double saldo_inicial;

    @NotNull
    private Boolean estado;

    private UUID id_cliente;
}