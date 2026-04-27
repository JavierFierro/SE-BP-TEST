package bp.se.prueba.infrastructure.input.adapter.rest.impl;

import bp.se.prueba.application.port.input.MovimientoInputPort;
import bp.se.prueba.domain.models.MovimientoDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("movimientos")
public class MovimientoController {

    private final MovimientoInputPort movimientoInputPort;

    @GetMapping()
    public ResponseEntity<List<MovimientoEntity>> getAllMovimientos() {
        return ResponseEntity.ok(movimientoInputPort.findAllMovimientos());
    }

    @GetMapping("/cuenta/{id_cuenta}")
    public ResponseEntity<List<MovimientoEntity>> getMovimientosByCuentaId(
            @PathVariable("id_cuenta") UUID idCuenta) {
        return ResponseEntity.ok(movimientoInputPort.findMovimientosByCuentaId(idCuenta));
    }

    @GetMapping("/cuenta/numero/{numero_cuenta}")
    public ResponseEntity<List<MovimientoEntity>> getMovimientosByNumeroCuenta(
            @PathVariable("numero_cuenta") String numeroCuenta) {
        return ResponseEntity.ok(movimientoInputPort.findMovimientosByNumeroCuenta(numeroCuenta));
    }

    @PostMapping()
    public ResponseEntity<Void> saveMovimiento(@Valid @RequestBody MovimientoDto movimientoDto) {
        movimientoInputPort.saveMovimiento(movimientoDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id_movimiento}")
    public ResponseEntity<MovimientoEntity> updateMovimiento(
            @PathVariable("id_movimiento") UUID idMovimiento,
            @Valid @RequestBody MovimientoDto movimientoDto) {
        return ResponseEntity.ok(movimientoInputPort.updateMovimiento(idMovimiento, movimientoDto));
    }

    @DeleteMapping("/{id_movimiento}")
    public ResponseEntity<Void> deleteMovimiento(@PathVariable("id_movimiento") UUID idMovimiento) {
        movimientoInputPort.deleteMovimiento(idMovimiento);
        return ResponseEntity.noContent().build();
    }
}