package com.template.ms_account.domain.event;

import lombok.*;
import org.openapitools.model.AccountType;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AccountCreatedEvent {
    private String customerDocumentNumber;
    private String accountCustomerId;
    private String accountNumber;
    private AccountType accountType;
}
