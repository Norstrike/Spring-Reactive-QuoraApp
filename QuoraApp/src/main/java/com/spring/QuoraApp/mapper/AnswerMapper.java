package com.spring.QuoraApp.mapper;

import com.spring.QuoraApp.dto.AnswerResponseDTO;
import com.spring.QuoraApp.model.Answer;

public class AnswerMapper {

    public static AnswerResponseDTO toAnswerResponseDTO(Answer answer) {
        return AnswerResponseDTO.builder()
                .id(answer.getId())
                .content(answer.getContent())
                .questionId(answer.getQuestionId())
                .createdAt(answer.getCreatedAt())
                .updatedAt(answer.getUpdatedAt())
                .build();
    }
}
