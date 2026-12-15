package com.example.recruitment.mapper;

import com.example.recruitment.dto.response.ApplicationResponse;
import com.example.recruitment.dto.response.CompanyResponse;
import com.example.recruitment.dto.response.JobResponse;
import com.example.recruitment.entity.Company;
import com.example.recruitment.entity.Job;
import com.example.recruitment.entity.JobApplication;
import org.springframework.stereotype.Component;

@Component
public class JobMapper {
    public CompanyResponse toCompanyResponse(Company company) {
        return CompanyResponse.builder()
                .id(company.getId())
                .name(company.getName())
                .description(company.getDescription())
                .website(company.getWebsite())
                .address(company.getAddress())
                .createdAt(company.getCreatedAt())
                .updatedAt(company.getUpdatedAt())
                .build();
    }

    public JobResponse toJobResponse(Job job) {
        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .salaryFrom(job.getSalaryFrom())
                .salaryTo(job.getSalaryTo())
                .status(job.getStatus())
                .company(toCompanyResponse(job.getCompany()))
                .createdAt(job.getCreatedAt())
                .updatedAt(job.getUpdatedAt())
                .build();
    }

    public ApplicationResponse toApplicationResponse(JobApplication application) {
        return ApplicationResponse.builder()
                .id(application.getId())
                .jobId(application.getJob().getId())
                .candidateName(application.getCandidateName())
                .email(application.getEmail())
                .phone(application.getPhone())
                .cvUrl(application.getCvUrl())
                .coverLetter(application.getCoverLetter())
                .appliedAt(application.getAppliedAt())
                .build();
    }
}
