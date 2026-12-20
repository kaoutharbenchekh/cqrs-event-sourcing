package net.kb.ebankqueryservice.repository;

import net.kb.ebankqueryservice.entities.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<AccountTransaction, String> {
}
