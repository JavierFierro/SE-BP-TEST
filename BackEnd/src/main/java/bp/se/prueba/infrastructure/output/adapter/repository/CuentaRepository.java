package bp.se.prueba.infrastructure.output.adapter.repository;

import bp.se.prueba.infrastructure.output.adapter.repository.entity.CuentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CuentaRepository extends JpaRepository<CuentaEntity, UUID> {

    List<CuentaEntity> findAllByIsDeletedFalse();

    @Query("SELECT c FROM CuentaEntity c WHERE c.id_cliente = :idCliente AND c.isDeleted = false")
    List<CuentaEntity> findByIdCliente(@Param("idCliente") UUID idCliente);

    @Query("SELECT c FROM CuentaEntity c " +
            "WHERE c.cliente.persona.identificacion = :identificacion " +
            "AND c.cliente.isDeleted = false " +
            "AND c.isDeleted = false")
    List<CuentaEntity> findByClienteIdentificacion(@Param("identificacion") String identificacion);
}