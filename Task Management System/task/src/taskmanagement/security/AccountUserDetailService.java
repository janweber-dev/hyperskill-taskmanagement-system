package taskmanagement.security;

import taskmanagement.model.Account;
import org.springframework.stereotype.Service;
import taskmanagement.repository.AccountRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Locale;


@Service
public class AccountUserDetailService implements UserDetailsService {
    private final AccountRepository accountRepository;


    public AccountUserDetailService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email){
        Account account = accountRepository.findByEmail(email.toLowerCase(Locale.ROOT))
                .orElseThrow(() -> new UsernameNotFoundException("Not found"));
    return new AccountUserAdapter(account);
    }

}
