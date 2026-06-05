package com.template.ms_account.infrastructure.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "services")
public record ServiceProperties(
        ServiceConfig customer,
        ServiceConfig card,
        ServiceConfig transaction
) {
    public record ServiceConfig(
            String url
    ) {}
}
