package com.example.demok8s.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.time.Instant;
import java.time.format.DateTimeFormatter;

@RestController
public class HelloController {

    /*
    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of(
                "message", "Hello from Spring Boot on Kubernetes",
                "status", "OK"
        );
    }
     */

    @Value("${APP_MESSAGE:Hello from default value}")
    private String appMessage;

    @Value("${APP_VERSION:dev}")
    private String appVersion;

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of(
                "message", appMessage,
                "status", "OK",
                "version", appVersion,
                "timestamp", DateTimeFormatter.ISO_INSTANT.format(Instant.now())
        );
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "timestamp", DateTimeFormatter.ISO_INSTANT.format(Instant.now())
        );
    }
}
