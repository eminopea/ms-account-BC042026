package com.template.ms_account.infrastructure.adapters.output.mongo.document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.openapitools.model.AccountStatus;
import org.openapitools.model.AccountType;
import org.openapitools.model.DocumentType;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document(collection = "accounts")
public class AccountDocument {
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
