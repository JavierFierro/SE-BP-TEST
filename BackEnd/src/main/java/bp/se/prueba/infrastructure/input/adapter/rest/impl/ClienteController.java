package bp.se.prueba.infrastructure.input.adapter.rest.impl;

import bp.se.prueba.application.port.input.ClienteInputPort;
import bp.se.prueba.domain.models.ClienteDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;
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
@RequestMapping("clientes")
public class ClienteController {

    private final ClienteInputPort clienteInputPort;

    @GetMapping()
    public ResponseEntity<List<ClienteEntity>> getAllClientes() {
        return ResponseEntity.ok(clienteInputPort.findAllClientes());
    }

    @GetMapping("/identificacion/{identificacion}")
    public ResponseEntity<ClienteEntity> getClienteByIdentificacion(
            @PathVariable("identificacion") String identificacion) {
        return ResponseEntity.ok(clienteInputPort.findClienteByIdentificacion(identificacion));
    }

    @PostMapping()
    public ResponseEntity<Void> saveCliente(@Valid @RequestBody ClienteDto clienteDto) {
        clienteInputPort.saveCliente(clienteDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id_cliente}")
    public ResponseEntity<ClienteEntity> updateCliente(
            @PathVariable("id_cliente") UUID idCliente,
            @Valid @RequestBody ClienteDto clienteDto) {
        return ResponseEntity.ok(clienteInputPort.updateCliente(idCliente, clienteDto));
    }

    @DeleteMapping("/{id_cliente}")
    public ResponseEntity<Void> deleteCliente(@PathVariable("id_cliente") UUID idCliente) {
        clienteInputPort.deleteCliente(idCliente);
        return ResponseEntity.noContent().build();
    }
}