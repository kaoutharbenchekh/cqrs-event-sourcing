package net.kb.ebankcommandservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.kb.ebankcommandservice.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreateEvent {
    private String accountId;
    private double initialeBalance;
    private String currency;
    private AccountStatus status;
}
