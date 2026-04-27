package bp.se.prueba.application.service;

import bp.se.prueba.application.port.input.CuentaInputPort;
import bp.se.prueba.application.port.output.CuentaOutputPort;
import bp.se.prueba.domain.models.CuentaDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CuentaServiceImpl implements CuentaInputPort {

    private final CuentaOutputPort cuentaOutputPort;

    @Override
    public List<CuentaEntity> findAllCuentas() {
        return cuentaOutputPort.findAll();
    }

    @Override
    public List<CuentaEntity> findCuentasByClienteId(UUID idCliente) {
        return cuentaOutputPort.findByClienteId(idCliente);
    }

    @Override
    public List<CuentaEntity> findCuentasByClienteIdentificacion(String identificacion) {
        return cuentaOutputPort.findByClienteIdentificacion(identificacion);
    }

    @Override
    public CuentaEntity saveCuenta(CuentaDto cuentaDto) {
        return cuentaOutputPort.saveCuenta(cuentaDto);
    }

    @Override
    public CuentaEntity updateCuenta(UUID idCuenta, CuentaDto cuentaDto) {
        return cuentaOutputPort.updateCuenta(idCuenta, cuentaDto);
    }

    @Override
    public void deleteCuenta(UUID idCuenta) {
        cuentaOutputPort.deleteCuenta(idCuenta);
    }
}