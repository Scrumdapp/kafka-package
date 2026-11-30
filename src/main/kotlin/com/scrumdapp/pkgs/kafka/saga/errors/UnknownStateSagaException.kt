package com.scrumdapp.pkgs.kafka.saga.errors

import com.scrumdapp.pkgs.kafka.saga.SagaResponse

class UnknownStateSagaException(
    response: SagaResponse,
    cause: Throwable? = null
) : SagaException(response, "No saga state found with id: ${response.sagaId} (from: ${response.eventId})", cause)