package com.template.ms_account.domain.model;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.openapitools.model.AccountStatus;
import org.openapitools.model.AccountType;
import org.openapitools.model.DocumentType;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@SuperBuilder
@Getter
@Setter
public class AccountModel {
    @Id
    private String id;

    private String accountNumber;
    private AccountType accountType;
    private String customerID;
    private String documentNumber;
    private DocumentType documentType;
    private BigDecimal balance;
    private LocalDateTime openedAt;
    private AccountStatus accountState;

}
