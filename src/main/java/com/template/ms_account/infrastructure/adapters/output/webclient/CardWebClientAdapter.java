package com.template.ms_account.infrastructure.adapters.output.webclient;

import com.template.ms_account.domain.port.output.CardClientPort;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import javax.smartcardio.Card;

@Component
@Slf4j
public class CardWebClientAdapter implements CardClientPort {

    private final WebClient webClient;

    public CardWebClientAdapter(
            @Qualifier("cardWebClient") WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    @CircuitBreaker(name = "cardServiceCB", fallbackMethod = "fallbackGetCard")
    public Mono<Boolean> hasCreditCard(String documentNumber) {
        return webClient.get()
                .uri("/cards/customer/{documentNumber}/has-credit-card", documentNumber)
                .retrieve()
                .bodyToMono(Boolean.class)
                .onErrorReturn(false);
    }

    private Mono<Boolean> fallbackGetCard(
            String documentNumber,
            Throwable ex) {
        log.error("Fallback activated for Card {} due to {}",
                documentNumber, ex.getMessage());
        return Mono.just(false);
    }

}
