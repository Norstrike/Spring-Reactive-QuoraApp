package com.spring.QuoraApp.mapper;

import com.spring.QuoraApp.dto.LikeResponseDTO;
import com.spring.QuoraApp.model.Like;

public class LikeMapper {
    public static LikeResponseDTO toLikeResponseDTO(Like like) {
        return LikeResponseDTO
                .builder()
                .id(like.getId())
                .targetType(like.getTargetType())
                .targetId(like.getTargetId())
                .likeType(like.isLikeType())
                .createdAt(like.getCreatedAt())
                .build();
    }
}
