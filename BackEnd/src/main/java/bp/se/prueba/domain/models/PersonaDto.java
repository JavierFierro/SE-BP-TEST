package bp.se.prueba.domain.models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PersonaDto {

    @NotNull
    @NotEmpty
    private String nombre;

    @NotNull
    @NotEmpty
    private String genero;

    @NotNull
    @NotEmpty
    private String edad;

    @NotNull
    @NotEmpty
    private String identificacion;

    @NotNull
    @NotEmpty
    private String direccion;

    @NotNull
    @NotEmpty
    private String telefono;
}
