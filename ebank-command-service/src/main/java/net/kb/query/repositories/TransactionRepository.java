package net.kb.ebankcommandservice.repositories;


import net.youssfi.ebankqueryservice.entities.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<AccountTransaction, String> {
}
