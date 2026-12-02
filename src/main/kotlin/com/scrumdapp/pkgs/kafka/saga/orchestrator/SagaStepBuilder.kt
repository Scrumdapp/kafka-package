package com.scrumdapp.pkgs.kafka.saga.orchestrator

import com.scrumdapp.pkgs.kafka.saga.SagaMessageTopic
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState

class SagaStepBuilder<T> {

    private var topic: String? = null
    private var eventBody: ((model: SagaState, data: T) -> Any)? = null
    private var compensationBody: ((model: SagaState, data: T) -> Any)? = null
    private var completed: ((model: SagaState, data: T) -> Unit)? = null
    private var compensated: ((model: SagaState, data: T) -> Unit)? = null
    private var failed: ((model: SagaState, data: T) -> Unit)? = null
    private var finished: ((model: SagaState, data: T) -> Unit)? = null

    fun <TBody> createEventBody(typeCls: Class<TBody>, fn: (model: SagaState, data: T) -> TBody) {
        topic = typeCls.getAnnotation(SagaMessageTopic::class.java).default
        eventBody = { m, d -> fn(m, d) as Any }
    }

    fun <TBody> createCompensationBody(fn: (model: SagaState, data: T) -> TBody) {
        compensationBody = { m, d -> fn(m, d) as Any }
    }

    fun completed(fn: (model: SagaState, data: T) -> Unit) {
        completed = fn
    }

    fun compensated(fn: (model: SagaState, data: T) -> Unit) {
        compensated = fn
    }

    fun failed(fn: (model: SagaState, data: T) -> Unit) {
        failed = fn
    }

    fun finished(fn: (model: SagaState, data: T) -> Unit) {
        finished = fn
    }

    fun build(): SagaStepData<T> {
        if (topic == null || topic.isNullOrBlank()) {
            throw Exception("Topic was not set, please use createEventBody<T> to set it")
        }

        return SagaStepData(
            topic!!,
            eventBody!!,
            compensationBody ?: eventBody!!,
            completed,
            compensated,
            failed,
            finished
        )
    }
}