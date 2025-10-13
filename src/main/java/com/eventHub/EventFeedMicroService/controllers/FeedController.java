package com.eventHub.EventFeedMicroService.controllers;

import com.eventHub.EventFeedMicroService.dto.SignUpCredentialsDTO;
import com.eventHub.EventFeedMicroService.models.Event;
import com.eventHub.EventFeedMicroService.service.FeedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feed-service")
public class FeedController {
    private final FeedService feedService;

    public FeedController(FeedService feedService) {
        this.feedService = feedService;
    }


    @GetMapping("/get_all_events")
    public ResponseEntity<List<Event>> getAllEvents() {
        return ResponseEntity.ok(feedService.getAllEvents());
    }

    @GetMapping("/get_events_by_tag")
    public List<Event> getEventsByTag(@RequestParam(value = "tag") String tag) {
        return feedService.getEventsByTag(tag);
    }

    @PutMapping("/sign_up_on_event")
    public void signUpOnEvent(@RequestBody SignUpCredentialsDTO credentialsDTO) {
        feedService.signUpOnEvent(credentialsDTO);
    }
}
