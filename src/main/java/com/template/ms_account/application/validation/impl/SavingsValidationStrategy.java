package com.template.ms_account.application.validation.impl;

import com.template.ms_account.application.exception.BusinessException;
import com.template.ms_account.application.shared.enums.CustomerProfile;
import com.template.ms_account.application.shared.enums.CustomerType;
import com.template.ms_account.application.shared.enums.MessageException;
import com.template.ms_account.application.validation.ValidationAccountStrategy;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import com.template.ms_account.domain.record.AccountValidationKey;
import org.openapitools.model.AccountType;
import org.openapitools.model.BaseAccountRequest;
import org.openapitools.model.DocumentType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class SavingsValidationStrategy implements ValidationAccountStrategy {

    @Override
    public void validate(
            BaseAccountRequest request,
            CustomerExternalResponse external,
            boolean hasCreditCard,
            boolean hasAccount
    ) {

        // Solo PERSONAL puede tener SAVINGS
        if (external.getCustomerType() == CustomerType.BUSINESS) {
            throw new BusinessException(
                    MessageException.ACCOUNT_TYPE_SAVINGS_NOT_BUSINESS
                            .format(CustomerType.BUSINESS)
            );
        }

        // Solo DNI permitido
        if (request.getDocumentType() != DocumentType.DNI) {
            throw new BusinessException(
                    MessageException.ACCOUNT_TYPE_REQUIRED.format(
                            CustomerType.PERSONAL,
                            DocumentType.DNI
                    )
            );
        }
        // SOLO UNA CUENTA DE AHORRO POR CLIENTE
        if (hasAccount) {
            throw new BusinessException(
                    MessageException.ACCOUNT_ALREADY_EXISTS.format(AccountType.SAVINGS)
            );
        }
        // saldo inicial >= 0
        if (request.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException(MessageException.ACCOUNT_TYPE_SAVINGS_BALANCE_INITIAL_ERROR.getMessage());
        }

        // VIP requiere tarjeta crédito
        if (external.getProfile() == CustomerProfile.VIP && !hasCreditCard) {
            throw new BusinessException(
                    MessageException.ACCOUNT_TYPE_HAS_CREDIT_CARD.format(CustomerProfile.VIP)
            );
        }

    }

    @Override
    public AccountValidationKey supports() {
        return new AccountValidationKey(
                AccountType.SAVINGS,
                DocumentType.DNI
        );
    }
}
