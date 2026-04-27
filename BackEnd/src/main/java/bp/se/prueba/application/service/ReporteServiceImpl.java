package bp.se.prueba.application.service;

import bp.se.prueba.application.port.input.ReporteInputPort;
import bp.se.prueba.application.port.output.ClienteOutputPort;
import bp.se.prueba.application.port.output.ReporteOutputPort;
import bp.se.prueba.domain.models.ReporteClienteDto;
import bp.se.prueba.domain.models.ReporteCuentaDto;
import bp.se.prueba.domain.models.ReporteDataDto;
import bp.se.prueba.domain.models.ReporteMovimientoDto;
import bp.se.prueba.domain.models.ReporteResponseDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReporteServiceImpl implements ReporteInputPort {

    private final ReporteOutputPort reporteOutputPort;
    private final ClienteOutputPort clienteOutputPort;

    @Override
    public ReporteResponseDto generateMovimientosReporte(
            String identificacion, LocalDate startDate, LocalDate endDate) {
        ClienteEntity cliente = clienteOutputPort.findByIdentificacion(identificacion);
        List<MovimientoEntity> movimientos = reporteOutputPort
                .findMovimientosByClienteAndDateRange(identificacion, startDate, endDate);
        byte[] pdfBytes = reporteOutputPort.generateMovimientosPdf(cliente, movimientos, startDate, endDate);
        return ReporteResponseDto.builder()
                .nombre("reporte_movimientos_" + identificacion)
                .archivo(Base64.getEncoder().encodeToString(pdfBytes))
                .build();
    }

    @Override
    public ReporteDataDto findMovimientosReporteData(
            String identificacion, LocalDate startDate, LocalDate endDate) {
        ClienteEntity cliente = clienteOutputPort.findByIdentificacion(identificacion);
        List<MovimientoEntity> movimientos = reporteOutputPort
                .findMovimientosByClienteAndDateRange(identificacion, startDate, endDate);

        Map<UUID, List<MovimientoEntity>> grouped = movimientos.stream()
                .collect(Collectors.groupingBy(
                        m -> m.getCuenta().getId_cuenta(),
                        LinkedHashMap::new,
                        Collectors.toList()));

        List<ReporteCuentaDto> cuentas = grouped.values().stream()
                .map(this::toCuentaDto)
                .collect(Collectors.toList());

        return ReporteDataDto.builder()
                .cliente(toClienteDto(cliente))
                .cuentas(cuentas)
                .build();
    }

    private ReporteClienteDto toClienteDto(ClienteEntity cliente) {
        return ReporteClienteDto.builder()
                .nombre(cliente.getPersona().getNombre())
                .identificacion(cliente.getPersona().getIdentificacion())
                .genero(cliente.getPersona().getGenero())
                .edad(cliente.getPersona().getEdad())
                .direccion(cliente.getPersona().getDireccion())
                .telefono(cliente.getPersona().getTelefono())
                .estado(cliente.getEstado())
                .build();
    }

    private ReporteCuentaDto toCuentaDto(List<MovimientoEntity> group) {
        CuentaEntity cuenta = group.get(0).getCuenta();
        List<ReporteMovimientoDto> movimientos = group.stream()
                .map(this::toMovimientoDto)
                .collect(Collectors.toList());
        return ReporteCuentaDto.builder()
                .numero_cuenta(cuenta.getNumero_cuenta())
                .tipo_cuenta(cuenta.getTipo_cuenta())
                .saldo_inicial(cuenta.getSaldo_inicial())
                .estado(cuenta.getEstado())
                .createdDate(cuenta.getCreatedDate())
                .updatedDate(cuenta.getUpdatedDate())
                .movimientos(movimientos)
                .build();
    }

    private ReporteMovimientoDto toMovimientoDto(MovimientoEntity m) {
        return ReporteMovimientoDto.builder()
                .tipo_movimiento(m.getTipo_movimiento())
                .valor(m.getValor())
                .saldo(m.getSaldo())
                .createdDate(m.getCreatedDate())
                .build();
    }
}