package dev.relay.platform.exception;

public enum ErrorCode {
    // Account
    ACCOUNT_INVALID_STATE,
    ACCOUNT_NOT_FOUND,
    ACCOUNT_ALREADY_EXISTS,

    // Tier
    TIER_NOT_FOUND,

    // Authentication
    UNAUTHORIZED,
    FORBIDDEN,

    // Generic
    RESOURCE_NOT_FOUND,
    DUPLICATE_RESOURCE,
    INTERNAL_SERVER_ERROR
}
