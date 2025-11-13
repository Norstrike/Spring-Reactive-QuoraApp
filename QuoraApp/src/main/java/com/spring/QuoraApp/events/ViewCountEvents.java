package com.spring.QuoraApp.events;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class ViewCountEvents {
    private String targetId;
    private String targetType;
    private LocalDateTime timestamp;
}
