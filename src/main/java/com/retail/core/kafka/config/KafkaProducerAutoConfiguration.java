package com.retail.core.kafka.config;

import com.retail.core.kafka.producer.KafkaMessageProducer;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;

@AutoConfiguration
public class KafkaProducerAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public KafkaMessageProducer kafkaMessageProducer(
            KafkaTemplate<String, Object> kafkaTemplate) {

        return new KafkaMessageProducer(kafkaTemplate);
    }
}
