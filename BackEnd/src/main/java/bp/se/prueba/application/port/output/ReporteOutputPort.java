package bp.se.prueba.application.port.output;

import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;

import java.time.LocalDate;
import java.util.List;

public interface ReporteOutputPort {

    List<MovimientoEntity> findMovimientosByClienteAndDateRange(
            String identificacion, LocalDate startDate, LocalDate endDate);

    byte[] generateMovimientosPdf(
            ClienteEntity cliente,
            List<MovimientoEntity> movimientos,
            LocalDate startDate,
            LocalDate endDate);
}