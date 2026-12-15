package com.example.recruitment.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class CompanyResponse {
    private Long id;
    private String name;
    private String description;
    private String website;
    private String address;
    private Instant createdAt;
    private Instant updatedAt;
}
