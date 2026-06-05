package com.template.ms_account.infrastructure.adapters.output.mongo.document;


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "sequences")
@Getter
@Setter
public class SequenceDocument {

    @Id
    private String id;
    private long value;
}
