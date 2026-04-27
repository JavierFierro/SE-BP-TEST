package bp.se.prueba.application.port.output;

import bp.se.prueba.domain.models.MovimientoDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MovimientoOutputPort {

    List<MovimientoEntity> findAll();

    List<MovimientoEntity> findByCuentaId(UUID idCuenta);

    List<MovimientoEntity> findByNumeroCuenta(String numeroCuenta);

    Optional<MovimientoEntity> findLatestByCuenta(UUID idCuenta);

    Double sumDebitByClienteForDate(UUID idCliente, LocalDate date);

    MovimientoEntity saveMovimiento(MovimientoDto movimientoDto, Double saldo);

    MovimientoEntity updateMovimiento(UUID idMovimiento, MovimientoDto movimientoDto);

    void deleteMovimiento(UUID idMovimiento);
}