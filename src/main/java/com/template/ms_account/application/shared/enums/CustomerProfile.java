package com.template.ms_account.application.shared.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CustomerProfile {
    STANDARD("STANDARD"),
    VIP("VIP"),
    PYME("PYME");
    private String value;
}
