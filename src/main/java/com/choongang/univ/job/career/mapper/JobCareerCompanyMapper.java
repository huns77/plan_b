package com.choongang.univ.job.career.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentWorkCategoryDto;
import com.choongang.univ.portal.dto.ExRelationDto;

@Mapper
public interface JobCareerCompanyMapper {

    public ExRelationDto findCompanyByAccountNameAndPassword(@Param("accountName") String accountName, @Param("password") String password);
    public List<JobCareerMajorWorkCategoryDto> findAllJobCareerMajorWorkCategory();
    public List<JobCareerMiddleWorkCategoryDto> findJobCareerMiddleWorkCategoryByMajorCategoryId(int majorCategoryId);
    public List<JobCareerEmploymentTypeDto> findAllEmploymentType();
    public JobCareerRecruitmentWorkCategoryDto findRecruitmentWorkCategory(int recruitmentId);
    public JobCareerMiddleWorkCategoryDto findWorkMiddleCategoryById(int middleCategoryId);
    public JobCareerMajorWorkCategoryDto findWorkMajorCategoryById(int majorCategoryId);
    public List<JobCareerMiddleWorkCategoryDto> findWorkMiddleCategoryByMajorCategoryId(int majorCategoryId);


    public void registerRecruitment(JobCareerRecruitmentPostingDto recruitmentPostingDto);

    public void updateRecruitment(JobCareerRecruitmentPostingDto recruitmentPostingDto);

    public int registerRecruitmentWorkCategory(JobCareerRecruitmentWorkCategoryDto JobCareerRecruitmentWorkCategoryDto);

    public JobCareerExternalCompanyDto findExternalCompanyByRelationId(int relationId);
    // 특정회사 마감 안 된 공고 전체

    public List<Map<String,Object>> findAllExternalRecruitmentPostingByCompanyId(int companyId);
    // 특정 공고 상세 조회
    public Map<String,Object> findRecruitmentPostingById(int recruitmentId);
    public int findApplicationCountByRecruitmentId(int recruitmentId);

    public void deleteRecruitmentById(int recruitmentId);
    // 공고가 선택한 카테고리도 지우기
    public void deleteRecruitmentWorkCategoryById(int recruitmentId);

    public void updateRecruitmentIsEndById(int recruitmentId);



}
