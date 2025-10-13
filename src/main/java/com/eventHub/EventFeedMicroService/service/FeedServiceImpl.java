package com.eventHub.EventFeedMicroService.service;

import com.eventHub.EventFeedMicroService.dto.ApiResponse;
import com.eventHub.EventFeedMicroService.dto.SignUpCredentialsDTO;
import com.eventHub.EventFeedMicroService.dto.UserEmailDTO;
import com.eventHub.EventFeedMicroService.models.Event;
import jakarta.ws.rs.NotAcceptableException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FeedServiceImpl implements FeedService {

    private final WebClient webClient;
    private final KafkaProducer kafkaProducer;

    public FeedServiceImpl(WebClient webClient, KafkaProducer kafkaProducer) {
        this.webClient = webClient;
        this.kafkaProducer = kafkaProducer;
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

    @Override
    public void signUpOnEvent(SignUpCredentialsDTO credentialsDTO) {
        webClient
                .put()
                .uri(uriBuilder -> uriBuilder
                        .path("/profile-service/sign_up_on_event/")
                        .queryParam("username", credentialsDTO.getUsername())
                        .queryParam("eventName", credentialsDTO.getEventName())
                        .build()
                )
                .exchangeToMono(response -> {
                    HttpStatusCode code = response.statusCode();

                    if (code.isSameCodeAs(HttpStatus.OK)) {
                        return response.bodyToMono(new ParameterizedTypeReference<ApiResponse<UserEmailDTO>>() {
                        });
                    } else if (code.isSameCodeAs(HttpStatus.NOT_ACCEPTABLE)) {
                        return Mono
                                .error(new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, "User already registered"));
                    }
                    return Mono.error(new RuntimeException("Status " + code.value()));
                })
                .subscribe(success -> {
                    sendRequestToEmailNotification(
                            credentialsDTO.getUsername(),
                            credentialsDTO.getEventName(),
                            success.getBody()
                    );
                }, error -> {
                    System.out.println("ОШИБКА");
                    System.out.println(error.getMessage());
                });
    }


    private void sendRequestToEmailNotification(String username, String eventName, UserEmailDTO emailDTO) {
        kafkaProducer.addKafkaNotificationRequest(Map.of(
                "username", username,
                "email", emailDTO.getEmail(),
                "event_name", eventName, //eventName
                "time", emailDTO.getTime_of_event().toString() //time_of_event
        ));
    }
}
