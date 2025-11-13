package com.spring.QuoraApp.controller;

import com.spring.QuoraApp.dto.AnswerRequestDTO;
import com.spring.QuoraApp.dto.AnswerResponseDTO;
import com.spring.QuoraApp.services.answer.IAnswerService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;

@RestController()
public class AnswerController {

    private final IAnswerService iAnswerService;

    public AnswerController(IAnswerService iAnswerService) {
        this.iAnswerService = iAnswerService;
    }

    public Mono<ServerResponse> createAnswer(ServerRequest serverRequest) {
        Mono<AnswerRequestDTO> answerRequestDTOMono = serverRequest.bodyToMono(AnswerRequestDTO.class).single();

        Mono<AnswerResponseDTO> answerResponseDTO= answerRequestDTOMono
                .flatMap(answerRequestDTO1 -> iAnswerService.createAnswer(answerRequestDTO1));

        URI uri = URI.create("/api/answer");
        return ServerResponse
                .created(uri)
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(answerResponseDTO, AnswerResponseDTO.class);
    }

    public Mono<ServerResponse> getAnswerById(ServerRequest serverRequest) {
        String id = serverRequest.pathVariable("id");

        Mono<AnswerResponseDTO> answerById = iAnswerService.getAnswerById(id);
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(answerById, AnswerResponseDTO.class);
    }
}
