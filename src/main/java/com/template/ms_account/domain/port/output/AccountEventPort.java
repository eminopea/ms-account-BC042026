package com.template.ms_account.domain.port.output;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.template.ms_account.domain.event.AccountCreatedEvent;
import reactor.core.publisher.Mono;

public interface AccountEventPort {
    Mono<Void> publishAccountCreated(AccountCreatedEvent event) throws JsonProcessingException;
}
