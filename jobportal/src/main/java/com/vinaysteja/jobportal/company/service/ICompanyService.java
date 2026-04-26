package com.vinaysteja.jobportal.company.service;

import com.vinaysteja.jobportal.dto.CompanyDto;
import com.vinaysteja.jobportal.entity.Company;

import java.util.List;

public interface ICompanyService {
    List<CompanyDto> getAllCompanies();

    boolean createCompany(CompanyDto companyDto);
    List<CompanyDto> getAllCompaniesForAdmin();

    void deleteCompanyById(Long id);

    boolean updateCompanyDetails(Long id, CompanyDto companyDto);
}
