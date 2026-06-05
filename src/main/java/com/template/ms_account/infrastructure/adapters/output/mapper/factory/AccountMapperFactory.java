package com.template.ms_account.infrastructure.adapters.output.mapper.factory;

import com.template.ms_account.infrastructure.adapters.output.mapper.AccountMapper;
import org.openapitools.model.AccountType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class AccountMapperFactory {
    private final Map<AccountType, AccountMapper> mappers;

    public AccountMapperFactory(List<AccountMapper> mapperList) {
        this.mappers = mapperList.stream()
                .collect(Collectors.toMap(
                        AccountMapper::supports,
                        Function.identity()
                ));
    }

    public AccountMapper getMapper(AccountType type) {
        return Optional.ofNullable(mappers.get(type))
                .orElseThrow(() -> new RuntimeException("No mapper for type: " + type));
    }
}
