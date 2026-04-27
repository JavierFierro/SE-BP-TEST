package bp.se.prueba.infrastructure.output.adapter.repository;

import bp.se.prueba.infrastructure.output.adapter.repository.entity.MovimientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MovimientoRepository extends JpaRepository<MovimientoEntity, UUID> {

    List<MovimientoEntity> findAllByIsDeletedFalse();

    @Query("SELECT m FROM MovimientoEntity m WHERE m.id_cuenta = :idCuenta AND m.isDeleted = false")
    List<MovimientoEntity> findByIdCuenta(@Param("idCuenta") UUID idCuenta);

    @Query(value = "SELECT * FROM movimiento WHERE id_cuenta = :idCuenta AND is_deleted = false " +
            "ORDER BY created_date DESC LIMIT 1",
            nativeQuery = true)
    Optional<MovimientoEntity> findLatestByIdCuenta(@Param("idCuenta") UUID idCuenta);

    @Query("SELECT m FROM MovimientoEntity m " +
            "WHERE m.cuenta.numero_cuenta = :numeroCuenta " +
            "AND m.cuenta.isDeleted = false " +
            "AND m.isDeleted = false")
    List<MovimientoEntity> findByNumeroCuenta(@Param("numeroCuenta") String numeroCuenta);

    @Query("SELECT COALESCE(SUM(ABS(m.valor)), 0) FROM MovimientoEntity m " +
            "WHERE m.cuenta.id_cliente = :idCliente " +
            "AND m.tipo_movimiento = 'DEBITO' " +
            "AND m.isDeleted = false " +
            "AND m.createdDate >= :start " +
            "AND m.createdDate < :end")
    Double sumDebitByClienteBetween(@Param("idCliente") UUID idCliente,
                                    @Param("start") LocalDateTime start,
                                    @Param("end") LocalDateTime end);

    @Query("SELECT m FROM MovimientoEntity m " +
            "WHERE m.cuenta.cliente.persona.identificacion = :identificacion " +
            "AND m.cuenta.cliente.isDeleted = false " +
            "AND m.cuenta.isDeleted = false " +
            "AND m.isDeleted = false " +
            "AND m.createdDate >= :start " +
            "AND m.createdDate < :end " +
            "ORDER BY m.createdDate ASC")
    List<MovimientoEntity> findByClienteIdentificacionBetween(
            @Param("identificacion") String identificacion,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
}