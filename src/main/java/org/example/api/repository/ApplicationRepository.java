package com.example.recruitment.repository;

import com.example.recruitment.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<JobApplication, Long> {
    boolean existsByJobId(Long jobId);
    boolean existsByJobIdAndEmail(Long jobId, String email);
    Page<JobApplication> findByJobId(Long jobId, Pageable pageable);
    Optional<JobApplication> findByIdAndJobId(Long id, Long jobId);
}
