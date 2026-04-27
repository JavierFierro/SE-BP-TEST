package bp.se.prueba.application.service;

import bp.se.prueba.application.port.input.ClienteInputPort;
import bp.se.prueba.application.port.output.ClienteOutputPort;
import bp.se.prueba.domain.models.ClienteDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteInputPort {

    private final ClienteOutputPort clienteOutputPort;

    @Override
    public List<ClienteEntity> findAllClientes() {
        return clienteOutputPort.findAll();
    }

    @Override
    public ClienteEntity findClienteByIdentificacion(String identificacion) {
        return clienteOutputPort.findByIdentificacion(identificacion);
    }

    @Override
    public ClienteEntity saveCliente(ClienteDto clienteDto) {
        return clienteOutputPort.saveCliente(clienteDto);
    }

    @Override
    public ClienteEntity updateCliente(UUID idCliente, ClienteDto clienteDto) {
        return clienteOutputPort.updateCliente(idCliente, clienteDto);
    }

    @Override
    public void deleteCliente(UUID idCliente) {
        clienteOutputPort.deleteCliente(idCliente);
    }
}