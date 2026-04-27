package bp.se.prueba.infrastructure.output.adapter;

import bp.se.prueba.application.port.output.MovimientoOutputPort;
import bp.se.prueba.domain.enums.TipoMovimientoEnum;
import bp.se.prueba.domain.models.MovimientoDto;
import bp.se.prueba.infrastructure.output.adapter.repository.MovimientoRepository;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class MovimientoAdapter implements MovimientoOutputPort {

    private final MovimientoRepository movimientoRepository;

    @Override
    public List<MovimientoEntity> findAll() {
        return movimientoRepository.findAllByIsDeletedFalse();
    }

    @Override
    public List<MovimientoEntity> findByCuentaId(UUID idCuenta) {
        return movimientoRepository.findByIdCuenta(idCuenta);
    }

    @Override
    public List<MovimientoEntity> findByNumeroCuenta(String numeroCuenta) {
        return movimientoRepository.findByNumeroCuenta(numeroCuenta);
    }

    @Override
    public Optional<MovimientoEntity> findLatestByCuenta(UUID idCuenta) {
        return movimientoRepository.findLatestByIdCuenta(idCuenta);
    }

    @Override
    public Double sumDebitByClienteForDate(UUID idCliente, LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();
        return movimientoRepository.sumDebitByClienteBetween(idCliente, start, end);
    }

    @Override
    @Transactional
    public MovimientoEntity saveMovimiento(MovimientoDto movimientoDto, Double saldo) {
        return movimientoRepository.save(buildMovimientoEntity(movimientoDto, saldo));
    }

    @Override
    @Transactional
    public MovimientoEntity updateMovimiento(UUID idMovimiento, MovimientoDto movimientoDto) {
        MovimientoEntity existingMovimiento = findActiveOrThrow(idMovimiento);
        existingMovimiento.setTipo_movimiento(movimientoDto.getTipo_movimiento().getValue());
        existingMovimiento.setValor(movimientoDto.getValor());
        existingMovimiento.setId_cuenta(movimientoDto.getId_cuenta());
        return movimientoRepository.save(existingMovimiento);
    }

    @Override
    @Transactional
    public void deleteMovimiento(UUID idMovimiento) {
        MovimientoEntity movimiento = findActiveOrThrow(idMovimiento);
        movimiento.setIsDeleted(true);
        movimientoRepository.save(movimiento);
    }

    private MovimientoEntity findActiveOrThrow(UUID idMovimiento) {
        MovimientoEntity movimiento = movimientoRepository.findById(idMovimiento)
                .orElseThrow(() -> new EntityNotFoundException("Movimiento not found: " + idMovimiento));
        if (Boolean.TRUE.equals(movimiento.getIsDeleted())) {
            throw new EntityNotFoundException("Movimiento not found: " + idMovimiento);
        }
        return movimiento;
    }

    private MovimientoEntity buildMovimientoEntity(MovimientoDto movimientoDto, Double saldo) {
        MovimientoEntity movimientoEntity = new MovimientoEntity();
        movimientoEntity.setTipo_movimiento(movimientoDto.getTipo_movimiento().getValue());
        movimientoEntity.setValor(signedValor(movimientoDto));
        movimientoEntity.setSaldo(saldo);
        movimientoEntity.setIsDeleted(false);
        movimientoEntity.setId_cuenta(movimientoDto.getId_cuenta());
        movimientoEntity.setCreatedDate(LocalDateTime.now());
        return movimientoEntity;
    }

    private Double signedValor(MovimientoDto movimientoDto) {
        Double valor = Math.abs(movimientoDto.getValor());
        return movimientoDto.getTipo_movimiento() == TipoMovimientoEnum.DEBITO ? -valor : valor;
    }
}