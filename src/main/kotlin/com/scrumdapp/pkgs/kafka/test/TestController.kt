package com.scrumdapp.saga.test

import com.scrumdapp.saga.test.dto.InviteAcceptData
import com.scrumdapp.saga.test.orchestrators.TestOrchestrator
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController


@RestController
class TestController(
    val acceptInviteOrchestrator: TestOrchestrator
) {

    @GetMapping("/users/{userId}/groups/{groupId}")
    fun StartPipeline(
        @PathVariable userId: Long,
        @PathVariable groupId: Long
    ) {
        acceptInviteOrchestrator.execute(InviteAcceptData(userId, groupId))
    }

}