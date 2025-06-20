package com.choongang.univ.job.career.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerApplicationDto;
import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentWorkCategoryDto;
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

    // 외부 기업 가입값 가져오기
    public JobCareerExternalCompanyDto findExternalCompanyByRelationId(int relationId) {
        return jobCareerCompanyMapper.findExternalCompanyByRelationId(relationId);
    }

    public void registerRecruitment(JobCareerRecruitmentWorkCategoryDto JobCareerRecruitmentWorkCategoryDto, JobCareerRecruitmentPostingDto recruitmentPostingDto) {
        jobCareerCompanyMapper.registerRecruitment(recruitmentPostingDto);
        JobCareerRecruitmentWorkCategoryDto.setRecruitmentId(recruitmentPostingDto.getId());
        // 채용공고 번호 가져와서 직무 번호 넣기
        registerRecruitmentWorkCategory(JobCareerRecruitmentWorkCategoryDto);

    }

    // 공고의 직무 분류 번호 넣기
    public void registerRecruitmentWorkCategory(JobCareerRecruitmentWorkCategoryDto JobCareerRecruitmentWorkCategoryDto) {
        jobCareerCompanyMapper.registerRecruitmentWorkCategory(JobCareerRecruitmentWorkCategoryDto);
    }

    // 특정회사의 공고들 모두 가져오기
    public List<Map<String,Object>> findAllExternalRecruitmentPostingByCompanyId(int companyId) {
        return jobCareerCompanyMapper.findAllExternalRecruitmentPostingByCompanyId(companyId);
    }

    // 특정 공고 상세
    public Map<String,Object> findRecruitmentPostingById(int recruitmentId){
        Map<String, Object> map = jobCareerCompanyMapper.findRecruitmentPostingById(recruitmentId);
        // 여기서 급여 조건 처리 필요
        String salaryType = map.get("salary_type").toString();
        Object salaryObj = map.get("salary");

        String salaryInfo = "";

        // 급여 값이 null이 아닌 경우, salary + "만원" 추가
        if (salaryType.equals("연봉") || salaryType.equals("월급")) {
            if (salaryObj != null) {
                Integer salary = (Integer) salaryObj;
                salaryInfo = salaryType + " " + salary + "만원";
            }
        } else {
            salaryInfo = salaryType;
        }
        map.put("salaryInfo", salaryInfo);

        // 모집 직무 대분류, 소분류 조합 필요
        String majorCateName = map.get("major_cate_name").toString();
        String middleCateName = map.get("middle_cate_name").toString();
        // 두 값을 " > "로 결합
        String jobCategory = majorCateName + " > " + middleCateName;
        // map에 jobCategory 추가
        map.put("jobCategory", jobCategory);

        // 채용에 대한 지원자 수 확인
        int applicationCount = jobCareerCompanyMapper.findApplicationCountByRecruitmentId(recruitmentId);
        map.put("applicationCount", applicationCount);

        return map;
    }

    public int findApplicationCountByRecruitmentId(int recruitmentId) {
        return jobCareerCompanyMapper.findApplicationCountByRecruitmentId(recruitmentId);
    }

    public JobCareerRecruitmentWorkCategoryDto findRecruitmentWorkCategory(int recruitmentId) {
        return jobCareerCompanyMapper.findRecruitmentWorkCategory(recruitmentId);
    }

    public JobCareerMiddleWorkCategoryDto findWorkMiddleCategoryById(int middleCategoryId) {
        return jobCareerCompanyMapper.findWorkMiddleCategoryById(middleCategoryId);
    }

    public JobCareerMajorWorkCategoryDto findWorkMajorCategoryById(int majorCategoryId) {
        return jobCareerCompanyMapper.findWorkMajorCategoryById(majorCategoryId);
    }

    public List<JobCareerMiddleWorkCategoryDto> findWorkMiddleCategoryByMajorCategoryId(int majorCategoryId) {
        return jobCareerCompanyMapper.findWorkMiddleCategoryByMajorCategoryId(majorCategoryId);
    }

    public void deleteRecruitmentById(int recruitmentId) {
        jobCareerCompanyMapper.deleteRecruitmentById(recruitmentId);
    }

    public void deleteRecruitmentWorkCategoryById(int recruitmentId) {
        jobCareerCompanyMapper.deleteRecruitmentWorkCategoryById(recruitmentId);
    }

    public void updateRecruitmentIsEndById(int recruitmentId) {
        jobCareerCompanyMapper.updateRecruitmentIsEndById(recruitmentId);
    }

    public void updateRecruitment(JobCareerRecruitmentPostingDto recruitmentPostingDto) {
        jobCareerCompanyMapper.updateRecruitment(recruitmentPostingDto);
    }

    public List<Map<String,Object>> findAllApplicationByCompanyId(int externalCompanyId) {
        List<Map<String,Object>> applicationList = jobCareerCompanyMapper.findAllApplicationByCompanyId(externalCompanyId);
        System.out.println(applicationList);
        return applicationList;
    }

    public JobCareerRecruitmentPostingDto findRecruitmentByApplicationId(int findRecruitmentByApplicationId) {
        return jobCareerCompanyMapper.findRecruitmentByApplicationId(findRecruitmentByApplicationId);
    }

    public JobCareerApplicationDto findApplicationById(int applicationId) {
        return jobCareerCompanyMapper.findApplicationById(applicationId);
    }

    public JobCareerEmploymentTypeDto findEmploymentTypeById(int employmentTypeId) {
        return jobCareerCompanyMapper.findEmploymentTypeById(employmentTypeId);
    }

    public void updateApplyResultById(int applicationId) {
        jobCareerCompanyMapper.updateApplyResultById(applicationId);
    }

    public void updateApplyIsReadById(int applicationId){
        jobCareerCompanyMapper.updateApplyIsReadById(applicationId);
    }

    public void updateApplyResulttNotPassById(int applicationId) {
        jobCareerCompanyMapper.updateApplyResulttNotPassById(applicationId);
    }

    // 회사 주소 받아오기(페이지 자체 만들기 전에 지도 먼저 만들어서 따로 만드는 거)
    public String findCompanyAddress(int companyId) {
        String originalAddress = jobCareerCompanyMapper.findCompanyAddress(companyId);
        if (originalAddress == null || originalAddress.trim().isEmpty()) {
            return "";
        }

        if (originalAddress.contains(",")) {
            return originalAddress.split(",")[0].trim();
        }

        return originalAddress.trim();
    }


}
