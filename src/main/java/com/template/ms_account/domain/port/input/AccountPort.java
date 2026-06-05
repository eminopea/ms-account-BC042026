package com.template.ms_account.domain.port.input;

import com.template.ms_account.domain.model.AccountModel;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import org.openapitools.model.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AccountPort {

    Mono<AccountModel> createAccount(BaseAccountRequest request, CustomerExternalResponse customer);

    Mono<BalanceResponse> getBalance(String documentNumber);

    Flux<AccountResponse> getAccounts(String documentNumber);

    Mono<BaseAccountResponse> updateAccount(String documentNumber,
                                            BaseAccountRequest request);

    Mono<Boolean> existsAccountByCustomerIDAndAccountType(String customerId, AccountType type);

}
