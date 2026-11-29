package net.kb.ebankcommandservice.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class CreateAccountCommand {
    @TargetAggregateIdentifier
    private  String accountID;
    private double initialBalance;
    private String currency;
}
