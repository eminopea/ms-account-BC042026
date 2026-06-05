package com.template.ms_account.application.shared.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CustomerType {
    PERSONAL("PERSONAL"),
    BUSINESS("BUSINESS");
    private final String code;
}
