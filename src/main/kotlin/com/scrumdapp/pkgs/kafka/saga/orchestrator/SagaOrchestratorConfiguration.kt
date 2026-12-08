package com.scrumdapp.pkgs.kafka.saga.orchestrator

import com.scrumdapp.pkgs.kafka.DynamicKafkaRegistrar
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaRepository
import com.scrumdapp.pkgs.kafka.saga.transaction.SagaTransactionHandle
import com.scrumdapp.pkgs.kafka.saga.transaction.SagaTransactionHelper
import org.springframework.boot.autoconfigure.AutoConfiguration
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.data.jpa.autoconfigure.DataJpaRepositoriesAutoConfiguration
import org.springframework.boot.jpa.autoconfigure.JpaBaseConfiguration
import org.springframework.boot.persistence.autoconfigure.EntityScan
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.kafka.core.KafkaTemplate

@Configuration
@ConditionalOnClass(JpaRepository::class)
@ConditionalOnProperty(
    prefix = "scrumdapp.saga.orchestrator",
    name = [ "enabled" ],
    havingValue = "true"
)
@AutoConfiguration(value = "com.scrumdapp.kafka.saga.orchestrator.data", before = [ DataJpaRepositoriesAutoConfiguration::class ])
class SagaOrchestratorConfiguration {
    @Bean
    fun sagaOrchestrationHelper(
        repository: SagaRepository,
        registrar: DynamicKafkaRegistrar,
        template: KafkaTemplate<String, String>,
        handles: List<SagaOrchestratorHandle>,
    ): SagaOrchestratorHelper {
        return SagaOrchestratorHelper(repository, registrar, template, handles)
    }
}