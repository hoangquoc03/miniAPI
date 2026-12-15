package com.example.recruitment.controller;

import com.example.recruitment.common.ApiResponse;
import com.example.recruitment.dto.request.ApplicationRequest;
import com.example.recruitment.dto.response.ApplicationResponse;
import com.example.recruitment.exception.BadRequestException;
import com.example.recruitment.service.ApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;

    @PostMapping("/jobs/{jobId}/applications")
    public ResponseEntity<ApiResponse<ApplicationResponse>> apply(
            @PathVariable Long jobId,
            @Valid @RequestBody ApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Application submitted", applicationService.apply(jobId, request)));
    }

    @GetMapping("/applications/{id}")
    public ApiResponse<ApplicationResponse> findById(@PathVariable Long id) {
        return ApiResponse.success(applicationService.findById(id));
    }

    @GetMapping("/jobs/{jobId}/applications")
    public ApiResponse<Page<ApplicationResponse>> findByJob(
            @PathVariable Long jobId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "appliedAt") String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction) {
        if (page < 0 || size < 1 || size > 100) {
            throw new BadRequestException("Invalid pagination parameters");
        }
        if (!sortBy.matches("id|candidateName|email|appliedAt")) {
            throw new BadRequestException("Invalid sortBy field");
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        return ApiResponse.success(applicationService.findByJobId(jobId, pageable));
    }
}
