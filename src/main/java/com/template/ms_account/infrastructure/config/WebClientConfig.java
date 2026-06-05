package com.template.ms_account.infrastructure.config;

import com.template.ms_account.infrastructure.config.properties.ServiceProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@RequiredArgsConstructor
public class WebClientConfig {

    /**
     * Builder global reutilizable
     * Soporta múltiples microservicios
     * Compatible con Eureka (serviceId)
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    /**
     * WebClient específico para CUSTOMER
     */
    @Bean(name = "customerWebClient")
    public WebClient customerWebClient(WebClient.Builder builder,
                                       ServiceProperties properties) {

        return builder
                .baseUrl(properties.customer().url())
                .build();
    }

    /**
     * WebClient para CREDIT
     */
    @Bean(name = "cardWebClient")
    public WebClient cardWebClient(WebClient.Builder builder,
                                     ServiceProperties properties) {

        return builder
                .baseUrl(properties.card().url())
                .build();
    }

    /**
     * WebClient para TRANSACTION
     */
    @Bean(name = "transactionWebClient")
    public WebClient transactionWebClient(WebClient.Builder builder,
                                          ServiceProperties properties) {

        return builder
                .baseUrl(properties.transaction().url())
                .build();
    }


}
