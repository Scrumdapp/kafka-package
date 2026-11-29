package com.scrumdapp.saga.test.dto

data class AddUserToGroupSagaEvent(
    val userId: Long,
    val groupId: Long
)