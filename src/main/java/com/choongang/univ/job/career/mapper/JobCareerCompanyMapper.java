package com.choongang.univ.job.career.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.career.dto.JobCareerApplicationDto;
import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMajorCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMiddleCategoryDto;
import com.choongang.univ.portal.dto.ExRelationDto;

@Mapper
public interface JobCareerCompanyMapper {

    public ExRelationDto findCompanyByAccountNameAndPassword(@Param("accountName") String accountName, @Param("password") String password);
    public List<JobCareerMajorWorkCategoryDto> findAllJobCareerMajorWorkCategory();
    public List<JobCareerMiddleWorkCategoryDto> findJobCareerMiddleWorkCategoryByMajorCategoryId(int majorCategoryId);
    public List<JobCareerRegionMajorCategoryDto> findAllJobCareerRegionMajorCategory();
    public List<JobCareerRegionMiddleCategoryDto> findRegionMiddleCategoryByMajorCategoryId(int regionMajorCategoryId);
    public List<JobCareerEmploymentTypeDto> findAllEmploymentType();
    public JobCareerRecruitmentWorkCategoryDto findRecruitmentWorkCategory(int recruitmentId);
    public JobCareerMiddleWorkCategoryDto findWorkMiddleCategoryById(int middleCategoryId);
    public JobCareerMajorWorkCategoryDto findWorkMajorCategoryById(int majorCategoryId);
    public List<JobCareerMiddleWorkCategoryDto> findWorkMiddleCategoryByMajorCategoryId(int majorCategoryId);
    public List<Map<String,Object>> findAllCompany(String CompanyName);

    public void registerRecruitment(JobCareerRecruitmentPostingDto recruitmentPostingDto);

    public void updateRecruitment(JobCareerRecruitmentPostingDto recruitmentPostingDto);

    public int registerRecruitmentWorkCategory(JobCareerRecruitmentWorkCategoryDto JobCareerRecruitmentWorkCategoryDto);

    public JobCareerExternalCompanyDto findExternalCompanyByRelationId(int relationId);
    // 특정회사 마감 안 된 공고 전체
    // public List<Map<String,Object>> findAllExternalRecruitmentPostingByCompanyId(int companyId);
    public List<Map<String,Object>> findAllExternalRecruitmentPostingByCompanyId(
        @Param("externalCompanyId") int companyId, @Param("searchOption") String searchOption, @Param("searchWord") String searchWord);
    // 특정 공고 상세 조회
    public Map<String,Object> findRecruitmentPostingById(int recruitmentId);
    // 특정 공고에 지원한 사람 수 찾기
    public int findApplicationCountByRecruitmentId(int recruitmentId);
    // 특정 공고 파일 원본 이름 찾기
    public String findImageNameByRecruitmentId(int recruitmentId);
    // 근무지역 중분류 하나만
    public JobCareerRegionMiddleCategoryDto findWorkMiddleRegionCategoryById(int middleCategoryId);
    // 근무지역 대분류
    public JobCareerRegionMajorCategoryDto findWorkMajorRegionCategoryById(int majorCategoryId);

    public void deleteRecruitmentById(int recruitmentId);
    // 공고가 선택한 카테고리도 지우기
    public void deleteRecruitmentWorkCategoryById(int recruitmentId);

    public void updateRecruitmentIsEndById(int recruitmentId);

    // 특정 기업에 지원한 모든 지원자 내역 가져오기
    public List<Map<String,Object>> findAllApplicationByCompanyId(@Param("searchOption") String searchOption, @Param("externalCompanyId") int externalCompanyId);
    // 지원한 사람이 어느 공고에 지원했는지 정보 불러오기
    public JobCareerRecruitmentPostingDto findRecruitmentByApplicationId(int applicationId);
    // 지원이력 불러오기
    public JobCareerApplicationDto findApplicationById(int applicationId);
    // 고용(근무)형태 불러오기
    public JobCareerEmploymentTypeDto findEmploymentTypeById(int employmentTypeId);
    // 지원결과 서류합격으로 변경
    public void updateApplyResultById(int applicationId);
    // 지원서 열람으로 변경
    public void updateApplyIsReadById(int applicationId);
    // 지원결과 서류합격으로 변경
    public void updateApplyResulttNotPassById(int applicationId);
    // 회사 주소 받아오기(페이지 자체 만들기 전에 지도 먼저 만들어서 따로 만드는 거)
    public String findCompanyAddress(int companyId);
    public String findCompanyAddressByRelationId(int companyId);
    // 기업 정보 페이지 데이터 가져오기
    public Map<String,Object> findCompanyInfoById(int companyId);
    // 기업 정보 페이지 데이터 가져오기
    public Map<String,Object> findCompanyDataById(int companyId);
    // 특정 회사가 일주일간 올린 공고 개수
    public int findRecruitmentWeeklyCountByCompanyId(int companyId);
    // 특정 회사가 올린 공고 누적 개수
    public int findAllRecruitmentCountByCompanyId(int companyId);
    // 회사에 지원이 온 공고 최신 TOP 5
    public List<Map<String,Object>> findTopLatestApplyFiveByCompanyId(int companyId);
    // 회사에 지원한 누적 지원자 수
    public int findApplyAllCountByCompanyId(int companyId);
    // 오늘 회사에 지원한 지원자 수
    public int findApplyTodayCountByCompanyId(int companyId);
    // 기업이 올린 진행 중 공고 중에서 가장 조회 수 높은 채용 공고 제목
    public Map<String,Object> findTopReadCountTitle(int companyId);

    // 통계를 위한 메서드
    public int findActiveRecruitmentCountByCompanyId(int companyId);
    public int findClosedRecruitmentCountByCompanyId(int companyId);
    public double findAvgApplyPerPostingByCompanyId(int companyId);
    public Map<String,Object> findStatusCountByCompanyId(int companyId);

    List<Map<String,Object>> findMonthlyRecruitmentStatsByCompanyId(int companyId);
    List<Map<String,Object>> findMonthlyApplicationStatsByCompanyId(int companyId);
    Map<String,Object>       findApplicationStatusDistribution(int companyId);


    List<Map<String,Object>> findMonthlyRecruitmentCount(@Param("companyId") int companyId);
    Map<String, Object> selectOpenApplyStatusRatio(@Param("companyId") int companyId);

    List<Map<String, Object>> findReadCountByPositionTop5(int companyId);




}
