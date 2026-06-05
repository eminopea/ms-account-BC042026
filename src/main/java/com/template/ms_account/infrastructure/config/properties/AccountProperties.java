package com.template.ms_account.infrastructure.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
@ConfigurationProperties(prefix = "account")
@Getter
@Setter
public class AccountProperties {

    private Savings savings;
    private Current current;
    private FixedTerm fixedTerm;

    @Getter
    @Setter
    public static class Savings {
        private Integer maxTransactions;
    }

    @Getter
    @Setter
    public static class Current {
        private BigDecimal maintenanceFee;
    }

    @Getter
    @Setter
    public static class FixedTerm {
        private Integer allowedDay;
    }
}
