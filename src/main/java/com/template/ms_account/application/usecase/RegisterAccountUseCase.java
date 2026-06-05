package com.template.ms_account.application.usecase;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.template.ms_account.application.validation.ValidationAccountStrategy;
import com.template.ms_account.application.validation.factory.AccountValidationFactory;
import com.template.ms_account.domain.event.AccountCreatedEvent;
import com.template.ms_account.domain.model.AccountModel;
import com.template.ms_account.domain.port.input.AccountPort;
import com.template.ms_account.domain.port.output.AccountEventPort;
import com.template.ms_account.domain.port.output.CardClientPort;
import com.template.ms_account.domain.port.output.CustomerClientPort;
import com.template.ms_account.infrastructure.adapters.output.webclient.dto.CustomerExternalResponse;
import lombok.RequiredArgsConstructor;
import org.openapitools.model.AccountStatus;
import org.openapitools.model.BaseAccountRequest;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class RegisterAccountUseCase {
    private final AccountPort customerPort;
    private final AccountValidationFactory factory;
    private final CustomerClientPort customerClient;
    private final CardClientPort cardClientPort;
    private final AccountEventPort eventPort;

    public Mono<AccountModel> executeCreateAccount(BaseAccountRequest request) {

        Mono<CustomerExternalResponse> customerMono =
                customerClient.getCustomer(request.getDocumentNumber());

        Mono<Boolean> hasCardMono =
                cardClientPort.hasCreditCard(request.getDocumentNumber());

        Mono<Boolean> hasAccountMono = customerPort.existsAccountByCustomerIDAndAccountType(
                request.getDocumentNumber(), request.getAccountType());

        return Mono.zip(customerMono, hasCardMono, hasAccountMono)
                .flatMap(tuple -> {

                    CustomerExternalResponse customer = tuple.getT1();
                    Boolean hasCard = tuple.getT2();
                    Boolean hasAccount = tuple.getT3();

                    ValidationAccountStrategy strategy =
                            factory.getStrategy(
                                    request.getDocumentType(),
                                    request.getAccountType()
                            );

                    //  VALIDACIÓN
                    strategy.validate(request, customer, hasCard, hasAccount);

                    //  GUARDAR
                    return customerPort.createAccount(request,customer);
                })
                .flatMap(saved -> {

                    AccountCreatedEvent event =  AccountCreatedEvent.builder()
                            .accountCustomerId(saved.getCustomerID())
                            .accountNumber(saved.getAccountNumber())
                            .customerDocumentNumber(saved.getDocumentNumber())
                            .accountType(saved.getAccountType())
                            .build();

                    // PUBLICAR EVENTO KAFKA
                    try {
                        return eventPort.publishAccountCreated(event)
                                .thenReturn(saved);
                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(e);
                    }
                });
    }

}
