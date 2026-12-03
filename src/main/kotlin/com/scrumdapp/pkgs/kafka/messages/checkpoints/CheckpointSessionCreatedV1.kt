package com.scrumdapp.pkgs.kafka.messages.checkpoints

import com.scrumdapp.pkgs.kafka.KafkaMessageTopic
import java.time.LocalDate
import java.time.LocalTime

@KafkaMessageTopic("com.scrumdapp.checkpoints.session_created.v1")
data class CheckpointSessionCreatedV1(
    val sessionId: Long,
    val groupId: Long,
    val ownerId: Long,
    val createdDate: LocalDate,
    val startDate: LocalTime,
    val durationMinutes: Int,
    val name: String
)
