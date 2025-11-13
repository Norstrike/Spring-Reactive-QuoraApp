package com.spring.QuoraApp.services.question;

import com.spring.QuoraApp.dto.QuestionRequestDTO;
import com.spring.QuoraApp.dto.QuestionResponseDTO;
import com.spring.QuoraApp.events.ViewCountEvents;
import com.spring.QuoraApp.mapper.QuestionMapper;
import com.spring.QuoraApp.model.Question;
import com.spring.QuoraApp.model.QuestionElasticDocument;
import com.spring.QuoraApp.producer.KafkaEventProducer;
import com.spring.QuoraApp.repository.QuestionDocumentRepository;
import com.spring.QuoraApp.repository.QuestionRepository;
import com.spring.QuoraApp.util.CursorUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionService implements IQuestionService {

    private final QuestionRepository questionRepository;
    private final KafkaEventProducer kafkaEventProducer;
    private final IQuestionIndexService iQuestionIndexService;
    private final QuestionDocumentRepository questionDocumentRepository;

    @Override
    public Flux<QuestionResponseDTO> fetchAllQuestion(String cursor, int pageSize) {
        if (CursorUtil.isCursorValueParsable(cursor)) {
            LocalDateTime createdAt = CursorUtil.ParseCursorValue(cursor);
            return questionRepository.findAllByCreatedAtGreaterThan(createdAt,
                    PageRequest.ofSize(pageSize))
                    .map(QuestionMapper::toQuestionResponseDTO);
        } else {
            return questionRepository.findAll()
                    .map(QuestionMapper::toQuestionResponseDTO);
        }
    }

    @Override
    public Mono<QuestionResponseDTO> fetchQuestionFromId(String id) {
        return questionRepository.findById(id)
                .map(QuestionMapper::toQuestionResponseDTO)
                .doOnSuccess(questionResponseDTO -> {
                    System.out.println("Question Id fetched Successfully");
                    ViewCountEvents viewCountEvent = ViewCountEvents.builder()
                            .targetId(id)
                            .targetType("questions")
                            .timestamp(LocalDateTime.now())
                            .build();
                    kafkaEventProducer.sendViewCountEvent(viewCountEvent);
                });

    }

    @Override
    public Mono<QuestionResponseDTO> createQuestion(QuestionRequestDTO questionRequestDTO) {
        Question question = Question
                .builder()
                .title(questionRequestDTO.getTitle())
                .content(questionRequestDTO.getContent())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now()).build();

        return questionRepository.save(question)
                .map(QuestionMapper::toQuestionResponseDTO)
                .doOnSuccess(questionResponseDTO -> {
                    log.info("Question inserted Successfully for: {}", questionResponseDTO.getId());
                    iQuestionIndexService.createQuestionIndex(question);
                })
                .doOnError(error -> log.warn("Question not inserted successfully for: {}", error));
    }

    @Override
    public Mono<Void> deletedQuestionById(String id) {
        return questionRepository.deleteById(id);
    }

    @Override
    public Flux<QuestionResponseDTO> fetchQuestionsByPagination(int pageNo, int pageSize, String sortBy, String sortDirection) {
        Sort sort;
        if ("DESC".equals(sortDirection)) {
            sort =  Sort.by(sortBy).descending();
        } else sort = Sort.by(sortBy).ascending();
        PageRequest pageRequest = PageRequest.of(pageNo, pageSize, sort);
        return questionRepository.findAllBy(pageRequest)
                .map(QuestionMapper::toQuestionResponseDTO);

    }

    @Override
    public Flux<QuestionElasticDocument> searchQuestionByElasticSearch(String query) {
        return questionDocumentRepository.findByTitleContainingOrContentContaining(query, query);
    }
}
