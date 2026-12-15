package com.example.recruitment.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;

@Getter
@Builder
public class ApplicationResponse {
    private Long id;
    private Long jobId;
    private String candidateName;
    private String email;
    private String phone;
    private String cvUrl;
    private String coverLetter;
    private Instant appliedAt;
}
