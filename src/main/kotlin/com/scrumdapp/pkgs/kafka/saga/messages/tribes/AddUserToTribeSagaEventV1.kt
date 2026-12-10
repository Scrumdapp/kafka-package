package com.scrumdapp.pkgs.kafka.saga.messages.tribes

import com.scrumdapp.pkgs.kafka.saga.SagaMessageTopic

@SagaMessageTopic("com.scrumdapp.saga.tribes.add_user.V1")
data class AddUserToTribeSagaEventV1(
    val userId: Long,
    val tribeId: Long,
)