package com.eventHub.EventFeedMicroService.dto;

import java.time.LocalDateTime;

public class UserEmailDTO {
    private String email;
    private LocalDateTime time_of_event;


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getTime_of_event() {
        return time_of_event;
    }

    public void setTime_of_event(LocalDateTime time_of_event) {
        this.time_of_event = time_of_event;
    }
}
