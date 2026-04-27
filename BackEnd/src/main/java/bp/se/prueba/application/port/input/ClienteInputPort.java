package bp.se.prueba.application.port.input;

import bp.se.prueba.domain.models.ClienteDto;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;

import java.util.List;
import java.util.UUID;

public interface ClienteInputPort {

    List<ClienteEntity> findAllClientes();

    ClienteEntity findClienteByIdentificacion(String identificacion);

    ClienteEntity saveCliente(ClienteDto clienteDto);

    ClienteEntity updateCliente(UUID idCliente, ClienteDto clienteDto);

    void deleteCliente(UUID idCliente);
}