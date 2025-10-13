package com.eventHub.EventFeedMicroService.dto;

public class SignUpCredentialsDTO {
    private String username;
    private String eventName;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }
}
