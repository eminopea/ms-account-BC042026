package com.template.ms_account.infrastructure.adapters.output.mapper;

import com.template.ms_account.application.shared.enums.MessageException;
import com.template.ms_account.domain.model.AccountModel;
import com.template.ms_account.domain.model.FixedAccountModel;
import com.template.ms_account.infrastructure.adapters.output.mongo.document.AccountDocument;
import com.template.ms_account.infrastructure.adapters.output.mongo.document.FixedAccountDocument;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import com.template.ms_account.infrastructure.config.properties.AccountProperties;
import lombok.RequiredArgsConstructor;
import org.openapitools.model.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class FixedAccountMapper implements AccountMapper {
    private final AccountProperties properties;

    @Override
    public AccountDocument buildAccountDocument(BaseAccountRequest request, CustomerExternalResponse customer) {
        return FixedAccountDocument.builder()
                .accountType(request.getAccountType())
                .customerID(customer.getCustomerId())
                .documentNumber(customer.getDocumentNumber())
                .documentType(request.getDocumentType())
                .balance(request.getBalance())
                .openedAt(LocalDateTime.now())
                .accountState(AccountStatus.ACTIVE)
                .allowedDay(properties.getFixedTerm().getAllowedDay())
                .build();
    }

    @Override
    public AccountType supports() {
        return AccountType.FIXED_TERM;
    }

    @Override
    public AccountModel toResponseAccountModel(AccountDocument accountDocument) {
        FixedAccountDocument document = (FixedAccountDocument) accountDocument;
        return FixedAccountModel.builder()
                .id(document.getId())
                .accountNumber(document.getAccountNumber())
                .accountType(document.getAccountType())
                .customerID(document.getCustomerID())
                .documentNumber(document.getDocumentNumber())
                .documentType(document.getDocumentType())
                .balance(document.getBalance())
                .openedAt(document.getOpenedAt())
                .accountState(document.getAccountState())
                .allowedDay(document.getAllowedDay())
                .build();
    }

    @Override
    public BaseAccountResponse toResponseBaseResponse(AccountModel accountModel) {
        AccountResponse accountResponse = AccountResponse.builder()
                .accountNumber(accountModel.getAccountNumber())
                .openedAt(OffsetDateTime.now())
                .accountState(accountModel.getAccountState())
                .build();
        return BaseAccountResponse.builder()
                .code(MessageException.ACCOUNT_TYPE_SAVE_SUCCESS.getCode())
                .message(MessageException.ACCOUNT_TYPE_SAVE_SUCCESS.format(accountModel.getAccountType()))
                .content(List.of(accountResponse))
                .build();
    }

}
