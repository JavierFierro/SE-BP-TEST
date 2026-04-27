package bp.se.prueba.application.port.input;

import bp.se.prueba.domain.models.MovimientoDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;

import java.util.List;
import java.util.UUID;

public interface MovimientoInputPort {

    List<MovimientoEntity> findAllMovimientos();

    List<MovimientoEntity> findMovimientosByCuentaId(UUID idCuenta);

    List<MovimientoEntity> findMovimientosByNumeroCuenta(String numeroCuenta);

    MovimientoEntity saveMovimiento(MovimientoDto movimientoDto);

    MovimientoEntity updateMovimiento(UUID idMovimiento, MovimientoDto movimientoDto);

    void deleteMovimiento(UUID idMovimiento);
}