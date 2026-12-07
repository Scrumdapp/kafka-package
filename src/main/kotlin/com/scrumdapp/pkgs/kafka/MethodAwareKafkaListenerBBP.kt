package com.scrumdapp.pkgs.kafka

import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.annotation.KafkaListenerAnnotationBeanPostProcessor
import org.springframework.kafka.config.MethodKafkaListenerEndpoint
import org.springframework.kafka.support.TopicPartitionOffset

class MethodAwareKafkaListenerBpp<K : Any, V : Any> : KafkaListenerAnnotationBeanPostProcessor<K, V>() {
    override fun processListener(
        endpoint: MethodKafkaListenerEndpoint<*, *>,
        kafkaListener: KafkaListener,
        bean: Any,
        beanName: String,
        topics: Array<out String>,
        tps: Array<out TopicPartitionOffset>
    ) {
        var mutTopics = topics
        val method = endpoint.method
        for (param in method.parameters) {
            val annotation = param.type.getDeclaredAnnotation(KafkaMessageTopic::class.java) ?: continue
            mutTopics = arrayOf(annotation.default)
            break
        }
        super.processListener(endpoint, kafkaListener, bean, beanName, mutTopics, tps)
    }
}
