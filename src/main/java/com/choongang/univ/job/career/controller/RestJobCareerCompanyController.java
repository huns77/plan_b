package com.choongang.univ.job.career.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMiddleCategoryDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/job/career/company")
public class RestJobCareerCompanyController {
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    @RequestMapping("companyMain")
    public Map<String, Object> companyMain(
        @RequestParam(value = "searchOption", required = false) String searchOption,
        HttpSession session
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        // System.out.println(exRelationDto);

        Map<String, Object> map = new HashMap<>();
        if (exRelationDto == null) {
            map.put("result", "fail");
            return map;
        }
        // 기업 정보 가져오기
        JobCareerExternalCompanyDto companyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationDto.getId());
        map.put("result", companyDto);
        // 기업 아이디 가지고 오늘자로 통계 내기
        int WeeklyUploadRecruitmentCount = jobCareerCompanyService.findRecruitmentWeeklyCountByCompanyId(companyDto.getId());
        // 특정 회사가 올린 공고 누적 개수
        int uploadAllRecruitmentCount = jobCareerCompanyService.findAllRecruitmentCountByCompanyId(companyDto.getId());
        map.put("uploadAllRecruitmentCount", uploadAllRecruitmentCount);
        // // 기업 아이디 가지고 오늘자로 통계 내기
        // int WeeklyUploadRecruitmentCount = jobCareerCompanyService.findRecruitmentWeeklyCountByCompanyId(companyDto.getId());
        // map.put("WeeklyUploadRecruitmentCount", WeeklyUploadRecruitmentCount);
        // 해당 기업의 공고에 오늘 지원한 모든 지원자들 수 통계내기
        // int todayApplyCount = jobCareerCompanyService.findApplyTodayCountByCompanyId(companyDto.getId());
        // map.put("todayApplyCount", todayApplyCount);

        // 해당 기업의 공고에 지원한 모든 지원자들 수 통계내기
        int allApplyCount = jobCareerCompanyService.findApplyAllCountByCompanyId(companyDto.getId());
        map.put("allApplyCount", allApplyCount);
        // 회사에 지원이 온 공고 최신TOP 5
        List<Map<String,Object>> fiveRecruitment = jobCareerCompanyService.findTopLatestApplyFiveByCompanyId(companyDto.getId());
        map.put("fiveRecruitment", fiveRecruitment);
        // 기업이 올린 진행 중 공고 중에서 가장 조회 수 높은 채용 공고 제목
        Map<String,Object> topReadCountTitle = jobCareerCompanyService.findTopReadCountTitle(companyDto.getId());

        map.put("topReadCountTitle", topReadCountTitle);

        // 통계값 Service 에서 받아오기
        int active   = jobCareerCompanyService.findActiveRecruitmentCountByCompanyId(companyDto.getId());
        int closed   = jobCareerCompanyService.findClosedRecruitmentCountByCompanyId(companyDto.getId());
        double avg   = jobCareerCompanyService.findAvgApplyPerPostingByCompanyId(companyDto.getId());
        Map<String,Object> statusCnt = jobCareerCompanyService.findStatusCountByCompanyId(companyDto.getId());

        // JSON 삽입
        map.put("activeRecruitmentCount", active);
        map.put("closedRecruitmentCount", closed);
        map.put("avgApplyPerPosting"   , avg);
        map.put("statusCount"          , statusCnt);


        return map;
    }



    @RequestMapping("monthlyRecruitmentCount")
    public List<Map<String,Object>> monthlyRecruitmentCount(HttpSession session) {

        ExRelationDto ex = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (ex == null) return Collections.emptyList();

        JobCareerExternalCompanyDto company =
            jobCareerCompanyService.findExternalCompanyByRelationId(ex.getId());

        return jobCareerCompanyService.getMonthlyRecruitmentCount(company.getId());
    }

    @RequestMapping("openApplyStatusRatio")
    public Map<String, Integer> openApplyStatusRatio(HttpSession session) {
        ExRelationDto rel = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (rel == null) {
            return Collections.emptyMap(); // 로그인 안 되어 있을 때는 빈 값 반환
        }

        JobCareerExternalCompanyDto cmp = jobCareerCompanyService.findExternalCompanyByRelationId(rel.getId());

        return jobCareerCompanyService.getOpenApplyStatusRatio(cmp.getId());
    }

    @RequestMapping("readCountByPositionTop5")
    public List<Map<String, Object>> findReadCountByPositionTop5(HttpSession session) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        Map<String, Object> map = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();
        if (exRelationDto == null) {
            map.put("result", "fail");
            list.add(map);
            return list;
        }
        // 기업 정보 가져오기
        JobCareerExternalCompanyDto companyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationDto.getId());
        map.put("result", companyDto);
        int companyId = companyDto.getId();
        return jobCareerCompanyService.findReadCountByPositionTop5(companyId);
    }















    @RequestMapping("getMiddleWorkCategoryList")
    public List<JobCareerMiddleWorkCategoryDto> findJobCareerMiddleWorkCategoryByMajorCategoryId(@RequestParam("workCategoryId") int workCategoryId) {
        List<JobCareerMiddleWorkCategoryDto> middleWorkCategoryList = jobCareerCompanyService.findJobCareerMiddleWorkCategoryByMajorCategoryId(workCategoryId);
        // System.out.println(middleWorkCategoryList);
        return middleWorkCategoryList;
    }

    @RequestMapping("getMiddleRegionCategoryList")
    public List<JobCareerRegionMiddleCategoryDto> findJobCareerMiddleRegionCategoryByMajorCategoryId(@RequestParam("regionCategoryId") int regionCategoryId
    ) {
        List<JobCareerRegionMiddleCategoryDto> middleRegionCategoryList = jobCareerCompanyService.findRegionMiddleCategoryByMajorCategoryId(regionCategoryId);
        // System.out.println(middleRegionCategoryList);
        return middleRegionCategoryList;
    }

    @RequestMapping("findAllRecruitmentByCompanyId")
    public List<Map<String,Object>> findAllRecruitmentByCompanyId(
        HttpSession session,
        @RequestParam(value = "searchOption", required = false) String searchOption,
        @RequestParam(value = "searchWord", required = false) String searchWord
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        // System.out.println("레스트쪽 " + exRelationDto);
        // System.out.println("레스트쪽 " + searchOption);
        // System.out.println("레스트쪽 " + searchWord);

        if (exRelationDto == null) {
            Map<String, Object> errorMap = new HashMap<>();
            errorMap.put("error", true);
            errorMap.put("message", "로그인이 필요합니다.");
            return List.of(errorMap);
        }

        JobCareerExternalCompanyDto companyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationDto.getId());
        List<Map<String,Object>> recruitmentList = jobCareerCompanyService.findAllExternalRecruitmentPostingByCompanyId(companyDto.getId(), searchOption, searchWord);
        // System.out.println(middleWorkCategoryList);
        // 오늘 날짜 가져오기
        LocalDate today = LocalDate.now();

        for(Map<String,Object> post : recruitmentList) {
            // 해당 공고에 대한 지원인원 수 찾기
            int apply_count = jobCareerCompanyService.findApplicationCountByRecruitmentId(Integer.parseInt(post.get("recruitment_id").toString()));
            post.put("apply_count", apply_count);
            // created_at 값을 문자열로 가져오기
            String createdAtStr = post.get("created_at").toString();
            String recruitmentTitle = post.get("recruitment_title").toString();
            String summaryRecruitmentTitle;
            // if (recruitmentTitle.length() >= 18) {
            //     summaryRecruitmentTitle = recruitmentTitle.substring(0, 18);
            //     summaryRecruitmentTitle += "...";
            // } else {
            //     summaryRecruitmentTitle = recruitmentTitle;
            // }

            if (createdAtStr.length() > 11) {
                createdAtStr = createdAtStr.substring(0, 11);  // "yyyy-MM-dd"
            }

            // 잘라낸 값을 Map에 넣기
            post.put("created_at", createdAtStr);

            // 공고 마감일과 마감 상태를 가져오기
            LocalDate applyDeadline = LocalDate.parse(post.get("apply_deadline").toString());
            String isEnd = post.get("is_end").toString();

            // 마감 여부 결정
            String isExpired = "채용중";
            if(applyDeadline.isBefore(today) || "Y".equals(isEnd)) {
                isExpired = "마감";
            }
            post.put("isExpired", isExpired);
            post.put("summaryRecruitmentTitle", recruitmentTitle);

        }

        return recruitmentList;
    }

    @RequestMapping("findRecruitmentDetailById")
    public Map<String,Object> findRecruitmentDetailById (
        HttpSession session,
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            Map<String, Object> errorMap = new HashMap<>();
            errorMap.put("error", true);
            errorMap.put("message", "로그인이 필요합니다.");
            return errorMap;
        }

        Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
        // System.out.println(recruitmentDetailData);
        return recruitmentDetailData;
    }




    @RequestMapping("changeApplyResult")
    public Map<String, Object> changeApplyResult (
        @RequestParam("applicationId") int applicationId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerCompanyService.updateApplyResultById(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("changeApplicationIsRead")
    public Map<String, Object> changeApplicationIsRead (
        @RequestParam("applicationId") int applicationId
    ) {
        // System.out.println("컨트 changeApplicationIsRead applicationId " + applicationId);
        Map<String, Object> map = new HashMap<>();
        jobCareerCompanyService.updateApplyIsReadById(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("changeApplyResultNotPass")
    public Map<String, Object> changeApplyResultNotPass (
        @RequestParam("applicationId") int applicationId
    ) {
        // System.out.println("컨트 changeApplicationIsRead applicationId " + applicationId);
        Map<String, Object> map = new HashMap<>();
        jobCareerCompanyService.updateApplyResulttNotPassById(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("findCompanyAddress")
    public Map<String, Object> findCompanyAddress (
        @RequestParam("companyId") int companyId
    ) {
        Map<String, Object> map = new HashMap<>();
        String companyOriginalAddress = jobCareerCompanyService.findCompanyAddress(companyId);
        // System.out.println("companyOriginalAddress 컨트 : " + companyOriginalAddress);

        map.put("result", companyOriginalAddress);
        return map;
    }

    @RequestMapping("companyApplicationListPage")
    public List<Map<String, Object>> companyApplicationListPage(
        @RequestParam(value = "searchOption", required = false) String searchOption,
        @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo,
        HttpSession session
    ) {
        // System.out.println(searchOption);
        // System.out.println(searchOption);

        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        // if (exRelationDto == null) {
        //     return "redirect:/portal/exRelationLoginPage"; // 로그인 페이지로 리디렉션
        // }

        // 테이블 = 지원 번호, 지원자 성명, 공고 제목, 생년월일, 접수일자, 희망연봉, 지원직무, 열람여부, 지원상태
        // 끌어올거 지원내역, 채용공고, 이력서, 채용공고 직무 중분류, 직무 중분류, 직무 대분류
        JobCareerExternalCompanyDto jobCareerExternalCompanyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationLoginInfo.getId());
        List<Map<String,Object>> dataList = jobCareerCompanyService.findAllApplicationByCompanyId(searchOption, jobCareerExternalCompanyDto.getId());
        // System.out.println(dataList);

        // 현재 날짜 가져오기
        LocalDate currentDate = LocalDate.now();
        // model.addAttribute("currentDate", currentDate);

        // 상태 업데이트: 지원 마감일과 현재 날짜를 비교하여 상태 변경

        if (dataList.size() > 0) {
            for (Map<String, Object> data : dataList) {
                String applyResult = (String) data.get("apply_result");
                Object applyDeadlineObj = data.get("apply_deadline");
                String applyResultStatus = applyResult; // 기본값은 apply_result 상태 그대로

                // System.out.println(applyResult);
                String isRead = (String) data.get("is_read");
                // System.out.println(data.get("is_read"));
                // System.out.println(applyDeadlineObj);
                // System.out.println(applyResultStatus);

                // "서류합격" 상태는 그대로 출력
                if ("서류합격".equals(applyResult)) {
                    applyResultStatus = "서류합격";
                } else {
                    // apply_deadline이 null이 아니면 날짜로 파싱
                    if (applyDeadlineObj != null) {
                        // apply_deadline이 java.sql.Date 타입이라면
                        if (applyDeadlineObj instanceof java.sql.Date) {
                            java.sql.Date sqlDate = (java.sql.Date) applyDeadlineObj;
                            LocalDate applyDeadline = sqlDate.toLocalDate(); // LocalDate로 변환

                            // 지원완료 상태이고, 마감일이 현재 날짜 이후면 "불합격"
                            if ("지원완료".equals(applyResult) && applyDeadline.isBefore(LocalDate.now())) {
                                applyResultStatus = "불합격";
                            } else if ("지원완료".equals(applyResult)) {
                                // 지원완료 상태이고, 마감일이 지나지 않으면 "지원완료"
                                applyResultStatus = "지원완료";
                            }
                        }
                    } else {
                        // apply_deadline이 없으면 불합격 처리
                        applyResultStatus = "불합격";
                    }
                }

                // 결과 상태를 데이터에 추가
                data.put("apply_result_status", applyResultStatus);
                data.put("isRead", isRead);

                 // salary_type과 salary 값 처리
                String salaryType = (String) data.get("salary_type");
                Integer salary = (Integer) data.get("salary");
                String salaryInfo = "";

                // 연봉/월급의 경우 salary와 "만원"을 붙여서 출력
                if ("연봉".equals(salaryType) || "월급".equals(salaryType)) {
                    if (salary != null) {
                        salaryInfo = salary + "만원";
                    }
                } else {
                    // 연봉이나 월급이 아닌 경우 salary_type만 출력
                    salaryInfo = salaryType;
                }

                // salary_info 값을 데이터에 추가
                data.put("salary_info", salaryInfo);
            }
        }
        // System.out.println(dataList);
        return dataList;
    }



}
