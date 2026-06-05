package com.template.ms_account.domain.port.output;

import reactor.core.publisher.Mono;

public interface CardClientPort {
    Mono<Boolean> hasCreditCard(String documentNumber); 
}
