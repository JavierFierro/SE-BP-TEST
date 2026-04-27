package bp.se.prueba.application.port.input;

import bp.se.prueba.domain.models.CuentaDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;

import java.util.List;
import java.util.UUID;

public interface CuentaInputPort {

    List<CuentaEntity> findAllCuentas();

    List<CuentaEntity> findCuentasByClienteId(UUID idCliente);

    List<CuentaEntity> findCuentasByClienteIdentificacion(String identificacion);

    CuentaEntity saveCuenta(CuentaDto cuentaDto);

    CuentaEntity updateCuenta(UUID idCuenta, CuentaDto cuentaDto);

    void deleteCuenta(UUID idCuenta);
}