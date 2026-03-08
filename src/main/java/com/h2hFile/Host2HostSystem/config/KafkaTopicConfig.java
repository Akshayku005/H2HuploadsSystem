package com.h2hFile.Host2HostSystem.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic fileUploadTopic() {
        return TopicBuilder.name("file-upload-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic outputTopic() {
        return TopicBuilder.name("output-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }
    @Bean
    public NewTopic failedOutputTopic() {
        return TopicBuilder.name("Failed-output-topic")
                .partitions(3)
                .replicas(1)
                .build();
    }
}