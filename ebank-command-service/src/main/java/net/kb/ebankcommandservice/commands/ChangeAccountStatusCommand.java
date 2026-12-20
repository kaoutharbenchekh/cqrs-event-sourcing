package net.kb.ebankcommandservice.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.kb.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter @AllArgsConstructor
public class ChangeAccountStatusCommand {
    @TargetAggregateIdentifier
    private String accountId;
    private AccountStatus status;
}
