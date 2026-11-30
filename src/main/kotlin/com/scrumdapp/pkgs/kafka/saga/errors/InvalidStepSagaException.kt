package com.scrumdapp.pkgs.kafka.saga.errors

import com.scrumdapp.pkgs.kafka.saga.SagaResponse
import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState

class InvalidStepSagaException(
    state: SagaState,
    response: SagaResponse,
    cause: Throwable? = null
) : SagaException(state, "Expected step ${state.sagaStep} but received step ${response.sagaStep}", cause) {
}