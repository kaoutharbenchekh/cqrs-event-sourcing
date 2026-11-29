package net.kb.ebankcommandservice.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.kb.ebankcommandservice.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class ChangeAccountCommand {
    @TargetAggregateIdentifier
    private  String accountID;
    private AccountStatus status;
}
