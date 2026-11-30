package com.scrumdapp.pkgs.kafka.messages.checkpoints

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic
import java.util.Date

@KafkaMessageTopic("com.scrumdapp.checkpoints.checkpoint_updated.v1")
data class CheckpointUpdatedV1(
    val checkpointId: Long,
    val sessionId: String,
    val userId: Long,
    val presence: Int?,
    val stars: Int?
)