package com.spring.QuoraApp.services.answer;

import com.spring.QuoraApp.dto.AnswerRequestDTO;
import com.spring.QuoraApp.dto.AnswerResponseDTO;
import com.spring.QuoraApp.mapper.AnswerMapper;
import com.spring.QuoraApp.model.Answer;
import com.spring.QuoraApp.repository.AnswerRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class AnswerService implements IAnswerService {

    private final AnswerRepository answerRepository;

    public AnswerService(AnswerRepository answerRepository) {
        this.answerRepository = answerRepository;
    }

    @Override
    public Mono<AnswerResponseDTO> createAnswer(AnswerRequestDTO answerRequestDTO) {
        Answer answer = Answer.builder()
                .content(answerRequestDTO.getContent())
                .questionId(answerRequestDTO.getQuestionId())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return answerRepository.save(answer)
                .map(AnswerMapper::toAnswerResponseDTO)
                .doOnSuccess(answerResponseDTO -> System.out.println("Answer created successfully for question id : " + answerResponseDTO.getQuestionId()));
    }

    @Override
    public Mono<AnswerResponseDTO> getAnswerById(String id) {
        return answerRepository.findById(id)
                .map(AnswerMapper::toAnswerResponseDTO)
                .doOnSuccess(answerResponseDTO -> System.out.println("Answer fetched successfully"));
    }
}
