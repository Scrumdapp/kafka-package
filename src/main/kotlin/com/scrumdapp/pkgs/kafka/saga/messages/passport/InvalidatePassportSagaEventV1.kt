package com.scrumdapp.pkgs.kafka.saga.messages.passport

import com.scrumdapp.pkgs.kafka.saga.SagaMessageTopic

@SagaMessageTopic("com.scrumdapp.saga.passport.invalidate_passport.V1")
data class InvalidatePassportSagaEventV1(
    val userId: Long,
)