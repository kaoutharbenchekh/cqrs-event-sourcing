package net.kb.ebankcommandservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.kb.ebankcommandservice.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountStatusChangeEvent {
    private String accountId;
    private AccountStatus status;
}
