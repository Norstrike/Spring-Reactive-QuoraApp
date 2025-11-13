package com.spring.QuoraApp.router;

import com.spring.QuoraApp.controller.LikeController;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class LikeRouter {
    private final LikeController likeController;

    public LikeRouter(LikeController likeController) {
        this.likeController = likeController;
    }

    @Bean
    public RouterFunction<ServerResponse> likeConfigRouter() {
        return RouterFunctions.route(RequestPredicates.POST("/api/likes"),
                likeController::createLike)
                .andRoute(RequestPredicates.GET("/api/likes"),
                        likeController::countLikeByTargetIdAndTargetType)
                .andRoute(RequestPredicates.PUT("/api/likes/{id}/{targetId}/{likeType}"),
                        likeController::toggleIsLikeByTargetIdAndTargetType);

    }
}
