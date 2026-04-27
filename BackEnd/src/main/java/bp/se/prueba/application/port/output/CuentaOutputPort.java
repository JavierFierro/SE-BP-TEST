package bp.se.prueba.application.port.output;

import bp.se.prueba.domain.models.CuentaDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CuentaOutputPort {

    List<CuentaEntity> findAll();

    List<CuentaEntity> findByClienteId(UUID idCliente);

    List<CuentaEntity> findByClienteIdentificacion(String identificacion);

    Optional<CuentaEntity> findById(UUID idCuenta);

    CuentaEntity saveCuenta(CuentaDto cuentaDto);

    CuentaEntity updateCuenta(UUID idCuenta, CuentaDto cuentaDto);

    void deleteCuenta(UUID idCuenta);
}