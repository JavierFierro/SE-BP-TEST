package bp.se.prueba.infrastructure.output.adapter.repository;

import bp.se.prueba.infrastructure.output.adapter.repository.entity.PersonaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PersonaRepository extends JpaRepository<PersonaEntity, UUID> {
}