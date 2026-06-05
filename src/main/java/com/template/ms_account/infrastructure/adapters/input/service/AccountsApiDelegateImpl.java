package com.template.ms_account.infrastructure.adapters.input.service;

import com.template.ms_account.application.usecase.RegisterAccountUseCase;
import com.template.ms_account.infrastructure.adapters.output.mapper.AccountMapper;
import com.template.ms_account.infrastructure.adapters.output.mapper.factory.AccountMapperFactory;
import lombok.RequiredArgsConstructor;
import org.openapitools.api.AccountsApi;
import org.openapitools.model.AccountResponse;
import org.openapitools.model.BalanceResponse;
import org.openapitools.model.BaseAccountRequest;
import org.openapitools.model.BaseAccountResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
public class AccountsApiDelegateImpl implements AccountsApi {
    private final RegisterAccountUseCase registerAccountUseCase;
    private final AccountMapperFactory accountMapperFactory;

    @Override
    public Mono<ResponseEntity<BaseAccountResponse>> createAccount(Mono<BaseAccountRequest> baseAccountRequest, ServerWebExchange exchange) {
        return baseAccountRequest
                .flatMap(registerAccountUseCase::executeCreateAccount)
                .map(x-> {
                    AccountMapper mapper = accountMapperFactory.getMapper(x.getAccountType());
                    return mapper.toResponseBaseResponse(x);
                })
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<BalanceResponse>> getAccountBalance(String documentNumber, ServerWebExchange exchange) {
        return AccountsApi.super.getAccountBalance(documentNumber, exchange);
    }

    @Override
    public Mono<ResponseEntity<Flux<BaseAccountResponse>>> getAccountsByCustomer(String documentNumber, ServerWebExchange exchange) {
        return AccountsApi.super.getAccountsByCustomer(documentNumber, exchange);
    }

}
