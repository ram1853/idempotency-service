package com.idempotency.service.common.config;

public enum RequestState {
    PROCEED,
    IN_PROGRESS,
    COMPLETED,
    HASH_MISMATCH,
    NOT_FOUND,
    INVALID_STATE
}
