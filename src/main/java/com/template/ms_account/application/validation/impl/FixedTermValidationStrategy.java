package com.template.ms_account.application.validation.impl;

import com.template.ms_account.application.exception.BusinessException;
import com.template.ms_account.application.shared.enums.CustomerType;
import com.template.ms_account.application.validation.ValidationAccountStrategy;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import com.template.ms_account.domain.record.AccountValidationKey;
import com.template.ms_account.infrastructure.config.properties.AccountProperties;
import lombok.RequiredArgsConstructor;
import org.openapitools.model.AccountType;
import org.openapitools.model.BaseAccountRequest;
import org.openapitools.model.DocumentType;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FixedTermValidationStrategy implements ValidationAccountStrategy {

    private final AccountProperties properties;

    @Override
    public void validate(
            BaseAccountRequest request,
            CustomerExternalResponse response,
            boolean hasCreditCard,
            boolean hasAccount
    ) {

        // solo PERSONAL
        if (response.getCustomerType() != CustomerType.PERSONAL) {
            throw new BusinessException("Fixed term only for personal customers");
        }

    }

    @Override
    public AccountValidationKey supports() {
        return new AccountValidationKey(
                AccountType.FIXED_TERM,
                DocumentType.DNI
        );
    }
}
