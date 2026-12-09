package com.scrumdapp.pkgs.kafka.saga.orchestrator

import com.scrumdapp.pkgs.kafka.DynamicKafkaRegistrar
import com.scrumdapp.pkgs.kafka.KafkaService
import com.scrumdapp.pkgs.kafka.saga.SagaEvent
import com.scrumdapp.pkgs.kafka.saga.SagaEventType
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaRepository
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.messaging.support.MessageHeaderAccessor
import tools.jackson.databind.ObjectMapper
import java.util.*

class SagaOrchestratorHelper (
    val sagaRepository: SagaRepository,
    val registrar: DynamicKafkaRegistrar,
    val kafka: KafkaService,
    orchestrators: List<SagaOrchestratorHandle>
) {
    val jsonParser = ObjectMapper()

    init {
        for (handle in orchestrators) {
            handle.__setupInternal(this)
        }
    }

    fun <T> emitEvent(topic: String, orchestrator: SagaOrchestrator<T>, state: SagaState, type: SagaEventType, body: Any) {
        val event = SagaEvent(topic, type, orchestrator.receivingTopic!!, UUID.randomUUID().toString(), state.id, state.sagaStep, body)
        kafka.sendWithTopic(topic, event, MessageHeaderAccessor())
    }

    fun <T> toJsonString(raw: T): String {
        return jsonParser.writeValueAsString(raw)
    }

    fun <T> parseJsonString(raw: String, typeCls: Class<T>): T {
        return jsonParser.readValue(raw, typeCls)
    }
}
