package com.template.ms_account.domain.port.output;

import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import reactor.core.publisher.Mono;

public interface CustomerClientPort {
    Mono<CustomerExternalResponse> getCustomer(String documentNumber);
}
