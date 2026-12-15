package com.example.recruitment.service;

import com.example.recruitment.dto.request.JobRequest;
import com.example.recruitment.dto.response.JobResponse;
import com.example.recruitment.entity.JobStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobService {
    JobResponse create(JobRequest request);
    Page<JobResponse> search(String keyword, String location, JobStatus status, Pageable pageable);
    JobResponse findById(Long id);
    JobResponse update(Long id, JobRequest request);
    void delete(Long id);
}
