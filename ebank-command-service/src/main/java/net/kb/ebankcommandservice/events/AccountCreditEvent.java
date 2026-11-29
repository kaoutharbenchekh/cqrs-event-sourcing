package net.kb.ebankcommandservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.kb.ebankcommandservice.enums.AccountStatus;

@Getter @AllArgsConstructor
public class AccountCreditEvent {
    private String accountId;
    private double amount;
    private String currency;
}
