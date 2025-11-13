package com.spring.QuoraApp.producer;

import com.spring.QuoraApp.config.KafkaConfig;
import com.spring.QuoraApp.events.ViewCountEvents;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaEventProducer {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendViewCountEvent(ViewCountEvents events) {
        kafkaTemplate.send(KafkaConfig.TOPIC_NAME, events.getTargetId(), events)
                .whenComplete((result, error)-> {
                    if (error != null) {
                        System.out.println("Error publishing view count event : " + error.getMessage());
                    }
                });
    }
}
