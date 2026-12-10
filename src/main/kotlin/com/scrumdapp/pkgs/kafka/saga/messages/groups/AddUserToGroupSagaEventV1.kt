package com.scrumdapp.pkgs.kafka.saga.messages.groups

import com.scrumdapp.pkgs.kafka.saga.SagaMessageTopic

@SagaMessageTopic("com.scrumdapp.saga.groups.add_user.v1")
data class AddUserToGroupsSagaEventV1(
    val userId: Long,
    val groupIds: List<Long>,
    val asGhost: Boolean,
)