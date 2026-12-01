package com.scrumdapp.pkgs.kafka.saga

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class SagaMessageTopic(val default: String)
