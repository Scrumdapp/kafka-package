package com.scrumdapp.pkgs.kafka.saga.orchestrator.data

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
class SagaState {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long = 0

    @Column(name = "sage_step")
    var sagaStep: Int = 0

    @Column(name = "status")
    var status: SagaStateStatus = SagaStateStatus.Waiting

    @Column(name = "data", columnDefinition = "varchar(512)", length = 512)
    var data: String = ""
}

enum class SagaStateStatus {
    Waiting,
    Executing,
    Compensating
}