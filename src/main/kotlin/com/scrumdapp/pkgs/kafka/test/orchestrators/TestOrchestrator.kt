package com.scrumdapp.saga.test.orchestrators

import com.scrumdapp.pkgs.kafka.saga.orchestrator.SagaOrchestrator
import com.scrumdapp.saga.test.dto.AddUserToGroupSagaEvent
import com.scrumdapp.saga.test.dto.InviteAcceptData
import com.scrumdapp.saga.test.dto.InvalidatePassportSagaEvent
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class TestOrchestrator : SagaOrchestrator<InviteAcceptData>(InviteAcceptData::class.java, {
    val logger = LoggerFactory.getLogger(TestOrchestrator::class.java)

    receivingTopic("com.scrumdapp.saga.test.accept_invite_orchestrator")

    step("com.scrumdapp.saga.groups.add_user") {
        createEventBody { model, data -> AddUserToGroupSagaEvent(data.userId, data.groupId) }
        completed { model, data -> logger.info("Completed step add_user") }
        failed { model, data -> logger.info("Failed step add_user") }
        finished { model, data -> logger.info("Finished step add_user") }
        compensated { model, data -> logger.info("Compensated step add_user") }
    }

    step("com.scrumdapp.saga.passports.invalidate") {
        createEventBody { model, data -> InvalidatePassportSagaEvent(data.userId) }
        completed { model, data -> logger.info("Completed step invalidate_passport") }
        failed { model, data -> logger.info("Failed step invalidate_passport") }
        finished { model, data -> logger.info("Finished step invalidate_passport") }
        compensated { model, data -> logger.info("Compensated step invalidate_passport") }
    }

    finished { model, data ->
        logger.info("Saga finished: $data")
    }
})