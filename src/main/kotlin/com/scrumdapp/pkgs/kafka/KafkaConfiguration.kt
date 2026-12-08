package com.scrumdapp.pkgs.kafka

import org.apache.kafka.common.serialization.StringDeserializer
import org.apache.kafka.common.serialization.StringSerializer
import org.springframework.boot.kafka.autoconfigure.KafkaConfigBuilder
import org.springframework.boot.kafka.autoconfigure.KafkaProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.annotation.EnableKafka
import org.springframework.kafka.annotation.KafkaListenerAnnotationBeanPostProcessor
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory
import org.springframework.kafka.config.KafkaListenerConfigUtils
import org.springframework.kafka.core.ConsumerFactory
import org.springframework.kafka.core.DefaultKafkaConsumerFactory
import org.springframework.kafka.core.DefaultKafkaProducerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.core.ProducerFactory
import org.springframework.kafka.support.converter.JacksonJsonMessageConverter
import org.springframework.kafka.support.serializer.JacksonJsonSerializer

@EnableKafka
@Configuration
class KafkaConfiguration {

    @Bean
    fun kafkaService(
        template: KafkaTemplate<String, String>
    ): KafkaService {
        return KafkaService(template)
    }

    @Bean
    fun dynamicKafkaRegistrar(
        containerFactory: ConcurrentKafkaListenerContainerFactory<String, String>
    ): DynamicKafkaRegistrar {
        return DynamicKafkaRegistrar(containerFactory)
    }

    @Bean(name = [KafkaListenerConfigUtils.KAFKA_LISTENER_ANNOTATION_PROCESSOR_BEAN_NAME])
    fun kafkaListenerAnnotationBeanPostProcessor(): KafkaListenerAnnotationBeanPostProcessor<Any, Any> {
        return MethodAwareKafkaListenerBpp()
    }

    @Bean
    fun producerFactory(kafkaProperties: KafkaProperties): ProducerFactory<String, String> {
        val props = KafkaConfigBuilder.of(kafkaProperties).producer().build()

        return DefaultKafkaProducerFactory(
            props,
            StringSerializer(),
            JacksonJsonSerializer()
        )
    }

    @Bean
    fun consumerFactory(kafkaProperties: KafkaProperties): ConsumerFactory<String, String> {
        val props = KafkaConfigBuilder.of(kafkaProperties).consumer().build()

        return DefaultKafkaConsumerFactory(
            props,
            StringDeserializer(),
            StringDeserializer()
        )
    }

    @Bean
    fun kafkaTemplateFactory(
        producerFactory: ProducerFactory<String, String>,
    ): KafkaTemplate<String, String> {
        return KafkaTemplate(producerFactory)
    }

    @Bean
    fun kafkaListenerContainerFactory(
        consumerFactory: ConsumerFactory<String, String>
    ): ConcurrentKafkaListenerContainerFactory<String, String> {
        return ConcurrentKafkaListenerContainerFactory<String, String>().apply {
            setConsumerFactory(consumerFactory)
            setRecordMessageConverter(JacksonJsonMessageConverter())
        }
    }
}