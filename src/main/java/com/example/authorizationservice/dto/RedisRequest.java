package com.example.authorizationservice.dto;

import lombok.*;

@RequiredArgsConstructor
@Builder
@AllArgsConstructor
@Setter
@Getter
@Data
public class RedisRequest {
    private String key;
    private String value;
    private long ttl; // in seconds

    // Getters and setters
}
