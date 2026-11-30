package com.scrumdapp.pkgs.kafka.saga

import com.scrumdapp.pkgs.kafka.DynamicKafkaRegistrar
import com.scrumdapp.pkgs.kafka.saga.orchestrator.SagaOrchestratorHandle
import com.scrumdapp.pkgs.kafka.saga.orchestrator.SagaOrchestratorHelper
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaRepository
import com.scrumdapp.pkgs.kafka.saga.transaction.SagaTransactionHandle
import com.scrumdapp.pkgs.kafka.saga.transaction.SagaTransactionHelper
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.core.KafkaTemplate

@Configuration
class SagaConfiguration {
    @Bean
    fun sagaOrchestrationHelper(
        repository: SagaRepository,
        registrar: DynamicKafkaRegistrar,
        template: KafkaTemplate<String, String>,
        handles: List<SagaOrchestratorHandle>,
    ): SagaOrchestratorHelper {
        return SagaOrchestratorHelper(repository, registrar, template, handles)
    }

    @Bean
    fun sagaTransactionHelper(
        registrar: DynamicKafkaRegistrar,
        template: KafkaTemplate<String, String>,
        handles: List<SagaTransactionHandle>,
    ) : SagaTransactionHelper {
        return SagaTransactionHelper(registrar, template, handles)
    }
}