package com.scrumdapp.pkgs.kafka.saga.transaction

import com.scrumdapp.pkgs.kafka.DynamicKafkaRegistrar
import com.scrumdapp.pkgs.kafka.KafkaService
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SagaTransactionConfiguration {
    @Bean
    fun sagaTransactionHelper(
        registrar: DynamicKafkaRegistrar,
        kafka: KafkaService,
        handles: List<SagaTransactionHandle>,
    ) : SagaTransactionHelper {
        return SagaTransactionHelper(registrar, kafka, handles)
    }
}