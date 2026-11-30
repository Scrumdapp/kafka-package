package com.scrumdapp.pkgs.kafka.messages.groups

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic

@KafkaMessageTopic("com.scrumdapp.groups.user_updated.v1")
data class GroupUserUpdatedV1(
    val groupId: Long,
    val userId: Long,
    val isGhost: Boolean,
)