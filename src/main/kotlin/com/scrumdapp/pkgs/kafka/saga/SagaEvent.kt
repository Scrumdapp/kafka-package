package com.scrumdapp.pkgs.kafka.saga

data class SagaEvent<T>(
    val topic: String,
    val type: SagaEventType,
    val receivingTopic: String,
    val eventId: String,
    val sagaId: Long,
    val eventStep: Int,
    val body: T
)