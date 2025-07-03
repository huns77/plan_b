package com.choongang.univ.job.career.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerApplicationDto;
import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMajorCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMiddleCategoryDto;
import com.choongang.univ.job.career.mapper.JobCareerCompanyMapper;
import com.choongang.univ.portal.dto.ExRelationDto;

import net.coobird.thumbnailator.Thumbnails;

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

    public List<JobCareerRegionMajorCategoryDto> findAllJobCareerRegionMajorCategory() {
        return jobCareerCompanyMapper.findAllJobCareerRegionMajorCategory();
    }

    public List<JobCareerRegionMiddleCategoryDto> findRegionMiddleCategoryByMajorCategoryId(int regionMajorCategoryId) {
        return jobCareerCompanyMapper.findRegionMiddleCategoryByMajorCategoryId(regionMajorCategoryId);
    }

    public List<JobCareerEmploymentTypeDto> findAllEmploymentType() {
        return jobCareerCompanyMapper.findAllEmploymentType();
    }

    public JobCareerRegionMiddleCategoryDto findWorkMiddleRegionCategoryById(int middleCategoryId) {
        return jobCareerCompanyMapper.findWorkMiddleRegionCategoryById(middleCategoryId);
    }

    public JobCareerRegionMajorCategoryDto findWorkMajorRegionCategoryById(int majorCategoryId) {
        return jobCareerCompanyMapper.findWorkMajorRegionCategoryById(majorCategoryId);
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

    // 주소 결합 메서드
    public String mergeAddress(String basic, String detail) {
        if (detail == null || detail.trim().isEmpty()) {
            return basic;
        }
        return basic + "detailAddrIdentifier" + detail;
    }

    // 공고 이미지 이름
    public String findImageNameByRecruitmentId(int recruitmentId) {
        return jobCareerCompanyMapper.findImageNameByRecruitmentId(recruitmentId);
    }

    // 공고의 직무 분류 번호 넣기
    public void registerRecruitmentWorkCategory(JobCareerRecruitmentWorkCategoryDto JobCareerRecruitmentWorkCategoryDto) {
        jobCareerCompanyMapper.registerRecruitmentWorkCategory(JobCareerRecruitmentWorkCategoryDto);
    }

    // 특정회사의 공고들 모두 가져오기
    // public List<Map<String,Object>> findAllExternalRecruitmentPostingByCompanyId(int companyId) {
    //     return jobCareerCompanyMapper.findAllExternalRecruitmentPostingByCompanyId(companyId);
    // }

    public List<Map<String,Object>> findAllExternalRecruitmentPostingByCompanyId(int companyId, String searchOption, String searchWord) {
        return jobCareerCompanyMapper.findAllExternalRecruitmentPostingByCompanyId(companyId, searchOption, searchWord);
    }

    // 특정 공고 상세
    public Map<String,Object> findRecruitmentPostingById(int recruitmentId){
        Map<String, Object> map = jobCareerCompanyMapper.findRecruitmentPostingById(recruitmentId);
        System.out.println(map);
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


        // 주소값 처리
        Object addressObj = map.get("address");

        if (addressObj == null) {
            map.put("basicAddress", "");
            map.put("detailAddress", "");
        } else {
            String address = addressObj.toString();

            if (address.contains("detailAddrIdentifier")) {
                int idx = address.indexOf("detailAddrIdentifier");
                String before = address.substring(0, idx).trim(); // 기본 주소
                String after = address.substring(idx + "detailAddrIdentifier".length()).trim(); // 상세 주소
                map.put("basicAddress", before);
                map.put("detailAddress", after);
            } else {
                map.put("basicAddress", address);   // 전체 주소를 기본 주소로
                map.put("detailAddress", "");       // 상세 주소는 비움
            }
        }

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
        // System.out.println("여기가 업데이트 데이터 " + recruitmentPostingDto);
        jobCareerCompanyMapper.updateRecruitment(recruitmentPostingDto);
    }

    public List<Map<String,Object>> findAllApplicationByCompanyId(String searchOption, int externalCompanyId) {
        System.out.println(searchOption);
        List<Map<String,Object>> applicationList = jobCareerCompanyMapper.findAllApplicationByCompanyId(searchOption, externalCompanyId);
        System.out.println(externalCompanyId);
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

    // 회사 모든 주소 받아오기(페이지 자체 만들기 전에 지도 먼저 만들어서 따로 만드는 거)
    public Map<String,Object> findCompanyAllAddress(int companyId) {
        Map<String, Object> map = new HashMap<>();
        String originalAddress = jobCareerCompanyMapper.findCompanyAddressByRelationId(companyId);
        if (originalAddress == null || originalAddress.trim().isEmpty()) {
            map.put("address", "");
        } else {
            if (originalAddress.contains("detailAddrIdentifier")) {
                map.put("address", originalAddress.split("detailAddrIdentifier")[0].trim());
                map.put("detailAddress", originalAddress.split("detailAddrIdentifier")[1].trim());
            } else {
                map.put("address", originalAddress);
                map.put("detailAddress", "");
            }
        }
        System.out.println("주소맵 " + map);

        // return originalAddress.trim();
        return map;
    }

    // 기업 정보 가져오기
    public Map<String,Object> findCompanyInfoById(int companyId) {
        Map<String, Object> map = jobCareerCompanyMapper.findCompanyInfoById(companyId);

        String originalAddress = (String) map.get("address");
        if (originalAddress == null || originalAddress.trim().isEmpty()) {
            map.put("address", "");
        } else {
            if (originalAddress.contains("detailAddrIdentifier")) {
                map.put("address", originalAddress.split("detailAddrIdentifier")[0].trim());
                map.put("detailAddress", originalAddress.split("detailAddrIdentifier")[1].trim());
            } else {
                map.put("address", originalAddress);
                map.put("detailAddress", "");
            }
        }
        return map;
    }

    // 기업 목록 불러오기
    public List<Map<String,Object>> findAllCompany(String CompanyName) {
        List<Map<String, Object>> companyList = jobCareerCompanyMapper.findAllCompany(CompanyName);
        for (Map<String, Object> company : companyList) {
            String isDeleted = (String) company.get("is_deleted");
            if ("N".equals(isDeleted)) {
                company.put("deleted_status_label", "존재");
            } else {
                company.put("deleted_status_label", "삭제");
            }
        }
        System.out.println(companyList);
        return companyList;
    }


    // 기업 측에서 기업 정보 조회할 때
    // 특정 회사가 일주일간 올린 공고 개수
    public int findRecruitmentWeeklyCountByCompanyId(int companyId) {
        return jobCareerCompanyMapper.findRecruitmentWeeklyCountByCompanyId(companyId);
    }

    // 특정 회사가 올린 공고 누적 개수
    public int findAllRecruitmentCountByCompanyId(int companyId) {
        return jobCareerCompanyMapper.findAllRecruitmentCountByCompanyId(companyId);
    }

    // 회사에 지원이 온 공고 최신TOP 5
    public List<Map<String,Object>> findTopLatestApplyFiveByCompanyId(int companyId) {
        List<Map<String,Object>> map = jobCareerCompanyMapper.findTopLatestApplyFiveByCompanyId(companyId);
        //시간계산 필요
        if(map.size() > 0) {
            for (Map<String, Object> apply : map) {
                // String isDeleted = (String) apply.get("created_at");
                // if ("N".equals(isDeleted)) {
                //     company.put("deleted_status_label", "존재");
                // } else {
                //     company.put("deleted_status_label", "삭제");
                // }
            }
        }
        return map;
    }

    // 오늘 회사에 지원한 지원자 수
    public int findApplyTodayCountByCompanyId(int companyId) {
        return jobCareerCompanyMapper.findApplyTodayCountByCompanyId(companyId);
    }

    // 회사에 지원한 누적 지원자 수
    public int findApplyAllCountByCompanyId(int companyId) {
        return jobCareerCompanyMapper.findApplyAllCountByCompanyId(companyId);
    }

    // 기업이 올린 진행 중 공고 중에서 가장 조회 수 높은 채용 공고 제목
    public Map<String,Object> findTopReadCountTitle(int companyId) {
        return jobCareerCompanyMapper.findTopReadCountTitle(companyId);
    }

    public int findActiveRecruitmentCountByCompanyId(int companyId){
        return jobCareerCompanyMapper.findActiveRecruitmentCountByCompanyId(companyId);
    }
    public int findClosedRecruitmentCountByCompanyId(int companyId){
        return jobCareerCompanyMapper.findClosedRecruitmentCountByCompanyId(companyId);
    }
    public double findAvgApplyPerPostingByCompanyId(int companyId){
        return jobCareerCompanyMapper.findAvgApplyPerPostingByCompanyId(companyId);
    }
    public Map<String,Object> findStatusCountByCompanyId(int companyId){
        return jobCareerCompanyMapper.findStatusCountByCompanyId(companyId);
    }

    public List<Map<String,Object>> getMonthlyRecruitmentCount(int companyId) {
        return jobCareerCompanyMapper.findMonthlyRecruitmentCount(companyId);
    }


    public Map<String, Integer> getOpenApplyStatusRatio(int companyId) {
        Map<String, Object> raw = jobCareerCompanyMapper.selectOpenApplyStatusRatio(companyId);

        Map<String, Integer> result = new HashMap<>();
        result.put("apply_complete", toInt(raw.get("apply_complete")));
        result.put("pass",           toInt(raw.get("pass")));
        result.put("fail",           toInt(raw.get("fail")));

        return result;
    }

    private int toInt(Object value) {
        if (value == null) return 0;
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }

        try {
            return Integer.parseInt(value.toString());
        } catch (Exception e) {
            return 0;
        }
    }

    public List<Map<String, Object>> findReadCountByPositionTop5(int companyId) {
        return jobCareerCompanyMapper.findReadCountByPositionTop5(companyId);
    }











    // 채용 공고 사진 업로드
    public Map<String,Object> saveImage(byte[] buffer, String originalImagename) {
        String uploadRootPath = "c:/uploadFiles/";

        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();

        String filename = uuid + "_" + currentTime;

        String ext = originalImagename.substring(originalImagename.lastIndexOf("."));
        filename += ext;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/");
        String todayPath = simpleDateFormat.format(new java.util.Date());

        File fileTodayPath = new File(uploadRootPath + todayPath);

        if(!fileTodayPath.exists()) {
            fileTodayPath.mkdirs();
        }

        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
        try {
            // System.out.println(originalFileName);
            Thumbnails.of(inputStream)
                .scale(1.0)
                .toFile(uploadRootPath + todayPath + filename);
        } catch(Exception e) {
            e.printStackTrace();
        }

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("originalImagename", originalImagename);
        resultMap.put("imageLink", todayPath + filename);


        return resultMap;
    }


}
