package com.spring.QuoraApp.mapper;

import com.spring.QuoraApp.dto.QuestionResponseDTO;
import com.spring.QuoraApp.model.Question;

public class QuestionMapper {

    public static QuestionResponseDTO toQuestionResponseDTO(Question question) {
        return QuestionResponseDTO
                .builder()
                .id(question.getId())
                .title(question.getTitle())
                .content(question.getContent())
                .createdAt(question.getCreatedAt())
                .build();
    }
}
