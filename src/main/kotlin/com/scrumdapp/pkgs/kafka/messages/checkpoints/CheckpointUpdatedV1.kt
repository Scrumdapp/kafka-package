package com.scrumdapp.pkgs.kafka.messages.checkpoints

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic

@KafkaMessageTopic("com.scrumdapp.checkpoints.checkpoint_updated.v1")
data class CheckpointUpdatedV1(
    val checkpointId: Long,
    val sessionId: Long,
    val groupId: Long,
    val userId: Long,
    val presence: Int?,
    val stars: Int?,
    val comment: String?,
    val impediment: String?,
)