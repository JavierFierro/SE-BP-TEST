package bp.se.prueba.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TipoCuentaEnum {

    CUENTA_AHORRO("CUENTA_AHORRO"),
    CUENTA_CORRIENTE("CUENTA_CORRIENTE");

    private String value;
}
