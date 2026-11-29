package net.kb.ebankcommandservice.dto;

public record DebitAccountRequestDTO(
        String accountId, double amount, String currency

) {
}
