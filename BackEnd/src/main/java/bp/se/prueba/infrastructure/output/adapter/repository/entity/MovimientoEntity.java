package bp.se.prueba.infrastructure.output.adapter.repository.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "movimiento", schema = "public")
public class MovimientoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id_movimiento;

    @NotNull
    private String tipo_movimiento;

    @NotNull
    private Double valor;

    @NotNull
    private Double saldo;

    @NotNull
    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    @JsonIgnore
    @NotNull
    @Column(name = "id_cuenta")
    private UUID id_cuenta;

    @NotNull
    private LocalDateTime createdDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cuenta", insertable = false, updatable = false)
    private CuentaEntity cuenta;
}