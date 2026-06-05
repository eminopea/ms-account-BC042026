package com.template.ms_account.infrastructure.adapters.output.webclient;

import com.template.ms_account.application.exception.BusinessException;
import com.template.ms_account.domain.port.output.CustomerClientPort;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class CustomerWebClientAdapter  implements CustomerClientPort {

    private final WebClient webClient;

    public CustomerWebClientAdapter(
            @Qualifier("customerWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    @CircuitBreaker(name = "customerService", fallbackMethod = "fallbackGetCustomer")
    public Mono<CustomerExternalResponse> getCustomer(String documentNumber) {

        return webClient.get()
                .uri("/customers/document/{documentNumber}", documentNumber)
                .retrieve()
                .onStatus(HttpStatus.NOT_FOUND::equals,
                        response -> Mono.error(new BusinessException("Customer not found"))
                )
                .bodyToMono(CustomerExternalResponse.class);
    }


    private Mono<CustomerExternalResponse> fallbackGetCustomer(
            String documentNumber,
            Throwable ex) {

        log.error("Fallback activated for customer {} due to {}",
                documentNumber, ex.getMessage());
        return Mono.error(
                new BusinessException("Customer service unavailable")
        );
    }

}
