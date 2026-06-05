package com.template.ms_account.infrastructure.config.kafka;

import com.template.ms_account.infrastructure.config.properties.KafkaTopicProperties;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@RequiredArgsConstructor
public class KafkaTopicConfig {

    private final KafkaTopicProperties props;

    @Bean
    public NewTopic accountCreatedTopic() {
        return TopicBuilder.name(props.accountCreated())
                .partitions(3)
                .replicas(1)
                .build();
    }
}