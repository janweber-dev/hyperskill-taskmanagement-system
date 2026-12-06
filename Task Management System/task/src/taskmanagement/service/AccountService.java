package taskmanagement.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import taskmanagement.model.entity.Account;
import taskmanagement.repository.AccountRepository;
import taskmanagement.exception.AccountAlreadyExistsException;
import taskmanagement.model.dto.AccountRequest;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    public AccountService(AccountRepository accountRepository, PasswordEncoder passwordEncoder, JwtEncoder jwtEncoder) {
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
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

    public String issueJwtToken(Authentication authentication){
        Instant now = Instant.now();

        JwtClaimsSet claimsSet = JwtClaimsSet.builder()
                .subject(authentication.getName())
                .issuedAt(now)
                .expiresAt(now.plus(15, ChronoUnit.MINUTES))
                .build();

        return this.jwtEncoder.encode(JwtEncoderParameters.from(claimsSet)).getTokenValue();
    }
}
