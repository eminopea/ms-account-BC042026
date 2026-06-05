package com.template.ms_account.application.shared.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum MessageException {
    ACCOUNT_TYPE_SAVE_SUCCESS("00", "Cuenta %s creada exitosamente."),
    ACCOUNT_TYPE_SAVINGS_NOT_BUSINESS("AC001", "El tipo de cliente %s no puede tener Cuenta de ahorro."),
    ACCOUNT_TYPE_REQUIRED("AC002", "%s requiere %s."),
    ACCOUNT_TYPE_SAVINGS_BALANCE_INITIAL_ERROR("AC003",
            "Error en apertura de cuenta de ahorro. Debe ser 0 el salgo inicial."),
    ACCOUNT_TYPE_HAS_CREDIT_CARD("AC004", "%s requiere tarjeta de crédito."),
    ACCOUNT_ALREADY_EXISTS("AC05", "El cliente tiene una cuenta %s.")
    ;

    private final String code;
    private final String message;

    public String format(Object... args) {
        return String.format(this.message, args);
    }
}
