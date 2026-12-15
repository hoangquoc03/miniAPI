package com.example.recruitment.service;

import com.example.recruitment.dto.request.CompanyRequest;
import com.example.recruitment.dto.response.CompanyResponse;

import java.util.List;

public interface CompanyService {
    CompanyResponse create(CompanyRequest request);
    List<CompanyResponse> findAll();
    CompanyResponse findById(Long id);
    CompanyResponse update(Long id, CompanyRequest request);
    void delete(Long id);
}
