package com.spring.QuoraApp.controller;

import com.spring.QuoraApp.dto.QuestionRequestDTO;
import com.spring.QuoraApp.dto.QuestionResponseDTO;
import com.spring.QuoraApp.model.QuestionElasticDocument;
import com.spring.QuoraApp.services.question.IQuestionService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;

@RestController
public class QuestionController {

    private final IQuestionService iQuestionService;

    public QuestionController(IQuestionService iQuestionService) {
        this.iQuestionService = iQuestionService;
    }

    public Mono<ServerResponse> getAllQuestions(ServerRequest serverRequest) {
        String cursor = serverRequest.queryParam("cursor").orElse(null);
        int pageSize = serverRequest.queryParam("pageSize").map(Integer::parseInt).orElse(10);

        Flux<QuestionResponseDTO> questionResponseDTO= iQuestionService.fetchAllQuestion(cursor, pageSize);
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(questionResponseDTO, QuestionResponseDTO.class);
    }


    public Mono<ServerResponse> getQuestionById(ServerRequest serverRequest) {
        String id = serverRequest.pathVariable("id");

        Mono<QuestionResponseDTO> questionResponseDTO = iQuestionService.fetchQuestionFromId(id);
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(questionResponseDTO, QuestionResponseDTO.class);
    }

    public Mono<ServerResponse> getAllQuestionsByAuthorId(ServerRequest serverRequest) {
        Mono<QuestionRequestDTO> questionRequestDTOMono = serverRequest.bodyToMono(QuestionRequestDTO.class);

        Mono<QuestionResponseDTO> questionResponseDTOMono = questionRequestDTOMono
                .flatMap(iQuestionService::createQuestion);
        URI uri = URI.create("/api/questions");
        return ServerResponse
                .created(uri)
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(questionRequestDTOMono, QuestionResponseDTO.class);

    }

    public Mono<ServerResponse> deleteQuestionById(ServerRequest serverRequest) {
        String id = serverRequest.pathVariable("id");
        Mono<Void> voidMono = iQuestionService.deletedQuestionById(id);

        return ServerResponse
                .ok()
                .body(voidMono, Void.class);

    }


    public Mono<ServerResponse> searchQuestions(ServerRequest request) {
        int pageNo = Integer.parseInt(request.queryParam("pageNo").orElse("0"));
        int pageSize = Integer.parseInt(request.queryParam("pageSize").orElse("3"));
        String sortBy = request.queryParam("sortBy").orElse("createAt");
        String sortDir = request.queryParam("sortDir").orElse("DESC");

        Flux<QuestionResponseDTO> result = iQuestionService.fetchQuestionsByPagination(pageNo, pageSize, sortBy, sortDir);

        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(result, QuestionResponseDTO.class);
    }

    public Mono<ServerResponse> searchQuestionByElasticSearch(ServerRequest serverRequest) {
        String query = serverRequest.queryParam("query").orElse(null);
        Flux<QuestionElasticDocument> questionElasticDocumentFlux = iQuestionService
                .searchQuestionByElasticSearch(query);

        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(questionElasticDocumentFlux, QuestionElasticDocument.class);

    }
}
