package com.eventHub.EventFeedMicroService.service;

import com.eventHub.EventFeedMicroService.models.Event;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeedServiceImpl implements FeedService {

    private final WebClient webClient;

    public FeedServiceImpl(WebClient webClient) {
        this.webClient = webClient;
    }


    @Override
    public List<Event> getAllEvents() {
        List<Event> response = webClient
                .get()
                .uri("/profile-service/all_events")
                .retrieve()
                .bodyToFlux(Event.class)
                .collectList()
                .block();

        return response;
    }

    @Override
    public List<Event> getEventsByTag(String tag) {
        return getAllEvents()
                .stream()
                .filter(event -> event.getTags().contains(tag))
                .collect(Collectors.toList());
    }


    @KafkaListener(
            topics = "event-topic",
            groupId = "test"
    )
    public void test(String msg) {
        System.out.println(msg);
    }
}
