package net.kb.ebankcommandservice.repositories;

import net.youssfi.ebankqueryservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository
        extends JpaRepository<BankAccount, String> {
}