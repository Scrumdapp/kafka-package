package com.scrumdapp.pkgs.kafka.saga.orchestrator.data

enum class SagaStateStatus {
    Waiting,
    Executing,
    Compensating
}