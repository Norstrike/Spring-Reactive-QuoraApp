package com.spring.QuoraApp.services.like;

import com.spring.QuoraApp.dto.LikeRequestDTO;
import com.spring.QuoraApp.dto.LikeResponseDTO;
import com.spring.QuoraApp.mapper.LikeMapper;
import com.spring.QuoraApp.model.Like;
import com.spring.QuoraApp.repository.LikeCustomRepository;
import com.spring.QuoraApp.repository.LikeRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
@Service
public class LikeService implements ILikeService {

    private final LikeRepository likeRepository;
    private final LikeCustomRepository likeCustomRepository;

    public LikeService(LikeRepository likeRepository, LikeCustomRepository likeCustomRepository) {
        this.likeRepository = likeRepository;
        this.likeCustomRepository = likeCustomRepository;
    }

    @Override
    public Mono<LikeResponseDTO> createLike(LikeRequestDTO likeRequestDTO) {
        Like like = Like.builder()
                .targetType(likeRequestDTO.getTargetType())
                .targetId(likeRequestDTO.getTargetId())
                .likeType(likeRequestDTO.isLikeType())
                .createdAt(LocalDateTime.now())
                .build();
        return likeRepository.save(like)
                .map(LikeMapper::toLikeResponseDTO)
                .doOnSuccess(likeResponseDTO -> System.out.println("Like inserted successfully for id : " + likeResponseDTO.getId()));
    }

    @Override
    public Mono<Long> countLikeByTargetIdAndTargetType(String targetId, String targetType) {
        return likeRepository.countByTargetIdAndTargetType(targetId, targetType);
    }

    @Override
    public Mono<String> toggleLike(String id, String targetId, boolean likeType) {
        return likeCustomRepository.updateLikeTypeByIdAndTargetId(id, targetId, likeType)
                .doOnSuccess(likeResponseDTO -> {
                    System.out.println("toggled the like for " + likeResponseDTO.getTargetType()+ " for " + likeResponseDTO.getTargetId());
                })
                .map(updatedLike-> "success")
                .onErrorResume(error -> {
                    System.err.println("Error toggling like: " + error.getMessage());
                    return Mono.just("failed");
                });
    }
}
