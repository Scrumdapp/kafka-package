package com.scrumdapp.pkgs.kafka.messages.groups

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic


@KafkaMessageTopic("com.scrumdapp.groups.settings_updated.v1")
data class GroupSettingsUpdatedV1(
    val groupId: Long,
    val userId: Long,
    val isGhost: Boolean,
    val isOwner: Boolean,
)

