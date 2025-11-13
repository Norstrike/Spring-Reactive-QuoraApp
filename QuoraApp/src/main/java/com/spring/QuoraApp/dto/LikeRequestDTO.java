package com.spring.QuoraApp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LikeRequestDTO {
    @NotBlank(message = "Target id is required")
    private String targetId;

    @NotBlank(message = "Target type is required")
    private String targetType;

    @NotBlank(message = "likeType is required")
    private boolean likeType;
}
