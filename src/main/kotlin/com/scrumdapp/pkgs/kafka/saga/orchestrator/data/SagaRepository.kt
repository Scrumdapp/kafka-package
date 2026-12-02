package com.scrumdapp.pkgs.kafka.saga.orchestrator.data

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface SagaRepository : JpaRepository<SagaState, Long> {
}