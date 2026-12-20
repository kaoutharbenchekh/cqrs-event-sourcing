package net.kb.ebankcommandservice.dtos;

public record CreateAccountRequestDTO(
        double initialBalance, String currency
) {
}
