package bp.se.prueba.application.port.input;

import bp.se.prueba.domain.models.ReporteDataDto;
import bp.se.prueba.domain.models.ReporteResponseDto;

import java.time.LocalDate;

public interface ReporteInputPort {

    ReporteResponseDto generateMovimientosReporte(
            String identificacion, LocalDate startDate, LocalDate endDate);

    ReporteDataDto findMovimientosReporteData(
            String identificacion, LocalDate startDate, LocalDate endDate);
}