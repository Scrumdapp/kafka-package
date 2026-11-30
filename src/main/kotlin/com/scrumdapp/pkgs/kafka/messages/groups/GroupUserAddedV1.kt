package com.scrumdapp.pkgs.kafka.messages.groups

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic


@KafkaMessageTopic("com.scrumdapp.groups.user_added.v1")
data class GroupUserAddedV1(
    val groupId: Long,
    val userId: Long,
    val isGhost: Boolean,
    val isOwner: Boolean,
)

