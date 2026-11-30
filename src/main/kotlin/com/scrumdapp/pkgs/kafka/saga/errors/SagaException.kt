package com.scrumdapp.pkgs.kafka.saga.errors

import com.scrumdapp.pkgs.kafka.saga.SagaResponse
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState

open class SagaException(
    val sagaId: Long,
    val step: Int,
    message: String,
    cause: Throwable? = null,
) : Exception(
    message,
    cause
) {
    constructor(state: SagaState, message: String, cause: Throwable? = null) : this(state.id, state.sagaStep, message, cause)
    constructor(response: SagaResponse, message: String, cause: Throwable? = null) : this(response.sagaId, response.sagaStep, message, cause)
}