package net.kb.ebankcommandservice.dto;

import net.kb.ebankcommandservice.enums.AccountStatus;

public record ChangeAccountStatusDTO(
        String accountId,AccountStatus status
) {
}
