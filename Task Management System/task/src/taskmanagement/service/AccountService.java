package taskmanagement.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import taskmanagement.model.Account;
import taskmanagement.repository.AccountRepository;
import taskmanagement.exception.AccountAlreadyExistsException;
import taskmanagement.request.AccountRequest;
import java.util.Locale;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void accounts(AccountRequest accountRequest){
        this.checkIfEmailIsPresent(accountRequest);
        this.createNewAccount(accountRequest);
    }

    private void checkIfEmailIsPresent(AccountRequest accountRequest){
        Optional<Account> account = accountRepository.findByEmail(accountRequest.email().toLowerCase(Locale.ROOT));

        if(account.isPresent()) throw new AccountAlreadyExistsException("Account already exists");
    }

    private void createNewAccount(AccountRequest accountRequest){
        Account account = new Account(
                accountRequest.email().toLowerCase(Locale.ROOT),
                passwordEncoder.encode(accountRequest.password())
        );

        accountRepository.save(account);

    }
}
