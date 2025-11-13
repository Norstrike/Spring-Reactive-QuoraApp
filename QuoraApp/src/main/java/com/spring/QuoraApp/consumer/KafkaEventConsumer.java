package com.spring.QuoraApp.consumer;

import com.spring.QuoraApp.config.KafkaConfig;
import com.spring.QuoraApp.events.ViewCountEvents;
import com.spring.QuoraApp.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class KafkaEventConsumer {

    private final QuestionRepository questionRepository;

    @KafkaListener(topics = KafkaConfig.TOPIC_NAME, groupId = "view-count-consumer", containerFactory = "kafkaListenerContainerFactory")
    public void handleViewCount(ViewCountEvents viewCountEvents) {
        questionRepository.findById(viewCountEvents.getTargetId())
                .flatMap(question -> {
                     if (Objects.nonNull(question.getViews())) {
                         question.setViews(question.getViews() + 1);
                     } else {
                         question.setViews(0);
                     }
                    return questionRepository.save(question);
                }).subscribe(updatedquestion-> {
                    System.out.println("view count update for question id : " + updatedquestion.getId());
                }, error-> {
                    System.out.println("error occurred while updating the view count update for question : " + error.getMessage());
                });

    }
}
