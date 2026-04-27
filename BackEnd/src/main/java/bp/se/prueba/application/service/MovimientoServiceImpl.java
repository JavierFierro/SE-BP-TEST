package bp.se.prueba.application.service;

import bp.se.prueba.application.port.input.MovimientoInputPort;
import bp.se.prueba.application.port.output.CuentaOutputPort;
import bp.se.prueba.application.port.output.MovimientoOutputPort;
import bp.se.prueba.domain.enums.TipoMovimientoEnum;
import bp.se.prueba.domain.models.MovimientoDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class MovimientoServiceImpl implements MovimientoInputPort {

    private final MovimientoOutputPort movimientoOutputPort;
    private final CuentaOutputPort cuentaOutputPort;

    @Value("${config.movimiento.limit}")
    private Double dailyDebitLimit;

    @Override
    public List<MovimientoEntity> findAllMovimientos() {
        return movimientoOutputPort.findAll();
    }

    @Override
    public List<MovimientoEntity> findMovimientosByCuentaId(UUID idCuenta) {
        return movimientoOutputPort.findByCuentaId(idCuenta);
    }

    @Override
    public List<MovimientoEntity> findMovimientosByNumeroCuenta(String numeroCuenta) {
        return movimientoOutputPort.findByNumeroCuenta(numeroCuenta);
    }

    @Override
    public MovimientoEntity saveMovimiento(MovimientoDto movimientoDto) {
        if (movimientoDto.getTipo_movimiento() == TipoMovimientoEnum.DEBITO) {
            validateDailyDebitLimit(movimientoDto);
        }
        Double previousSaldo = resolvePreviousSaldo(movimientoDto.getId_cuenta());
        Double newSaldo = computeNewSaldo(movimientoDto, previousSaldo);
        return movimientoOutputPort.saveMovimiento(movimientoDto, newSaldo);
    }

    private void validateDailyDebitLimit(MovimientoDto movimientoDto) {
        UUID idCliente = cuentaOutputPort.findById(movimientoDto.getId_cuenta())
                .map(CuentaEntity::getId_cliente)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cuenta not found: " + movimientoDto.getId_cuenta()));
        Double currentTotal = movimientoOutputPort.sumDebitByClienteForDate(idCliente, LocalDate.now());
        Double newDebit = Math.abs(movimientoDto.getValor());
        if (currentTotal + newDebit > dailyDebitLimit) {
            throw new IllegalArgumentException("Cupo diario de débito excedido");
        }
    }

    private Double resolvePreviousSaldo(UUID idCuenta) {
        return movimientoOutputPort.findLatestByCuenta(idCuenta)
                .map(MovimientoEntity::getSaldo)
                .orElseGet(() -> cuentaOutputPort.findById(idCuenta)
                        .map(CuentaEntity::getSaldo_inicial)
                        .orElseThrow(() -> new EntityNotFoundException("Cuenta not found: " + idCuenta)));
    }

    private Double computeNewSaldo(MovimientoDto movimientoDto, Double previousSaldo) {
        if (movimientoDto.getTipo_movimiento() == TipoMovimientoEnum.DEBITO) {
            if (movimientoDto.getValor() > previousSaldo) {
                throw new IllegalArgumentException("Saldo no disponible");
            }
            return previousSaldo - movimientoDto.getValor();
        }
        return previousSaldo + movimientoDto.getValor();
    }

    @Override
    public MovimientoEntity updateMovimiento(UUID idMovimiento, MovimientoDto movimientoDto) {
        return movimientoOutputPort.updateMovimiento(idMovimiento, movimientoDto);
    }

    @Override
    public void deleteMovimiento(UUID idMovimiento) {
        movimientoOutputPort.deleteMovimiento(idMovimiento);
    }
}