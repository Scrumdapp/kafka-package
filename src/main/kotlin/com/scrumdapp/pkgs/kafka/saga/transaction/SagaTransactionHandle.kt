package com.scrumdapp.pkgs.kafka.saga.transaction

interface SagaTransactionHandle {
    fun __setupInternal(helper: SagaTransactionHelper)
}