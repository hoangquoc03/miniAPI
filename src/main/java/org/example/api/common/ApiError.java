package com.example.recruitment.common;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Map;

@Getter
@Builder
public class ApiError {
    private boolean success;
    private String message;
    private int status;
    private Instant timestamp;
    private Map<String, String> errors;
}
