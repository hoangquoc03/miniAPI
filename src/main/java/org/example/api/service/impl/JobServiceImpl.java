package com.example.recruitment.service.impl;

import com.example.recruitment.dto.request.JobRequest;
import com.example.recruitment.dto.response.JobResponse;
import com.example.recruitment.entity.Company;
import com.example.recruitment.entity.Job;
import com.example.recruitment.entity.JobStatus;
import com.example.recruitment.exception.BadRequestException;
import com.example.recruitment.exception.BusinessException;
import com.example.recruitment.exception.ResourceNotFoundException;
import com.example.recruitment.mapper.JobMapper;
import com.example.recruitment.repository.ApplicationRepository;
import com.example.recruitment.repository.CompanyRepository;
import com.example.recruitment.repository.JobRepository;
import com.example.recruitment.service.JobService;
import com.example.recruitment.specification.JobSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class JobServiceImpl implements JobService {
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "title", "location", "salaryFrom", "salaryTo", "status", "createdAt", "updatedAt");

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;
    private final ApplicationRepository applicationRepository;
    private final JobMapper mapper;

    @Override
    public JobResponse create(JobRequest request) {
        validateSalary(request);
        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        Job job = Job.builder()
                .title(request.getTitle().trim())
                .description(request.getDescription().trim())
                .location(request.getLocation())
                .salaryFrom(request.getSalaryFrom())
                .salaryTo(request.getSalaryTo())
                .status(request.getStatus() == null ? JobStatus.OPEN : request.getStatus())
                .company(company)
                .build();
        return mapper.toJobResponse(jobRepository.save(job));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<JobResponse> search(String keyword, String location, JobStatus status, Pageable pageable) {
        for (Sort.Order order : pageable.getSort()) {
            if (!ALLOWED_SORT_FIELDS.contains(order.getProperty())) {
                throw new BadRequestException("Invalid sortBy field");
            }
        }
        return jobRepository.findAll(JobSpecification.withFilters(keyword, location, status), pageable)
                .map(mapper::toJobResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public JobResponse findById(Long id) {
        return mapper.toJobResponse(getJob(id));
    }

    @Override
    public JobResponse update(Long id, JobRequest request) {
        validateSalary(request);
        Job job = getJob(id);
        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        job.setTitle(request.getTitle().trim());
        job.setDescription(request.getDescription().trim());
        job.setLocation(request.getLocation());
        job.setSalaryFrom(request.getSalaryFrom());
        job.setSalaryTo(request.getSalaryTo());
        job.setStatus(request.getStatus() == null ? job.getStatus() : request.getStatus());
        job.setCompany(company);
        return mapper.toJobResponse(jobRepository.save(job));
    }

    @Override
    public void delete(Long id) {
        if (!jobRepository.existsById(id)) {
            throw new ResourceNotFoundException("Job not found");
        }
        if (applicationRepository.existsByJobId(id)) {
            throw new BusinessException("Job cannot be deleted because it has applications");
        }
        jobRepository.deleteById(id);
    }

    private void validateSalary(JobRequest request) {
        if (request.getSalaryFrom() != null
                && request.getSalaryFrom().signum() < 0) {
            throw new BadRequestException("Salary cannot be negative");
        }
        if (request.getSalaryTo() != null
                && request.getSalaryTo().signum() < 0) {
            throw new BadRequestException("Salary cannot be negative");
        }
        if (request.getSalaryFrom() != null
                && request.getSalaryTo() != null
                && request.getSalaryFrom().compareTo(request.getSalaryTo()) > 0) {
            throw new BadRequestException("salaryFrom cannot be greater than salaryTo");
        }
    }

    private Job getJob(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
    }
}
