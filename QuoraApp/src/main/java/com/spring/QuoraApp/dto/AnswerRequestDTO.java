package com.spring.QuoraApp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AnswerRequestDTO {
    @NotBlank(message = "content is required")
    @Size(min = 10, max = 200, message = "content cannot be less than 10 and greater than 200")
    private String content;
    private String questionId;
}
