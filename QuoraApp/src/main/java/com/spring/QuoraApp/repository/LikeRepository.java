package com.spring.QuoraApp.repository;

import com.spring.QuoraApp.model.Like;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface LikeRepository extends ReactiveMongoRepository<Like, Integer> {
    @Query(value = "{targetId: ?0, targetType: ?1}", count = true)
    Mono<Long> countByTargetIdAndTargetType(String targetId, String targetType);
}
