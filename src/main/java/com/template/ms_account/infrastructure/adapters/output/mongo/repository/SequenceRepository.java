package com.template.ms_account.infrastructure.adapters.output.mongo.repository;


import com.template.ms_account.infrastructure.adapters.output.mongo.document.SequenceDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository; 

public interface SequenceRepository
        extends ReactiveMongoRepository<SequenceDocument, String> {
}

