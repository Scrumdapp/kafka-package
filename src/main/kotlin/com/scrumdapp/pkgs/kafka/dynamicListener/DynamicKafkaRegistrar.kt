package com.scrumdapp.pkgs.kafka.dynamicListener

import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer
import org.springframework.kafka.listener.MessageListener
import org.springframework.stereotype.Service
import java.util.concurrent.ConcurrentHashMap

@Service
class DynamicKafkaRegistrar(
    val containerFactory: ConcurrentKafkaListenerContainerFactory<String, String>,
) {
    val containers = ConcurrentHashMap<String, ConcurrentMessageListenerContainer<String, String>>()

    fun addListener(topic: String, consumerGroup: String?, listener: MessageListener<String, String>) {
        if (containers.contains(topic)) {
            throw IllegalArgumentException("Topic $topic already exists")
        }

        val container = containerFactory.createContainer(topic)
        val properties = container.containerProperties
        if (consumerGroup != null) properties.setGroupId(consumerGroup)
        properties.setMessageListener(listener)
        container.start()

        containers[topic] = container
    }

    fun removeListener(topic: String) {
        val container = containers.remove(topic)
            ?: throw IllegalArgumentException("Topic $topic does not exist")

        container.stop()
    }

}