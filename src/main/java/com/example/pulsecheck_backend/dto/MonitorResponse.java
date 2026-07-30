package com.example.pulsecheck_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonitorResponse {

    private Long id;
    private String name;
    private String url;
    private Integer checkIntervalSeconds;
    private Integer expectedStatusCode;
    private Boolean isActive;
    private LocalDateTime createdAt;
    
}