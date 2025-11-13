package com.spring.QuoraApp.repository;

import com.spring.QuoraApp.model.Question;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

@Repository
public interface QuestionRepository extends ReactiveMongoRepository<Question, String> {

    Flux<Question> findAllByCreatedAtGreaterThan(LocalDateTime createdAt, Pageable pageable);
    Flux<Question> findAllBy(Pageable pageable);
}
