package com.scrumdapp.pkgs.kafka.saga.transaction

import com.scrumdapp.pkgs.kafka.dynamicListener.DynamicKafkaRegistrar
import com.scrumdapp.pkgs.kafka.events.SagaEvent
import com.scrumdapp.pkgs.kafka.events.SagaResponse
import com.scrumdapp.pkgs.kafka.events.SagaResponseStatus
import org.springframework.kafka.core.KafkaTemplate
import tools.jackson.databind.ObjectMapper
import java.util.UUID

class SagaTransactionHelper(
    val registrar: DynamicKafkaRegistrar,
    val template: KafkaTemplate<String, String>,
    handles: List<SagaTransactionHandle>
) {

    val jsonParser = ObjectMapper()

    init {
        for (handle in handles) {
            handle.__setupInternal(this)
        }
    }

    init {
        for (handle in handles) {
            handle.__setupInternal(this)
        }
    }

    fun <T> emitEvent(event: SagaEvent<T>, status: SagaResponseStatus) {
        val response = SagaResponse(event.receivingTopic, UUID.randomUUID().toString(), event.sagaId, event.eventStep, status)
        template.send(event.receivingTopic, toJsonString(response))
    }

    fun <T> toJsonString(raw: T): String {
        return jsonParser.writeValueAsString(raw)
    }

    fun <T> parseJsonEvent(raw: String, typeCls: Class<T>): SagaEvent<T> {
        val type = jsonParser.typeFactory.constructParametricType(SagaEvent::class.java, typeCls)
        return jsonParser.readValue(raw, type)
    }

}