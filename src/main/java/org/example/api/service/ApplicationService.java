package com.example.recruitment.service;

import com.example.recruitment.dto.request.ApplicationRequest;
import com.example.recruitment.dto.response.ApplicationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ApplicationService {
    ApplicationResponse apply(Long jobId, ApplicationRequest request);
    ApplicationResponse findById(Long id);
    Page<ApplicationResponse> findByJobId(Long jobId, Pageable pageable);
}
