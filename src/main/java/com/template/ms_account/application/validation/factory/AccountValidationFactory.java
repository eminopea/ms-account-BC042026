package com.template.ms_account.application.validation.factory;
import com.template.ms_account.application.validation.ValidationAccountStrategy;
import com.template.ms_account.domain.record.AccountValidationKey;
import org.openapitools.model.AccountType;
import org.openapitools.model.DocumentType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class AccountValidationFactory {

    private final Map<AccountValidationKey, ValidationAccountStrategy> strategies;

    public AccountValidationFactory(List<ValidationAccountStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(
                        ValidationAccountStrategy::supports,
                        Function.identity()
                ));
    }


    public ValidationAccountStrategy getStrategy(
            DocumentType documentType,
            AccountType accountType
    ) {
        AccountValidationKey key = new AccountValidationKey(accountType, documentType);
        return Optional.ofNullable(strategies.get(key))
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                String.format("El tipo de cliente %s no puede tener %s", key.accountType(), key.documentType())

                        )
                );
    }

}
