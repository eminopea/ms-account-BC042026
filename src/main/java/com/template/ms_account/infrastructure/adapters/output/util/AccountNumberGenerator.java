package com.template.ms_account.infrastructure.adapters.output.util;


import lombok.RequiredArgsConstructor;
import org.openapitools.model.AccountType;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AccountNumberGenerator {

    private final SequenceService sequenceService;

    public Mono<String> generate(AccountType accountType) {

        return sequenceService.getNextSequence("account_sequence")
                .map(sequence -> {

                    String prefix = switch (accountType) {
                        case SAVINGS -> "SAV";
                        case CURRENT -> "CUR";
                        case FIXED_TERM -> "FIX";
                    };

                    String bankCode = "001";

                    String formattedSequence = String.format("%08d", sequence);

                    return prefix + "-" + bankCode + "-" + formattedSequence;
                });
    }
}
