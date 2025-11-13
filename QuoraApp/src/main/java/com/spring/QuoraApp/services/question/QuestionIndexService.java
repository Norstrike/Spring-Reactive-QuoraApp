package com.spring.QuoraApp.services.question;

import com.spring.QuoraApp.model.Question;
import com.spring.QuoraApp.model.QuestionElasticDocument;
import com.spring.QuoraApp.repository.QuestionDocumentRepository;
import org.springframework.stereotype.Service;

@Service
public class QuestionIndexService implements IQuestionIndexService {

    private final QuestionDocumentRepository questionDocumentRepository;

    public QuestionIndexService(QuestionDocumentRepository questionDocumentRepository) {
        this.questionDocumentRepository = questionDocumentRepository;
    }

    @Override
    public void createQuestionIndex(Question question) {
        QuestionElasticDocument questionElasticDocument = QuestionElasticDocument.builder()
                .id(question.getId())
                .title(question.getTitle())
                .content(question.getContent())
                .build();
        questionDocumentRepository.save(questionElasticDocument);
    }
}
