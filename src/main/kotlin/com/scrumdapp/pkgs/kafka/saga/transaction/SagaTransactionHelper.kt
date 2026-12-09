package com.scrumdapp.pkgs.kafka.saga.transaction

import com.scrumdapp.pkgs.kafka.DynamicKafkaRegistrar
import com.scrumdapp.pkgs.kafka.KafkaService
import com.scrumdapp.pkgs.kafka.saga.SagaEvent
import com.scrumdapp.pkgs.kafka.saga.SagaResponse
import com.scrumdapp.pkgs.kafka.saga.SagaResponseStatus
import org.springframework.messaging.support.MessageHeaderAccessor
import tools.jackson.databind.ObjectMapper
import java.util.UUID

class SagaTransactionHelper(
    val registrar: DynamicKafkaRegistrar,
    val kafka: KafkaService,
    handles: List<SagaTransactionHandle>
) {

    val jsonParser = ObjectMapper()

    init {
        for (handle in handles) {
            handle.__setupInternal(this)
        }
    }

    fun <T> emitEvent(event: SagaEvent<T>, status: SagaResponseStatus) {
        val response = SagaResponse(event.receivingTopic, UUID.randomUUID().toString(), event.sagaId, event.eventStep, status)
        kafka.sendWithTopic(event.receivingTopic, response, MessageHeaderAccessor())
    }

    fun <T> toJsonString(raw: T): String {
        return jsonParser.writeValueAsString(raw)
    }

    fun <T> parseJsonEvent(raw: String, typeCls: Class<T>): SagaEvent<T> {
        val type = jsonParser.typeFactory.constructParametricType(SagaEvent::class.java, typeCls)
        return jsonParser.readValue(raw, type)
    }

}