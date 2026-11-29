package net.kb.ebankcommandservice.aggregate;

import lombok.extern.slf4j.Slf4j;
import net.kb.ebankcommandservice.commands.ChangeAccountCommand;
import net.kb.ebankcommandservice.commands.CreateAccountCommand;
import net.kb.ebankcommandservice.commands.CreditAccountCommand;
import net.kb.ebankcommandservice.commands.DebitAccountCommand;
import net.kb.ebankcommandservice.enums.AccountStatus;
import net.kb.ebankcommandservice.events.AccountCreateEvent;
import net.kb.ebankcommandservice.events.AccountCreditEvent;
import net.kb.ebankcommandservice.events.AccountDebitEvent;
import net.kb.ebankcommandservice.events.AccountStatusChangeEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private String currency;
    private AccountStatus status;

    // pour axon framework
    public AccountAggregate() {
    }

    @CommandHandler // subscribe vers bus de commande
    // fonction de decision
    public AccountAggregate(CreateAccountCommand command) {
        log.info("***************** CreateAccountCommand received* **************");
        if (command.getInitialBalance() <=0 ) throw new RuntimeException("Initial balance doit etre positive");
        AggregateLifecycle.apply(new AccountCreateEvent(
                command.getAccountID(),
                command.getInitialBalance(),
                command.getCurrency(),
                AccountStatus.CREATED
        ));
    }

    @CommandHandler
    public void handle(ChangeAccountCommand command) {
        log.info("***************** ChangeAccountCommand received* **************");
        if (this.status.equals(command.getStatus())) throw new RuntimeException("Account is already in this status");
        AggregateLifecycle.apply(new AccountStatusChangeEvent(
                command.getAccountID(),
                command.getStatus()
        ));
    }

    @CommandHandler // subscribe vers bus de commande
    // fonction de decision
    public void handle(CreditAccountCommand command) {
        log.info("***************** CreditAccountCommand received* **************");
        if (command.getAmount() <=0 ) throw new RuntimeException("Initial balance doit etre positive");
        if (!this.status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("Account not activated");
        AggregateLifecycle.apply(new AccountCreditEvent(
                command.getAccountID(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    @CommandHandler // subscribe vers bus de commande
    // fonction de decision
    public void handle(DebitAccountCommand command) {
        log.info("***************** DebitAccountCommand received* **************");
        if (command.getAmount() <=0 ) throw new RuntimeException("Initial balance doit etre positive");
        if (!this.status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("Account not activated");
        if (this.balance < command.getAmount()) throw new RuntimeException("Insufficient balance");
        AggregateLifecycle.apply(new AccountDebitEvent(
                command.getAccountID(),
                command.getAmount(),
                command.getCurrency()
        ));
    }

    // fonction d evolution
    @EventSourcingHandler
    public void on(AccountCreateEvent event){

        log.info("=========== AccountCreateEvent occured =============");
        this.accountId = event.getAccountId();
        this.balance = event.getInitialeBalance();
        this.currency = event.getCurrency();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(AccountCreditEvent event){

        log.info("=========== AccountCreditEvent occured =============");
        this.accountId = event.getAccountId();
        this.balance = this.balance + event.getAmount();
    }

    @EventSourcingHandler
    public void on(AccountStatusChangeEvent event){

        log.info("=========== AccountStatusChangeEvent occured =============");
        this.accountId = event.getAccountId();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(AccountDebitEvent event){

        log.info("=========== AccountDebitEvent occured =============");
        this.accountId = event.getAccountId();
        this.balance = this.balance - event.getAmount();
    }

}
