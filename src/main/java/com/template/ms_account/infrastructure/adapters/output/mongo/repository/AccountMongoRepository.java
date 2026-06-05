package com.template.ms_account.infrastructure.adapters.output.mongo.repository;

import com.template.ms_account.infrastructure.adapters.output.mongo.document.AccountDocument;
import org.openapitools.model.AccountType;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface AccountMongoRepository extends ReactiveMongoRepository<AccountDocument, String> {
    Mono<Boolean> existsAccountByDocumentNumberAndAccountType(String customerId, AccountType type);
}
