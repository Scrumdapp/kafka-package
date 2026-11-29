package com.scrumdapp.pkgs.kafka.saga.orchestrator.data

import org.springframework.data.jpa.repository.JpaRepository

interface SagaRepository : JpaRepository<SagaState, Long> {
}