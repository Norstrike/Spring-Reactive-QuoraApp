package com.spring.QuoraApp.healthcheck;

import com.spring.QuoraApp.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatabaseHealthcheck implements HealthIndicator {

    private final QuestionRepository questionRepository;

    @Override
    public Health health() {
        return dbConnection() ? Health.up().withDetail("DB", "UP").build() :
                Health.down().withDetail("DB", "DOWN").build();
    }

    public boolean dbConnection() {
        return true;
    }
}
