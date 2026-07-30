package com.example.pulsecheck_backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MonitorRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "URL is required")
    private String url;

    @NotNull(message = "Check interval is required")
    @Min(value = 30, message = "Interval must be at least 30 seconds")
    private Integer checkIntervalSeconds;

    private Integer expectedStatusCode = 200; // default
}