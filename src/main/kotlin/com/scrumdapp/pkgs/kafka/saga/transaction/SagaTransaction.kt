package com.scrumdapp.pkgs.kafka.saga.transaction

import com.scrumdapp.pkgs.kafka.saga.SagaEvent
import com.scrumdapp.pkgs.kafka.saga.SagaEventType
import com.scrumdapp.pkgs.kafka.saga.SagaMessageTopic
import com.scrumdapp.pkgs.kafka.saga.SagaResponseStatus
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.slf4j.LoggerFactory

abstract class SagaTransaction<T>(val typeCls: Class<T>): SagaTransactionHandle {

    open val consumerGroup: String? = null

    val topic = typeCls.getAnnotation(SagaMessageTopic::class.java).default
    val logger = LoggerFactory.getLogger(this::class.java)

    private lateinit var helper: SagaTransactionHelper

    protected abstract fun execute(event: SagaEvent<T>)
    protected abstract fun compensate(event: SagaEvent<T>)

    override fun __setupInternal(helper: SagaTransactionHelper) {
        this.helper = helper
        helper.registrar.addListener(topic, consumerGroup, this::listener)
    }

    private fun listener(record: ConsumerRecord<String, String>) {
        val event = helper.parseJsonEvent(record.value(), typeCls)

        when (event.type) {
            SagaEventType.Execute -> handleExecuteEvent(event)
            SagaEventType.Compensate -> handleCompensateEvent(event)
        }
    }

    private fun handleExecuteEvent(event: SagaEvent<T>) {
        var status: SagaResponseStatus
        try {
            execute(event)
            status = SagaResponseStatus.Success
        } catch (ex: Exception) {
            logger.error(ex.message, ex)
            status = SagaResponseStatus.Failure
        }

        helper.emitEvent(event, status)
    }

    private fun handleCompensateEvent(event: SagaEvent<T>) {
        var status: SagaResponseStatus
        try {
            compensate(event)
            status = SagaResponseStatus.Compensated
        } catch (ex: Exception) {
            logger.error(ex.message, ex)
            status = SagaResponseStatus.Failure
        }

        helper.emitEvent(event, status)
    }

}

