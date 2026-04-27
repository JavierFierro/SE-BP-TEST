package bp.se.prueba.infrastructure.output.adapter;

import bp.se.prueba.application.port.output.ClienteOutputPort;
import bp.se.prueba.domain.models.ClienteDto;
import bp.se.prueba.infrastructure.output.adapter.repository.ClienteRepository;
import bp.se.prueba.infrastructure.output.adapter.repository.PersonaRepository;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;
import bp.se.prueba.infrastructure.output.adapter.repository.entity.PersonaEntity;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class ClienteAdapter implements ClienteOutputPort {

    private final ClienteRepository clienteRepository;
    private final PersonaRepository personaRepository;

    @Override
    public List<ClienteEntity> findAll() {
        return clienteRepository.findAllByIsDeletedFalse();
    }

    @Override
    public ClienteEntity findByIdentificacion(String identificacion) {
        return clienteRepository.findByPersonaIdentificacionAndIsDeletedFalse(identificacion)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Cliente not found for identificacion: " + identificacion));
    }

    @Override
    @Transactional
    public ClienteEntity saveCliente(ClienteDto clienteDto) {
        PersonaEntity savedPersona = personaRepository.save(buildPersonaEntity(clienteDto));
        return clienteRepository.save(buildClienteEntity(clienteDto, savedPersona.getId_persona()));
    }

    @Override
    @Transactional
    public ClienteEntity updateCliente(UUID idCliente, ClienteDto clienteDto) {
        ClienteEntity existingCliente = findActiveOrThrow(idCliente);
        existingCliente.setContrasena(clienteDto.getContrasena());
        existingCliente.setEstado(clienteDto.getEstado());

        PersonaEntity existingPersona = personaRepository.findById(existingCliente.getId_persona())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Persona not found: " + existingCliente.getId_persona()));
        existingPersona.setNombre(clienteDto.getNombre());
        existingPersona.setGenero(clienteDto.getGenero());
        existingPersona.setEdad(clienteDto.getEdad());
        existingPersona.setIdentificacion(clienteDto.getIdentificacion());
        existingPersona.setDireccion(clienteDto.getDireccion());
        existingPersona.setTelefono(clienteDto.getTelefono());
        existingPersona.setUpdatedDate(LocalDateTime.now());
        personaRepository.save(existingPersona);

        return clienteRepository.save(existingCliente);
    }

    @Override
    @Transactional
    public void deleteCliente(UUID idCliente) {
        ClienteEntity cliente = findActiveOrThrow(idCliente);
        cliente.setIsDeleted(true);
        clienteRepository.save(cliente);
    }

    private ClienteEntity findActiveOrThrow(UUID idCliente) {
        ClienteEntity cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new EntityNotFoundException("Cliente not found: " + idCliente));
        if (Boolean.TRUE.equals(cliente.getIsDeleted())) {
            throw new EntityNotFoundException("Cliente not found: " + idCliente);
        }
        return cliente;
    }

    private PersonaEntity buildPersonaEntity(ClienteDto clienteDto) {
        PersonaEntity personaEntity = new PersonaEntity();
        personaEntity.setNombre(clienteDto.getNombre());
        personaEntity.setGenero(clienteDto.getGenero());
        personaEntity.setEdad(clienteDto.getEdad());
        personaEntity.setIdentificacion(clienteDto.getIdentificacion());
        personaEntity.setDireccion(clienteDto.getDireccion());
        personaEntity.setTelefono(clienteDto.getTelefono());
        personaEntity.setCreatedDate(LocalDateTime.now());
        return personaEntity;
    }

    private ClienteEntity buildClienteEntity(ClienteDto clienteDto, UUID idPersona) {
        ClienteEntity clienteEntity = new ClienteEntity();
        clienteEntity.setContrasena(clienteDto.getContrasena());
        clienteEntity.setEstado(clienteDto.getEstado());
        clienteEntity.setId_persona(idPersona);
        return clienteEntity;
    }
}