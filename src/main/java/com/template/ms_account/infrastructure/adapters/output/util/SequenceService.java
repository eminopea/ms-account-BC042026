package com.template.ms_account.infrastructure.adapters.output.util;


import com.template.ms_account.infrastructure.adapters.output.mongo.document.SequenceDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class SequenceService {

    private final ReactiveMongoTemplate mongoTemplate;

    public Mono<Long> getNextSequence(String sequenceName) {

        Query query = new Query(Criteria.where("_id").is(sequenceName));

        Update update = new Update().inc("value", 1);

        FindAndModifyOptions options = new FindAndModifyOptions()
                .returnNew(true)
                .upsert(true); 

        return mongoTemplate.findAndModify(
                        query,
                        update,
                        options,
                        SequenceDocument.class
                )
                .map(SequenceDocument::getValue);
    }
}

