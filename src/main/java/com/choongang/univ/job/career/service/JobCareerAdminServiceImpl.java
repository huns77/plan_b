package com.choongang.univ.job.career.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerCompanyTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerIndustryMiddleSectorDto;
import com.choongang.univ.job.career.dto.JobCareerIndustrySectorDto;
import com.choongang.univ.job.career.mapper.JobCareerAdminMapper;
import com.choongang.univ.portal.dto.ExRelationDto;

@Service
public class JobCareerAdminServiceImpl {
    @Autowired
    JobCareerAdminMapper jobCareerAdminMapper;

    public List<JobCareerIndustrySectorDto> getAllIndustrySectorDto() {
        List<JobCareerIndustrySectorDto> industrySectorDtoList = jobCareerAdminMapper.findAllIndustrySectorDto();
        // System.out.println(industrySectorDtoList);
        return industrySectorDtoList;
    }

    public List<JobCareerIndustryMiddleSectorDto> getIndustryMiddleSectorList(int industrySectorId) {
        List<JobCareerIndustryMiddleSectorDto> industryMiddleSectorDtoList = jobCareerAdminMapper.findIndustryMiddleSectorListBySectorId(industrySectorId);
        // System.out.println(industrySectorDtoList);
        return industryMiddleSectorDtoList;
    }

    public List<JobCareerCompanyTypeDto> findAllJobCareerCompanyTypeDto() {
        List<JobCareerCompanyTypeDto> CompanyTypeList = jobCareerAdminMapper.findAllJobCareerCompanyTypeDto();
        // System.out.println(CompanyTypeList);
        return CompanyTypeList;
    }

    // public void registerCompany(JobCareerExternalCompanyDto companyDto, String accountName, String password, ExRelationDto exRelationDto) {
    public void registerCompany(JobCareerExternalCompanyDto companyDto, ExRelationDto exRelationDto) {
        jobCareerAdminMapper.registerCompany(exRelationDto);
        System.out.println("이거 외부관계자 번호여야 하는데 " + exRelationDto.getId());
        companyDto.setRelationId(exRelationDto.getId());
        jobCareerAdminMapper.registerCompanyInfo(companyDto);

    }




}
