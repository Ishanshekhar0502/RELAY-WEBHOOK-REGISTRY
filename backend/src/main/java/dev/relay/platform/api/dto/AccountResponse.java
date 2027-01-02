package dev.relay.platform.api.dto;

import dev.relay.domain.account.Account;

import java.time.Instant;
import java.util.UUID;

public record AccountResponse(
    UUID id,
    String email,
    String name,
    String status,
    Instant createdAt
) {
    public static AccountResponse from(Account account) {
        return new AccountResponse(
            account.getId(),
            account.getEmail(),
            account.getName(),
            account.getStatus().name(),
            account.getCreatedAt()
        );
    }
}
