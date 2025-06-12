package com.choongang.univ.job.career.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.mapper.JobCareerCompanyMapper;
import com.choongang.univ.portal.dto.ExRelationDto;

@Service
public class JobCareerCompanyServiceImpl {
    @Autowired
    JobCareerCompanyMapper jobCareerCompanyMapper;

    public ExRelationDto findCompanyByAccountNameAndPassword(String accountName, String password) {
        return jobCareerCompanyMapper.findCompanyByAccountNameAndPassword(accountName, password);
    }

    public List<JobCareerMajorWorkCategoryDto> findAllJobCareerMajorWorkCategory() {
        return jobCareerCompanyMapper.findAllJobCareerMajorWorkCategory();
    }

    public List<JobCareerMiddleWorkCategoryDto> findJobCareerMiddleWorkCategoryByMajorCategoryId(int majorCategoryId) {
        return jobCareerCompanyMapper.findJobCareerMiddleWorkCategoryByMajorCategoryId(majorCategoryId);
    }

    public List<JobCareerEmploymentTypeDto> findAllEmploymentType() {
        return jobCareerCompanyMapper.findAllEmploymentType();
    }

    public int registerRecruitment(JobCareerRecruitmentPostingDto recruitmentPostingDto) {
        return jobCareerCompanyMapper.registerRecruitment(recruitmentPostingDto);
    }

    // 공고의 직무 분류 번호 넣기
    public void registerRecruitmentWorkCategory(int recruitmentId, int middleWorkCategoryId) {
        jobCareerCompanyMapper.registerRecruitmentWorkCategory(recruitmentId, middleWorkCategoryId);
    }

}
