package com.spring.QuoraApp.repository;

import com.spring.QuoraApp.model.Like;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class LikeCustomRepository {
    @Autowired
    private ReactiveMongoTemplate mongoTemplate;

    public Mono<Like> updateLikeTypeByIdAndTargetId(String id, String targetId, boolean likeType) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id)
                .and("targetId").is(targetId));

        Update update = new Update();
        update.set("likeType", likeType);

        return mongoTemplate.findAndModify(query, update, Like.class);

    }
}
