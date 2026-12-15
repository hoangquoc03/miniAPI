package com.example.recruitment.dto.request;

import com.example.recruitment.entity.JobStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class JobRequest {
    @NotBlank
    @Size(max = 255)
    private String title;

    @NotBlank
    private String description;

    @Size(max = 255)
    private String location;

    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal salaryFrom;

    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal salaryTo;

    private JobStatus status;

    @NotNull
    private Long companyId;
}
