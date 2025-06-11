package com.choongang.univ.job.center.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.career.dto.JobCareerCompanyTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerIndustryMiddleSectorDto;
import com.choongang.univ.job.career.dto.JobCareerIndustrySectorDto;

@Mapper
public interface JobCareerAdminMapper {

    // 산업대분류 가져오기
    public List<JobCareerIndustrySectorDto> findAllIndustrySectorDto();
    // 산업대분류에 해당하는 산업중분류 가져오기
    public List<JobCareerIndustryMiddleSectorDto> findIndustryMiddleSectorListBySectorId(int industrySectorId);
    // 기업형태 가져오기
    public List<JobCareerCompanyTypeDto> findAllJobCareerCompanyTypeDto();

    // 공통 테이블에다가 기업 가입
    public int registerCompany(@Param("accountName") String accountName, @Param("password") String password);
    // 가입과 동시에 기업 정보 등록
    public void registerCompanyInfo(JobCareerExternalCompanyDto companyDto);



}
