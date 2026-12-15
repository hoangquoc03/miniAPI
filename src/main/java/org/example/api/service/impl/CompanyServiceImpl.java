package com.example.recruitment.service.impl;

import com.example.recruitment.dto.request.CompanyRequest;
import com.example.recruitment.dto.response.CompanyResponse;
import com.example.recruitment.entity.Company;
import com.example.recruitment.exception.BusinessException;
import com.example.recruitment.exception.ResourceNotFoundException;
import com.example.recruitment.mapper.JobMapper;
import com.example.recruitment.repository.CompanyRepository;
import com.example.recruitment.repository.JobRepository;
import com.example.recruitment.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;
    private final JobMapper mapper;

    @Override
    public CompanyResponse create(CompanyRequest request) {
        Company company = Company.builder()
                .name(request.getName().trim())
                .description(request.getDescription())
                .website(request.getWebsite())
                .address(request.getAddress())
                .build();
        return mapper.toCompanyResponse(companyRepository.save(company));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompanyResponse> findAll() {
        return companyRepository.findAll().stream().map(mapper::toCompanyResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompanyResponse findById(Long id) {
        return mapper.toCompanyResponse(getCompany(id));
    }

    @Override
    public CompanyResponse update(Long id, CompanyRequest request) {
        Company company = getCompany(id);
        company.setName(request.getName().trim());
        company.setDescription(request.getDescription());
        company.setWebsite(request.getWebsite());
        company.setAddress(request.getAddress());
        return mapper.toCompanyResponse(companyRepository.save(company));
    }

    @Override
    public void delete(Long id) {
        if (!companyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Company not found");
        }
        if (jobRepository.existsByCompanyId(id)) {
            throw new BusinessException("Company cannot be deleted because it has jobs");
        }
        companyRepository.deleteById(id);
    }

    private Company getCompany(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
    }
}
