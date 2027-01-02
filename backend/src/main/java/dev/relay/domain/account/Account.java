package dev.relay.domain.account;

import dev.relay.platform.exception.ErrorCode;
import dev.relay.platform.exception.InvalidStateException;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.*;


import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false,unique = true,length = 255)
    private String email;
    @Column(name = "password_hash",nullable = false)
    private String passwordHash;
    @Column(length = 150)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private AccountStatus status = AccountStatus.PENDING;
    @Column(name = "created_at",nullable = false,updatable = false)
    private Instant createdAt;
    @Column(name = "updated_at",nullable = false)
    private Instant updatedAt;
    protected Account() {
        // Required by JPA
    }

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
    public void activate() {
        if (status != AccountStatus.PENDING) {
            throw new InvalidStateException(
                ErrorCode.ACCOUNT_INVALID_STATE,
                "Only pending accounts can be activated"
            );
        }
        this.status = AccountStatus.ACTIVE;
    }

    public void suspend() {
        if (status != AccountStatus.ACTIVE) {
            throw new InvalidStateException(
                ErrorCode.ACCOUNT_INVALID_STATE,
                "Only active accounts can be suspended"
            );
        }
        this.status = AccountStatus.SUSPENDED;
    }
    public static Account create(String email, String passwordHash, String name) {
        Account account = new Account();
        account.email = email;
        account.passwordHash = passwordHash;
        account.name = name;
        account.status = AccountStatus.PENDING;
        return account;
    }
    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public AccountStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
