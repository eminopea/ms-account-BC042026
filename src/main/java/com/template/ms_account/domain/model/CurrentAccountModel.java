package com.template.ms_account.domain.model;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@SuperBuilder
@Getter
@Setter
public class CurrentAccountModel extends AccountModel{
    private BigDecimal maintenanceFee;
}
