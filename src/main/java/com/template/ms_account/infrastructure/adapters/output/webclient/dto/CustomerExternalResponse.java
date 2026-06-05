package com.template.ms_account.infrastructure.adapters.output.webclient.dto;

import com.template.ms_account.application.shared.enums.CustomerProfile;
import com.template.ms_account.application.shared.enums.CustomerType;
import lombok.*;
import org.openapitools.model.DocumentType;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerExternalResponse {
    private String customerId;

    private CustomerType customerType;

    private CustomerProfile profile;

    private DocumentType documentType;

    private String documentNumber;

    private String email;

    private String phone;

    private String address;

    private String status;
}
