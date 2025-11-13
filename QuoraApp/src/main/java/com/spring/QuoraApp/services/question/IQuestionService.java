package com.spring.QuoraApp.services.question;

import com.spring.QuoraApp.dto.LikeResponseDTO;
import com.spring.QuoraApp.dto.QuestionRequestDTO;
import com.spring.QuoraApp.dto.QuestionResponseDTO;
import com.spring.QuoraApp.model.QuestionElasticDocument;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface IQuestionService {
    Flux<QuestionResponseDTO> fetchAllQuestion(String cursor, int pageSize);
    Mono<QuestionResponseDTO> fetchQuestionFromId(String id);
    Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO);
    Mono<Void> deletedQuestionById(String id);

    Flux<QuestionResponseDTO> fetchQuestionsByPagination(int pageNo, int PageSize, String sortBy,
                                                         String sortDirection);
    Flux<QuestionElasticDocument> searchQuestionByElasticSearch(String query);
}
