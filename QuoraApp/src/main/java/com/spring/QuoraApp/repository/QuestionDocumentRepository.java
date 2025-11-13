package com.spring.QuoraApp.repository;

import com.spring.QuoraApp.model.QuestionElasticDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
@Repository
public interface QuestionDocumentRepository extends ElasticsearchRepository<QuestionElasticDocument, String> {
    Flux<QuestionElasticDocument> findByTitleContainingOrContentContaining(String title, String content);

}
