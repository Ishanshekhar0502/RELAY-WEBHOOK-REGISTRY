CREATE TABLE accounts (
                          id UUID PRIMARY KEY,
                          email VARCHAR(255) NOT NULL,
                          password_hash VARCHAR(255) NOT NULL,
                          name VARCHAR(150),
                          status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
                          created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                          updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),

                          CONSTRAINT uk_accounts_email UNIQUE (email),
                          CONSTRAINT chk_accounts_status
                              CHECK (status IN ('PENDING', 'ACTIVE', 'SUSPENDED'))
);
