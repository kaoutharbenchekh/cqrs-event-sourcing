package net.kb.ebankcommandservice.dto;

public record CreditAccountRequestDTO(
       String accountId, double amount, String currency
) {

}
