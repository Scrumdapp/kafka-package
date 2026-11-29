package com.scrumdapp.pkgs.kafka.events

data class SagaEvent<T>(
    val topic: String,
    val type: SagaEventType,
    val receivingTopic: String,
    val eventId: String,
    val sagaId: Long,
    val eventStep: Int,
    val body: T
)

data class SagaResponse (
    val topic: String,
    val eventId: String,
    val sagaId: Long,
    val sagaStep: Int,
    val status: SagaResponseStatus
)

enum class SagaEventType {
    Execute,
    Compensate
}

enum class SagaResponseStatus {
    Success,
    Failure,
    Compensated,
}