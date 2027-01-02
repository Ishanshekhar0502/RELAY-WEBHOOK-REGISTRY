package dev.relay.application.account;

import dev.relay.domain.account.Account;

public interface AccountService {
    Account createAccount(String email, String password, String name);
}
