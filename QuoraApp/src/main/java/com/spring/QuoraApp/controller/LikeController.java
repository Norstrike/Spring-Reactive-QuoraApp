package com.spring.QuoraApp.controller;

import com.spring.QuoraApp.dto.LikeRequestDTO;
import com.spring.QuoraApp.dto.LikeResponseDTO;
import com.spring.QuoraApp.services.like.ILikeService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;

@RestController
public class LikeController {

    private final ILikeService iLikeService;

    public LikeController(ILikeService iLikeService) {
        this.iLikeService = iLikeService;
    }

    public Mono<ServerResponse> createLike(ServerRequest serverRequest) {
        Mono<LikeRequestDTO> likeRequestDTOMono = serverRequest.bodyToMono(LikeRequestDTO.class);

        Mono<LikeResponseDTO> likeResponseDTO= likeRequestDTOMono
                .flatMap(likeRequestDTO -> iLikeService.createLike(likeRequestDTO));

        URI uri = URI.create("/api/likes");
        return ServerResponse.created(uri)
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(likeResponseDTO, LikeResponseDTO.class);
    }

    public Mono<ServerResponse> countLikeByTargetIdAndTargetType(ServerRequest serverRequest) {
        String targetId = serverRequest.queryParam("tagetId").orElse(null);
        String targetType = serverRequest.queryParam("targetType").orElse(null);

        Mono<Long> longMono = iLikeService.countLikeByTargetIdAndTargetType(targetId, targetType);
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(longMono, Long.class);
    }

    public Mono<ServerResponse> toggleIsLikeByTargetIdAndTargetType(ServerRequest serverRequest) {
        String id = serverRequest.queryParam("id").orElse(null);
        String targetId = serverRequest.queryParam("targetId").orElse(null);
        Boolean likeType = Boolean.valueOf(serverRequest.queryParam("likeType").orElse(null));

        Mono<String> stringMono = iLikeService.toggleLike(id, targetId, likeType);
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(stringMono, String.class);

    }


}
