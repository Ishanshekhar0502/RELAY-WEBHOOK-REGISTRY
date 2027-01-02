package dev.relay.application.account;

import dev.relay.domain.account.Account;
import dev.relay.infrastructure.persistence.account.AccountRepository;
import dev.relay.platform.exception.DuplicateResourceException;
import dev.relay.platform.exception.ErrorCode;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements  AccountService{
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountServiceImpl(AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public Account createAccount(String email, String password, String name){
        if(accountRepository.existsByEmail(email)){
            throw new DuplicateResourceException(ErrorCode.DUPLICATE_RESOURCE,
                "An account with this email already exists");
        }
        String passwordHash = passwordEncoder.encode(password);
        Account account = Account.create(email,passwordHash,name);
        return accountRepository.save(account);
    }
}
