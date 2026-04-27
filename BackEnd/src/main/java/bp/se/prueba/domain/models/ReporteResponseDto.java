package bp.se.prueba.domain.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReporteResponseDto {

    private String nombre;
    private String archivo;
}