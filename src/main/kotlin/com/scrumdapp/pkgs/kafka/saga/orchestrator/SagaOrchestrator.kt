package com.scrumdapp.pkgs.kafka.saga.orchestrator

import com.scrumdapp.pkgs.kafka.saga.errors.InvalidResponseStatusSagaException
import com.scrumdapp.pkgs.kafka.saga.errors.InvalidStepSagaException
import com.scrumdapp.pkgs.kafka.saga.errors.UnknownStateSagaException
import com.scrumdapp.pkgs.kafka.saga.SagaEventType
import com.scrumdapp.pkgs.kafka.saga.SagaResponse
import com.scrumdapp.pkgs.kafka.saga.SagaResponseStatus
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaStateStatus
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.slf4j.LoggerFactory
import kotlin.jvm.optionals.getOrElse

abstract class SagaOrchestrator<T>(val typeCls: Class<T>, val builder: SagaBuilder<T>.() -> Unit) : SagaOrchestratorHandle {

    val logger = LoggerFactory.getLogger(this.javaClass)

    lateinit var helper: SagaOrchestratorHelper
    val repository get() = helper.sagaRepository

    private val steps = mutableListOf<SagaStepData<T>>()
    var receivingTopic: String? = null; internal set
    var consumerGroup: String? = null; internal set

    internal var finished: ((SagaState, T) -> Unit)? = null
    internal var failed: ((SagaState, T) -> Unit)? = null
    internal var completed: ((SagaState, T) -> Unit)? = null

    fun execute(data: T) {
        val stringified = helper.toJsonString(data)

        val state = SagaState().apply {
            this.sagaStep = -1
            this.data = stringified
        }

        repository.save(state)
        triggerNextStep(state, data)
    }

    private fun responseListener(record: ConsumerRecord<String, String>) {
        val rawValue = record.value()
        val response = helper.parseJsonString(rawValue, SagaResponse::class.java)
        val sagaState = repository.findById(response.sagaId).getOrElse {
            throw UnknownStateSagaException(response)
        }

        if (response.sagaStep != sagaState.sagaStep) {
            throw InvalidStepSagaException(sagaState, response)
        }

        val data = helper.parseJsonString(sagaState.data, typeCls)
        val step = steps[sagaState.sagaStep]

        when (response.status) {
            SagaResponseStatus.Success if sagaState.status == SagaStateStatus.Executing -> {
                step.completed?.invoke(sagaState, data)
                step.finished?.invoke(sagaState, data)
                triggerNextStep(sagaState, data)
            }
            SagaResponseStatus.Failure if sagaState.status == SagaStateStatus.Executing -> {
                step.failed?.invoke(sagaState, data)
                step.finished?.invoke(sagaState, data)
                startFailureFlow(sagaState, data)
            }
            SagaResponseStatus.Failure if sagaState.status == SagaStateStatus.Compensating -> {
                logger.warn("Compensation step {} failed for {}({})", sagaState.sagaStep, this.javaClass.name, sagaState.id)
                step.compensated?.invoke(sagaState, data)
                triggerNextCompensation(sagaState, data)
            }
            SagaResponseStatus.Compensated if sagaState.status == SagaStateStatus.Compensating -> {
                step.compensated?.invoke(sagaState, data)
                triggerNextCompensation(sagaState, data)
            }
            else -> {
                throw InvalidResponseStatusSagaException(sagaState, response)
            }
        }
    }

    private fun triggerNextStep(state: SagaState, data: T) {
        state.sagaStep++
        state.status = SagaStateStatus.Executing
        if (state.sagaStep >= steps.size) {
            completed?.invoke(state, data)
            return cleanup(state, data)
        }

        val step = steps[state.sagaStep]
        repository.save(state)

        helper.emitEvent(step.topic, this, state, SagaEventType.Execute, step.createEventBody(state, data))
    }

    private fun startFailureFlow(state: SagaState, data: T) {
        state.status = SagaStateStatus.Compensating
        state.sagaStep++
        triggerNextCompensation(state, data)
    }

    private fun triggerNextCompensation(state: SagaState, data: T) {
        state.sagaStep--
        if (state.sagaStep < 0) {
            failed?.invoke(state, data)
            return cleanup(state, data)
        }

        val step = steps[state.sagaStep]
        repository.save(state)

        helper.emitEvent(step.topic, this, state, SagaEventType.Compensate, step.createCompensationBody(state, data))
    }

    private fun cleanup(state: SagaState, data: T) {
        finished?.invoke(state, data)
        repository.delete(state)
    }

    override fun __setupInternal(helper: SagaOrchestratorHelper) {
        this.helper = helper
        SagaBuilder<T>().apply(builder).applyTo(this)

        if (receivingTopic == null) throw IllegalStateException("The receiving topic was not set, please use receivingTopic() and set the topic")
        if (steps.isEmpty()) throw IllegalStateException("This orchestrator has no steps defined")

        helper.registrar.addListener(receivingTopic!!, consumerGroup, this::responseListener)
    }

    internal fun addStep(step: SagaStepData<T>) {
        steps.add(step)
    }
}