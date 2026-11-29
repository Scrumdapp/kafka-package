package com.scrumdapp.saga.test.transactions

import com.scrumdapp.pkgs.kafka.events.SagaEvent
import com.scrumdapp.saga.test.dto.InvalidatePassportSagaEvent
import com.scrumdapp.pkgs.kafka.saga.orchestrator.transaction.SagaTransaction
import org.springframework.stereotype.Component

@Component
class InvalidatePassportTransaction : SagaTransaction<InvalidatePassportSagaEvent>("com.scrumdapp.saga.passports.invalidate", InvalidatePassportSagaEvent::class.java) {
    override fun execute(event: SagaEvent<InvalidatePassportSagaEvent>) {
        if (event.body.userId == 2L) {
            throw Exception("User does not exist")
        }
        logger.info("Received InvalidatePassportTransaction with userId: ${event.body.userId}")
    }

    override fun compensate(event: SagaEvent<InvalidatePassportSagaEvent>) {
        logger.info("Received compensating InvalidatePassportTransaction with userId: ${event.body.userId}")
    }
}