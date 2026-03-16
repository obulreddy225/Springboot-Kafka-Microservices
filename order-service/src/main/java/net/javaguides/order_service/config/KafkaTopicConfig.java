package net.javaguides.order_service.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.internals.Topic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;


@Configuration
public class KafkaTopicConfig {
    @Value("${spring.kafka.topic.name}")
    private String topic;

    // Spring Bean for kafka topic
    @Bean
    public NewTopic topic(){
        return TopicBuilder.name(topic)
                .build();
    }


}
