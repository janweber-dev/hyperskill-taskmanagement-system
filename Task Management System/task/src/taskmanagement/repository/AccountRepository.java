package taskmanagement.repository;

import org.springframework.data.repository.CrudRepository;
import taskmanagement.model.Account;

import java.util.Optional;

public interface AccountRepository extends CrudRepository<Account,Long>{

    Optional<Account> findByEmail(String email);
}
