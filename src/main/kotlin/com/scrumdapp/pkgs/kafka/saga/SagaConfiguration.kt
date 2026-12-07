package com.scrumdapp.pkgs.kafka.saga

import com.scrumdapp.pkgs.kafka.DynamicKafkaRegistrar
import com.scrumdapp.pkgs.kafka.saga.orchestrator.SagaOrchestratorHandle
import com.scrumdapp.pkgs.kafka.saga.orchestrator.SagaOrchestratorHelper
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaRepository
import com.scrumdapp.pkgs.kafka.saga.transaction.SagaTransactionHandle
import com.scrumdapp.pkgs.kafka.saga.transaction.SagaTransactionHelper
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Conditional
import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.kafka.core.KafkaTemplate

@Configuration
@ConditionalOnClass(JpaRepository::class)
@EnableJpaRepositories("com.scrumdapp.pkgs.kafka.saga.orchestrator.data")
@ConditionalOnProperty(
    prefix = "scrumdapp.saga",
    name = [ "enabled" ],
    havingValue = "true"
)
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