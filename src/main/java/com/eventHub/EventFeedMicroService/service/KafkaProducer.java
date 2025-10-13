package com.eventHub.EventFeedMicroService.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper mapper;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper mapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.mapper = mapper;
    }

    public void addKafkaNotificationRequest(Map<String, String> msg) {
        try {
            String request = mapper.writeValueAsString(msg);
            kafkaTemplate.send(
                    "notification-topic",
                    request
            );
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

    }
}
