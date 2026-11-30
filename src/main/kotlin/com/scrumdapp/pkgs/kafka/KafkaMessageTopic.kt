package com.scrumdapp.pkgs.kafka

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class KafkaMessageTopic(
    val default: String
)