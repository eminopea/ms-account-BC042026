package com.template.ms_account.infrastructure.adapters.output.mapper;

import com.template.ms_account.domain.model.AccountModel;
import com.template.ms_account.infrastructure.adapters.output.mongo.document.AccountDocument;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import org.openapitools.model.AccountType;
import org.openapitools.model.BaseAccountRequest;
import org.openapitools.model.BaseAccountResponse;

public interface AccountMapper {
    AccountDocument buildAccountDocument(BaseAccountRequest request, CustomerExternalResponse customer);
    AccountType supports();
    AccountModel toResponseAccountModel(AccountDocument accountModel);
    BaseAccountResponse toResponseBaseResponse(AccountModel accountModel);
}
