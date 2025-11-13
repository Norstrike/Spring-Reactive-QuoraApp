package com.spring.QuoraApp.services.like;

import com.spring.QuoraApp.dto.LikeRequestDTO;
import com.spring.QuoraApp.dto.LikeResponseDTO;
import reactor.core.publisher.Mono;

public interface ILikeService {
    Mono<LikeResponseDTO> createLike(LikeRequestDTO likeRequestDTO);
    Mono<Long> countLikeByTargetIdAndTargetType(String targetId, String targetType);

    Mono<String> toggleLike(String id, String targetId, boolean likeType);
}
