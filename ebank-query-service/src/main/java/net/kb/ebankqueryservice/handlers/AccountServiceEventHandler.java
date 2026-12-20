package net.kb.ebankqueryservice.handlers;

import lombok.extern.slf4j.Slf4j;
import net.kb.ebank.events.AccountCreatedEvent;
import net.kb.ebank.events.AccountCreditedEvent;
import net.kb.ebank.events.AccountDebitedEvent;
import net.kb.ebank.events.AccountStatusChangedEvent;
import net.kb.ebankqueryservice.entities.AccountTransaction;
import net.kb.ebankqueryservice.entities.BankAccount;
import net.kb.ebankqueryservice.entities.TransactionType;
import net.kb.ebankqueryservice.queries.GetAllAccounts;
import net.kb.ebankqueryservice.repository.AccountRepository;
import net.kb.ebankqueryservice.repository.TransactionRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@Slf4j
public class AccountServiceEventHandler {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    public AccountServiceEventHandler(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }
    @EventHandler
    public void on(AccountCreatedEvent event, EventMessage eventMessage){
        log.info("=========== AccountCreatedEvent Received =========");
        BankAccount bankAccount =
                 BankAccount.builder()
                         .accountId(event.getAccountId())
                         .balance(event.getInitialBalance())
                         .createdAt(eventMessage.getTimestamp())
                         .status(event.getStatus())
                         .currency(event.getCurrency())
                         .build();
         accountRepository.save(bankAccount);
    }
    @EventHandler
    public void on(AccountCreditedEvent event, EventMessage eventMessage){
        log.info("=========== AccountCreditedEvent Received =========");
        BankAccount bankAccount = accountRepository.findById(event.getAccountId())
                        .get();
        bankAccount.setBalance(bankAccount.getBalance()+event.getAmount());
        BankAccount savedAccount = accountRepository.save(bankAccount);
        AccountTransaction accountTransaction=
                AccountTransaction.builder()
                        .id(eventMessage.getIdentifier())
                        .amount(event.getAmount())
                        .type(TransactionType.CREDIT)
                        .bankAccount(savedAccount)
                        .timestamp(eventMessage.getTimestamp())
                        .build();
        transactionRepository.save(accountTransaction);
    }

    @EventHandler
    public void on(AccountDebitedEvent event, EventMessage eventMessage){
        log.info("=========== AccountDebitedEvent Received =========");
        BankAccount bankAccount = accountRepository.findById(event.getAccountId())
                .get();
        bankAccount.setBalance(bankAccount.getBalance()-event.getAmount());
        BankAccount savedAccount = accountRepository.save(bankAccount);
        AccountTransaction accountTransaction=
                AccountTransaction.builder()
                        .id(eventMessage.getIdentifier())
                        .amount(event.getAmount())
                        .type(TransactionType.DEBIT)
                        .bankAccount(savedAccount)
                        .timestamp(eventMessage.getTimestamp())
                        .build();
        transactionRepository.save(accountTransaction);
    }
    @EventHandler
    public void on(AccountStatusChangedEvent event, EventMessage eventMessage){
        log.info("=========== AccountStatusChangedEvent Received =========");
        BankAccount bankAccount = accountRepository.findById(event.getAccountId())
                .get();
        bankAccount.setStatus(event.getNewStatus());
        accountRepository.save(bankAccount);
    }
    @QueryHandler
    public List<BankAccount> on(GetAllAccounts query){
        return accountRepository.findAll();
    }
}
