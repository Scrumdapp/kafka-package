package com.scrumdapp.pkgs.kafka.messages.groups

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic

@KafkaMessageTopic("com.scrumdapp.groups.user_removed.v1")
data class GroupUserRemovedV1(
    val groupId: Long,
    val userId: Long,
)