package com.spring.QuoraApp.router;

import com.spring.QuoraApp.controller.AnswerController;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class AnswerRouter {

    private final AnswerController answerController;

    public AnswerRouter(AnswerController answerController) {
        this.answerController = answerController;
    }

    public RouterFunction<ServerResponse> answerConfigRouter() {
        return RouterFunctions.route(RequestPredicates.POST("/api/answer"), answerController::createAnswer)
                .andRoute(RequestPredicates.GET("/api/answer/{id}"), answerController::getAnswerById);
    }

}
