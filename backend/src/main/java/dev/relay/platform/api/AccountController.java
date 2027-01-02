package dev.relay.platform.api;

import dev.relay.application.account.AccountServiceImpl;
import dev.relay.domain.account.Account;
import dev.relay.platform.api.dto.AccountResponse;
import dev.relay.platform.api.dto.CreateAccountRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
    private final AccountServiceImpl accountService;

    public AccountController(AccountServiceImpl accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse createAccount(
        @Valid @RequestBody CreateAccountRequest request) {

        Account account = accountService.createAccount(
            request.email(),
            request.password(),
            request.name()
        );

        return AccountResponse.from(account);
    }
}
