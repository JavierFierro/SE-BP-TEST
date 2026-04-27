package bp.se.prueba.domain.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReporteClienteDto {

    private String nombre;
    private String identificacion;
    private String genero;
    private String edad;
    private String direccion;
    private String telefono;
    private Boolean estado;
}