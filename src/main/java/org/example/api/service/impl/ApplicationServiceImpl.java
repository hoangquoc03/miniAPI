package com.example.recruitment.service.impl;

import com.example.recruitment.dto.request.ApplicationRequest;
import com.example.recruitment.dto.response.ApplicationResponse;
import com.example.recruitment.entity.Job;
import com.example.recruitment.entity.JobApplication;
import com.example.recruitment.entity.JobStatus;
import com.example.recruitment.exception.BusinessException;
import com.example.recruitment.exception.ResourceNotFoundException;
import com.example.recruitment.mapper.JobMapper;
import com.example.recruitment.repository.ApplicationRepository;
import com.example.recruitment.repository.JobRepository;
import com.example.recruitment.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final JobRepository jobRepository;
    private final JobMapper mapper;

    @Override
    public ApplicationResponse apply(Long jobId, ApplicationRequest request) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        if (job.getStatus() == JobStatus.CLOSED) {
            throw new BusinessException("Cannot apply to a closed job");
        }

        String email = request.getEmail().trim().toLowerCase();
        if (applicationRepository.existsByJobIdAndEmail(jobId, email)) {
            throw new BusinessException("This email has already applied to the job");
        }

        JobApplication application = JobApplication.builder()
                .job(job)
                .candidateName(request.getCandidateName().trim())
                .email(email)
                .phone(request.getPhone())
                .cvUrl(request.getCvUrl())
                .coverLetter(request.getCoverLetter())
                .build();
        try {
            return mapper.toApplicationResponse(applicationRepository.save(application));
        } catch (DataIntegrityViolationException ex) {
            throw new BusinessException("This email has already applied to the job");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationResponse findById(Long id) {
        return mapper.toApplicationResponse(applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found")));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ApplicationResponse> findByJobId(Long jobId, Pageable pageable) {
        if (!jobRepository.existsById(jobId)) {
            throw new ResourceNotFoundException("Job not found");
        }
        return applicationRepository.findByJobId(jobId, pageable).map(mapper::toApplicationResponse);
    }
}
