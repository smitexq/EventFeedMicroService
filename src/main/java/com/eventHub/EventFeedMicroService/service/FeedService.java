package com.eventHub.EventFeedMicroService.service;

import com.eventHub.EventFeedMicroService.models.Event;

import java.util.List;

public interface FeedService {
    List<Event> getAllEvents();
    List<Event> getEventsByTag(String tag);
}
