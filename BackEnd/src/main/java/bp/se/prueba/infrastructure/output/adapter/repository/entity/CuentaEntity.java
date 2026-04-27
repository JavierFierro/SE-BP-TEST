package bp.se.prueba.infrastructure.output.adapter.repository.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cuenta", schema = "public")
public class CuentaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id_cuenta;

    @NotNull
    private String numero_cuenta;

    @NotNull
    private String tipo_cuenta;

    @NotNull
    private Double saldo_inicial;

    @NotNull
    private Boolean estado;

    @NotNull
    @Column(name = "is_deleted")
    private Boolean isDeleted = false;

    @JsonIgnore
    @NotNull
    @Column(name = "id_cliente")
    private UUID id_cliente;

    @NotNull
    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cliente", insertable = false, updatable = false)
    @JsonIgnoreProperties("id_cliente")
    private ClienteEntity cliente;
}