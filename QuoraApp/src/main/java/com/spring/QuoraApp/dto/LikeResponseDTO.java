package com.spring.QuoraApp.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Data
@Builder
public class LikeResponseDTO {
    private String id;
    private String targetId;
    private String targetType;
    private boolean likeType;
    private LocalDateTime createdAt;
}
