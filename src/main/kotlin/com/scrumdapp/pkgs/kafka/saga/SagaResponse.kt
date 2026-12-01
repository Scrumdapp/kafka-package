package com.scrumdapp.pkgs.kafka.saga

data class SagaResponse (
    val topic: String,
    val eventId: String,
    val sagaId: Long,
    val sagaStep: Int,
    val status: SagaResponseStatus
)