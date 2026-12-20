package net.kb.ebankqueryservice.repository;

import net.kb.ebankqueryservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository
        extends JpaRepository<BankAccount, String> {
}
