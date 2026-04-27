package bp.se.prueba.infrastructure.output.adapter;

import bp.se.prueba.application.port.output.CuentaOutputPort;
import bp.se.prueba.domain.models.CuentaDto;
import bp.se.prueba.infrastructure.output.adapter.repository.CuentaRepository;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class CuentaAdapter implements CuentaOutputPort {

    private final CuentaRepository cuentaRepository;

    @Override
    public List<CuentaEntity> findAll() {
        return cuentaRepository.findAllByIsDeletedFalse();
    }

    @Override
    public List<CuentaEntity> findByClienteId(UUID idCliente) {
        return cuentaRepository.findByIdCliente(idCliente);
    }

    @Override
    public List<CuentaEntity> findByClienteIdentificacion(String identificacion) {
        return cuentaRepository.findByClienteIdentificacion(identificacion);
    }

    @Override
    public Optional<CuentaEntity> findById(UUID idCuenta) {
        return cuentaRepository.findById(idCuenta)
                .filter(c -> !Boolean.TRUE.equals(c.getIsDeleted()));
    }

    @Override
    @Transactional
    public CuentaEntity saveCuenta(CuentaDto cuentaDto) {
        return cuentaRepository.save(buildCuentaEntity(cuentaDto));
    }

    @Override
    @Transactional
    public CuentaEntity updateCuenta(UUID idCuenta, CuentaDto cuentaDto) {
        CuentaEntity existingCuenta = findActiveOrThrow(idCuenta);
        existingCuenta.setNumero_cuenta(cuentaDto.getNumero_cuenta());
        existingCuenta.setTipo_cuenta(cuentaDto.getTipo_cuenta().getValue());
        existingCuenta.setSaldo_inicial(cuentaDto.getSaldo_inicial());
        existingCuenta.setEstado(cuentaDto.getEstado());
        return cuentaRepository.save(existingCuenta);
    }

    @Override
    @Transactional
    public void deleteCuenta(UUID idCuenta) {
        CuentaEntity cuenta = findActiveOrThrow(idCuenta);
        cuenta.setIsDeleted(true);
        cuentaRepository.save(cuenta);
    }

    private CuentaEntity findActiveOrThrow(UUID idCuenta) {
        CuentaEntity cuenta = cuentaRepository.findById(idCuenta)
                .orElseThrow(() -> new EntityNotFoundException("Cuenta not found: " + idCuenta));
        if (Boolean.TRUE.equals(cuenta.getIsDeleted())) {
            throw new EntityNotFoundException("Cuenta not found: " + idCuenta);
        }
        return cuenta;
    }

    private CuentaEntity buildCuentaEntity(CuentaDto cuentaDto) {
        CuentaEntity cuentaEntity = new CuentaEntity();
        cuentaEntity.setNumero_cuenta(cuentaDto.getNumero_cuenta());
        cuentaEntity.setTipo_cuenta(cuentaDto.getTipo_cuenta().getValue());
        cuentaEntity.setSaldo_inicial(cuentaDto.getSaldo_inicial());
        cuentaEntity.setEstado(cuentaDto.getEstado());
        cuentaEntity.setId_cliente(cuentaDto.getId_cliente());
        cuentaEntity.setCreatedDate(LocalDateTime.now());

        System.out.println(cuentaEntity);
        return cuentaEntity;
    }
}