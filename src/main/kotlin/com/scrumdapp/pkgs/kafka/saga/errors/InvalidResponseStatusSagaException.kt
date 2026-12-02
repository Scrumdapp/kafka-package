package com.scrumdapp.pkgs.kafka.saga.errors

import com.scrumdapp.pkgs.kafka.saga.SagaResponse
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState

class InvalidResponseStatusSagaException(
    state: SagaState,
    response: SagaResponse,
    cause: Throwable? = null
) : SagaException(state, "Could not match state ${state.status} with response status ${response.status}", cause) {
}