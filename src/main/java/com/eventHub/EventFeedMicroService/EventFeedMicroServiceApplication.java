package com.eventHub.EventFeedMicroService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class EventFeedMicroServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventFeedMicroServiceApplication.class, args);
	}

}
