package com.scrumdapp.saga.test.transactions

import com.scrumdapp.pkgs.kafka.events.SagaEvent
import com.scrumdapp.saga.test.dto.AddUserToGroupSagaEvent
import com.scrumdapp.pkgs.kafka.saga.orchestrator.transaction.SagaTransaction
import com.scrumdapp.pkgs.kafka.saga.transaction.SagaTransaction
import org.springframework.stereotype.Component

@Component
class AddUserToGroupTransaction : SagaTransaction<AddUserToGroupSagaEvent>(AddUserToGroupSagaEvent::class.java) {

    override val topic = "com.scrumdapp.saga.test.addUserToGroup"

    override fun execute(event: SagaEvent<AddUserToGroupSagaEvent>) {
        if (event.body.groupId == 2L) {
            throw Exception("Group does not exist")
        }
        logger.info("Received AddUserToGroupSagaEvent with userId: ${event.body.userId}, groupId: ${event.body.groupId}")
    }

    override fun compensate(event: SagaEvent<AddUserToGroupSagaEvent>) {
        logger.info("Received compensating AddUserToGroupSagaEvent with userId: ${event.body.userId}, groupId: ${event.body.groupId}")
    }
}