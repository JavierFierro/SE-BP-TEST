package bp.se.prueba.domain.models;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ClienteDto extends PersonaDto {

    @NotNull
    private String contrasena;

    @NotNull
    private Boolean estado;
}
