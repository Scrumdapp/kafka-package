package com.scrumdapp.pkgs.kafka.configuration

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class KafkaMessageTopic(
    val default: String
)
