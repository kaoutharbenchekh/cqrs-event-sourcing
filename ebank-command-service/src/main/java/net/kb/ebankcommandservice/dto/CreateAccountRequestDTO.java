package net.kb.ebankcommandservice.dto;


public record CreateAccountRequestDTO(
        double initialBalance, String currency
) {

}
