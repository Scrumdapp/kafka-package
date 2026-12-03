package com.scrumdapp.pkgs.kafka.messages.checkpoints

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic
import java.util.Date

@KafkaMessageTopic("com.scrumdapp.checkpoints.session_created.v1")
data class CheckpointSessionCreatedV1(
    val sessionId: Long,
    val groupId: Long,
    val ownerId: Long,
    val createdDate: Date,
    val startDate: Date,
    val durationMinutes: Int,
    val name: String
)
