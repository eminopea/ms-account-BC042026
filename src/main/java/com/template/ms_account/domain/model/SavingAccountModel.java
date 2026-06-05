package com.template.ms_account.domain.model;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
public class SavingAccountModel extends AccountModel{
    private Integer maxTransactions;
}
