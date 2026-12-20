package net.kb.ebankcommandservice.dtos;


import net.kb.enums.AccountStatus;

public record ChangeAccountStatusRequestDTO(
        String accountId,
        AccountStatus status
) {
}
