package bp.se.prueba.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoMovimientoEnum {

    DEBITO("DEBITO"),
    CREDITO("CREDITO");

    private String value;
}
