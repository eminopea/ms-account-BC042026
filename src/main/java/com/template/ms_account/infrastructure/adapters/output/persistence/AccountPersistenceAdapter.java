package com.template.ms_account.infrastructure.adapters.output.persistence;
import com.template.ms_account.domain.model.AccountModel;
import com.template.ms_account.domain.port.input.AccountPort;
import com.template.ms_account.infrastructure.adapters.output.mapper.AccountMapper;
import com.template.ms_account.infrastructure.adapters.output.mapper.factory.AccountMapperFactory;
import com.template.ms_account.infrastructure.adapters.output.mongo.document.AccountDocument;
import com.template.ms_account.infrastructure.adapters.output.mongo.repository.AccountMongoRepository;
import com.template.ms_account.infrastructure.adapters.output.util.AccountNumberGenerator;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import lombok.RequiredArgsConstructor;
import org.openapitools.model.*;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AccountPersistenceAdapter implements AccountPort {
    private final AccountMongoRepository repository;
    private final AccountNumberGenerator accountNumberGenerator;
    private final AccountMapperFactory accountMapperFactory;

    @Override
    public Mono<AccountModel> createAccount(BaseAccountRequest request, CustomerExternalResponse customer) {
        return accountNumberGenerator.generate(request.getAccountType())
                .flatMap(accountNumber -> {
                    AccountMapper mapper = accountMapperFactory.getMapper(request.getAccountType());
                    AccountDocument document = mapper.buildAccountDocument(request, customer);
                    document.setAccountNumber(accountNumber);
                    return repository.save(document);
                })
                .map(document -> {
                    AccountMapper mapper = accountMapperFactory
                            .getMapper(document.getAccountType());
                    return mapper.toResponseAccountModel(document);
                });
    }

    @Override
    public Mono<BalanceResponse> getBalance(String documentNumber) {
        return null;
    }

    @Override
    public Flux<AccountResponse> getAccounts(String documentNumber) {
        return null;
    }

    @Override
    public Mono<BaseAccountResponse> updateAccount(String documentNumber, BaseAccountRequest request) {
        return null;
    }

    @Override
    public Mono<Boolean> existsAccountByCustomerIDAndAccountType(String customerId, AccountType type) {
        return repository.existsAccountByDocumentNumberAndAccountType(customerId, type);
    }
}
