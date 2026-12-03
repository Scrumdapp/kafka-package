package com.scrumdapp.pkgs.kafka.saga

enum class SagaResponseStatus {
    Success,
    Failure,
    Compensated,
}