package com.example.recruitment.dto.response;

import com.example.recruitment.entity.JobStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Builder
public class JobResponse {
    private Long id;
    private String title;
    private String description;
    private String location;
    private BigDecimal salaryFrom;
    private BigDecimal salaryTo;
    private JobStatus status;
    private CompanyResponse company;
    private Instant createdAt;
    private Instant updatedAt;
}
