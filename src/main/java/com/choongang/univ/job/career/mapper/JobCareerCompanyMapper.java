package com.choongang.univ.job.career.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.portal.dto.ExRelationDto;

@Mapper
public interface JobCareerCompanyMapper {

    public ExRelationDto findCompanyByAccountNameAndPassword(@Param("accountName") String accountName, @Param("password") String password);
    public List<JobCareerMajorWorkCategoryDto> findAllJobCareerMajorWorkCategory();
    public List<JobCareerMiddleWorkCategoryDto> findJobCareerMiddleWorkCategoryByMajorCategoryId(int majorCategoryId);
    public List<JobCareerEmploymentTypeDto> findAllEmploymentType();
    public int registerRecruitment(JobCareerRecruitmentPostingDto recruitmentPostingDto);
    public int registerRecruitmentWorkCategory(@Param("recruitmentId") int recruitmentId, @Param("middleWorkCategoryId") int middleWorkCategoryId);



}
