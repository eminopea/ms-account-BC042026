package com.template.ms_account.domain.record;

import org.openapitools.model.AccountType;
import org.openapitools.model.DocumentType;

public record AccountValidationKey(
        AccountType accountType,
        DocumentType documentType
) {
}
