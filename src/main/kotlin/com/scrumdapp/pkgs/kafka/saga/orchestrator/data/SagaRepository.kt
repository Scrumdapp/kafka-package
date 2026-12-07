package com.scrumdapp.pkgs.kafka.saga.orchestrator.data

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
@ConditionalOnProperty(
    prefix = "scrumdapp.saga",
    name = [ "enabled" ],
    havingValue = "true"
)
interface SagaRepository : JpaRepository<SagaState, Long> {
}