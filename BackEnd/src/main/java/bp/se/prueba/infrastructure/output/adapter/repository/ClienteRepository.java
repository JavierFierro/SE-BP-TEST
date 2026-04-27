package bp.se.prueba.infrastructure.output.adapter.repository;

import bp.se.prueba.infrastructure.output.adapter.repository.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, UUID> {

    List<ClienteEntity> findAllByIsDeletedFalse();

    Optional<ClienteEntity> findByPersonaIdentificacionAndIsDeletedFalse(String identificacion);
}