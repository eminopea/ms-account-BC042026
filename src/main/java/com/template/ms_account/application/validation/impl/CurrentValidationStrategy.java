package com.template.ms_account.application.validation.impl;

import com.template.ms_account.application.exception.BusinessException;
import com.template.ms_account.application.shared.enums.CustomerProfile;
import com.template.ms_account.application.shared.enums.CustomerType;
import com.template.ms_account.application.shared.enums.MessageException;
import com.template.ms_account.application.validation.ValidationAccountStrategy; 
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import com.template.ms_account.domain.record.AccountValidationKey;
import com.template.ms_account.infrastructure.config.properties.AccountProperties;
import lombok.RequiredArgsConstructor;
import org.openapitools.model.AccountType;
import org.openapitools.model.BaseAccountRequest;
import org.openapitools.model.CurrentAccountRequest;
import org.openapitools.model.DocumentType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class CurrentValidationStrategy implements ValidationAccountStrategy {

    private final AccountProperties properties;

    @Override
    public void validate(
            BaseAccountRequest request,
            CustomerExternalResponse external,
            boolean hasCreditCard,
            boolean hasAccount
    ) {

        // Solo BUSINESS
        if (external.getCustomerType() != CustomerType.BUSINESS) {
            throw new BusinessException(
                    MessageException.ACCOUNT_TYPE_REQUIRED.format(
                            "Cuenta corrienta",
                            CustomerType.BUSINESS
                    )
            );
        }

        // solo RUC
        if (request.getDocumentType() != DocumentType.RUC) {
            throw new BusinessException(
                    MessageException.ACCOUNT_TYPE_REQUIRED.format(
                            CustomerType.BUSINESS,
                            DocumentType.RUC
                    )
            );
        }

        // PYME → no maintenanceFee
        if (external.getProfile() == CustomerProfile.PYME) {
            CurrentAccountRequest typeAccount = (CurrentAccountRequest) request;
            typeAccount.setMaintenanceFee(BigDecimal.ZERO);
        }

        // requiere tarjeta crédito (PYME)
        if (external.getProfile() == CustomerProfile.PYME && !hasCreditCard) {
            throw new BusinessException(
                    MessageException.ACCOUNT_TYPE_HAS_CREDIT_CARD.format(CustomerProfile.PYME)
            );
        }

    }

    @Override
    public AccountValidationKey supports() {
        return new AccountValidationKey(
                AccountType.CURRENT,
                DocumentType.RUC
        );
    }
}
