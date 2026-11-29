package com.scrumdapp.pkgs.kafka.saga.orchestrator

import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState

class SagaBuilder<T> {
    private var receivingTopic: String? = null
    private var consumerGroup: String? = null
    private var steps = mutableListOf<SagaStepBuilder<T>>()
    private var completed: ((model: SagaState, data: T) -> Unit)? = null
    private var failed: ((model: SagaState, data: T) -> Unit)? = null
    private var finished: ((model: SagaState, data: T) -> Unit)? = null

    fun receivingTopic(topic: String) {
        receivingTopic = topic
    }

    fun consumerGroup(consumerGroup: String) {
        this.consumerGroup = consumerGroup
    }

    fun step(topic: String, fn: SagaStepBuilder<T>.() -> Unit) {
        val builder = SagaStepBuilder<T>(topic).apply(fn)
        steps.add(builder)
    }

    fun completed(fn: (model: SagaState, data: T) -> Unit) {
        completed = fn
    }

    fun failed(fn: (model: SagaState, data: T) -> Unit) {
        failed = fn
    }

    fun finished(fn: (model: SagaState, data: T) -> Unit) {
        finished = fn
    }

    fun applyTo(sagaOrchestrator: SagaOrchestrator<T>) {
        sagaOrchestrator.receivingTopic = receivingTopic!!
        sagaOrchestrator.consumerGroup = consumerGroup
        sagaOrchestrator.completed = completed
        sagaOrchestrator.failed = failed
        sagaOrchestrator.finished = finished

        for (stepBuilder in steps) {
            sagaOrchestrator.addStep(stepBuilder.build())
        }
    }
}