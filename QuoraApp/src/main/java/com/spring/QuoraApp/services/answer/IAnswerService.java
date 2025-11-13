package com.spring.QuoraApp.services.answer;

import com.spring.QuoraApp.dto.AnswerRequestDTO;
import com.spring.QuoraApp.dto.AnswerResponseDTO;
import reactor.core.publisher.Mono;

public interface IAnswerService {
    Mono<AnswerResponseDTO> createAnswer(AnswerRequestDTO answerRequestDTO);
    Mono<AnswerResponseDTO> getAnswerById(String id);
}
