package bp.se.prueba.infrastructure.output.adapter.repository.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "persona", schema = "public")
public class PersonaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JsonIgnore
    private UUID id_persona;

    @NotNull
    private String nombre;

    @NotNull
    private String genero;

    @NotNull
    private String edad;

    @NotNull
    private String identificacion;

    @NotNull
    private String direccion;

    @NotNull
    private String telefono;

    @NotNull
    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;
}