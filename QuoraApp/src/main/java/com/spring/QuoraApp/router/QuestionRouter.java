package com.spring.QuoraApp.router;

import com.spring.QuoraApp.controller.QuestionController;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class QuestionRouter {

    private final QuestionController questionController;

    public QuestionRouter(QuestionController questionController) {
        this.questionController = questionController;
    }
    @Bean
    public RouterFunction<ServerResponse> questionRouterConfig() {
        return RouterFunctions
                .route(RequestPredicates.GET("/api/questions"),
                        questionController::getAllQuestions)
                .andRoute(RequestPredicates.GET("/api/questions/{id}"),
                        questionController::getQuestionById)
                .andRoute(RequestPredicates.POST("/api/questions"),
                        questionController::getAllQuestionsByAuthorId)
                .andRoute(RequestPredicates.DELETE("/api/questions/{id}"),
                        questionController::deleteQuestionById)
                .andRoute(RequestPredicates.GET("/api/questions/elasticsearch"),
                        questionController::searchQuestionByElasticSearch)
                .andRoute(RequestPredicates.GET("/api/questions/search"),
                        questionController::searchQuestions);
    }
}
