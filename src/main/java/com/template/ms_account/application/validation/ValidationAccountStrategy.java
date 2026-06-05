package com.template.ms_account.application.validation;

import com.template.ms_account.domain.model.AccountModel;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import com.template.ms_account.domain.record.AccountValidationKey;
import org.openapitools.model.BaseAccountRequest;

public interface ValidationAccountStrategy {
    void validate(BaseAccountRequest request, CustomerExternalResponse external, boolean hasCreditCard, boolean hasAccount);
    AccountValidationKey supports();
}
