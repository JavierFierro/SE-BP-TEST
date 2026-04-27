package bp.se.prueba.infrastructure.input.adapter.rest.impl;

import bp.se.prueba.application.port.input.CuentaInputPort;
import bp.se.prueba.domain.models.CuentaDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;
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
@RequestMapping("cuentas")
public class CuentaController {

    private final CuentaInputPort cuentaInputPort;

    @GetMapping()
    public ResponseEntity<List<CuentaEntity>> getAllCuentas() {
        return ResponseEntity.ok(cuentaInputPort.findAllCuentas());
    }

    @GetMapping("/cliente/{id_cliente}")
    public ResponseEntity<List<CuentaEntity>> getCuentasByClienteId(
            @PathVariable("id_cliente") UUID idCliente) {
        return ResponseEntity.ok(cuentaInputPort.findCuentasByClienteId(idCliente));
    }

    @GetMapping("/cliente/identificacion/{identificacion}")
    public ResponseEntity<List<CuentaEntity>> getCuentasByClienteIdentificacion(
            @PathVariable("identificacion") String identificacion) {
        return ResponseEntity.ok(cuentaInputPort.findCuentasByClienteIdentificacion(identificacion));
    }

    @PostMapping()
    public ResponseEntity<Void> saveCuenta(@Valid @RequestBody CuentaDto cuentaDto) {
        cuentaInputPort.saveCuenta(cuentaDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id_cuenta}")
    public ResponseEntity<CuentaEntity> updateCuenta(
            @PathVariable("id_cuenta") UUID idCuenta,
            @Valid @RequestBody CuentaDto cuentaDto) {
        return ResponseEntity.ok(cuentaInputPort.updateCuenta(idCuenta, cuentaDto));
    }

    @DeleteMapping("/{id_cuenta}")
    public ResponseEntity<Void> deleteCuenta(@PathVariable("id_cuenta") UUID idCuenta) {
        cuentaInputPort.deleteCuenta(idCuenta);
        return ResponseEntity.noContent().build();
    }
}