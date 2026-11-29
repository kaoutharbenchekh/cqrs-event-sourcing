package net.kb.ebankcommandservice.controllers;

import net.kb.ebankcommandservice.commands.ChangeAccountCommand;
import net.kb.ebankcommandservice.commands.CreateAccountCommand;
import net.kb.ebankcommandservice.commands.CreditAccountCommand;
import net.kb.ebankcommandservice.commands.DebitAccountCommand;
import net.kb.ebankcommandservice.dto.ChangeAccountStatusDTO;
import net.kb.ebankcommandservice.dto.CreateAccountRequestDTO;
import net.kb.ebankcommandservice.dto.CreditAccountRequestDTO;
import net.kb.ebankcommandservice.dto.DebitAccountRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/command/accounts")
public class EbankCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public EbankCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }

    @PostMapping("/create")
    public CompletableFuture<String> createAccount(CreateAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new CreateAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
        return response;

    }

    @PostMapping("/credit/{accountId}")
    public CompletableFuture<String> creditAccount(@PathVariable String accountId,
                                                   @RequestBody CreditAccountRequestDTO request) {
        return commandGateway.send(new CreditAccountCommand(
                accountId, request.amount(), request.currency()));
    }

    @PostMapping("/debit/{accountId}")
    public CompletableFuture<String> debitAccount(@PathVariable String accountId,
                                                  @RequestBody DebitAccountRequestDTO request) {
        return commandGateway.send(new DebitAccountCommand(
                accountId, request.amount(), request.currency()));
    }

    @PostMapping("/changeAccountStatus/{accountId}")
    public CompletableFuture<String> changeAccount(@PathVariable String accountId,
                                                   @RequestBody ChangeAccountStatusDTO request) {
        return commandGateway.send(new ChangeAccountCommand(accountId, request.status()));
    }



    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exceptionHandler(Exception e){
        return e.getMessage();
    }

    @GetMapping("/eventStore/{accountId}")
    public Stream eventStore(String accountId){
        return eventStore.readEvents(accountId).asStream();
    }
}
