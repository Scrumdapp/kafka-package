package com.scrumdapp.pkgs.kafka.saga.orchestrator

interface SagaOrchestratorHandle {
    fun __setupInternal(processor: SagaOrchestratorHelper)
}