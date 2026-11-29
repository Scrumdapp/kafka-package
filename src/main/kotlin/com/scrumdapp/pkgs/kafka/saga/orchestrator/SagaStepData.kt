package com.scrumdapp.pkgs.kafka.saga.orchestrator

import com.scrumdapp.pkgs.kafka.saga.orchestrator.data.SagaState

data class SagaStepData<T>(
    val topic: String,
    val createEventBody: (model: SagaState, data: T) -> Any,
    val createCompensationBody: (model: SagaState, data: T) -> Any,
    val completed: ((model: SagaState, data: T) -> Unit)?,
    val compensated: ((model: SagaState, data: T) -> Unit)?,
    val failed: ((model: SagaState, data: T) -> Unit)?,
    val finished: ((model: SagaState, data: T) -> Unit)?
)