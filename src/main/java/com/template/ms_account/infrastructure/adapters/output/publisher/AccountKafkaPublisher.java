package com.template.ms_account.infrastructure.adapters.output.publisher;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.template.ms_account.domain.event.AccountCreatedEvent;
import com.template.ms_account.domain.port.output.AccountEventPort;
import com.template.ms_account.infrastructure.config.properties.KafkaTopicProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountKafkaPublisher implements AccountEventPort {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTopicProperties topicProperties;

    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> publishAccountCreated(AccountCreatedEvent event) throws JsonProcessingException {
        log.info("topico: {}", topicProperties.accountCreated());

        String json = objectMapper.writeValueAsString(event);

        return Mono.fromFuture(
                        kafkaTemplate
                                .send(topicProperties.accountCreated(), json)
                )
                .doOnSuccess(result ->
                        log.info("Evento enviado: {}", event)
                )
                .doOnError(error ->
                        log.error("Error enviando evento", error)
                )
                .then();
    }
}
