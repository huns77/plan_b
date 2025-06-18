package com.choongang.univ.job.career.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.job.career.service.JobCareerStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/career/student")
public class JobCareerStudentController {
    @Autowired
    private JobCareerStudentServiceImpl jobCareerStudentService;
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    @RequestMapping("resumeRegiserPage")
    public String resumeRegiserPage(
        @ModelAttribute("studentLoginInfo") StudentDto studentLoginInfo,
        Model model
    ) {
        if(studentLoginInfo == null) {
            return "redirect:/portal/studentLoginPage";
        }
        // 로그인에서 학생 정보 받아와서 학생의 학적 정보 다 가져오기..
        System.out.println("resumeRegiserPage studentLoginInfo " + studentLoginInfo);

        // 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentLoginInfo.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        model.addAttribute("majorData", majorData);

        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentLoginInfo.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentLoginInfo.getId());
            model.addAttribute("gradDate", gradDate.get("date"));
        } else {
            model.addAttribute("gradDate", "");
        }

        // 성적평점 (각각 다른 테이블)
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentLoginInfo.getId());
        model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));

        return "job/career/student/resumeRegiserPage";
    }

    @RequestMapping("registerResumeProcess")
    public String registerResumeProcess(
        @ModelAttribute("studentLoginInfo") StudentDto studentLoginInfo,
        @ModelAttribute JobCareerResumeDto jobCareerResumeDto
    ) {
        if(studentLoginInfo == null) {
            return "redirect:/portal/studentLoginPage";
        }
        jobCareerResumeDto.setStudentId(studentLoginInfo.getId());
        // System.out.println(studentLoginInfo);
        // 이력서 관리로
        jobCareerStudentService.registerResume(jobCareerResumeDto);
        return "redirect:/job/career/student/resumeListPage";
    }

    @RequestMapping("resumeListPage")
    public String resumeListPage(
        @ModelAttribute("studentLoginInfo") StudentDto studentLoginInfo,
        Model model
    ) {
        if(studentLoginInfo == null) {
            return "redirect:/portal/studentLoginPage";
        }

        // System.out.println("resumeListPage studentLoginInfo " + studentLoginInfo);
        // 해당 학생의 이력서 목록 불러오기... 제목, 등록일, 최종수정일만 있으면 됨...
        List<JobCareerResumeDto> jobCareerResumeDtoList = jobCareerStudentService.findResumeListByStudentId(studentLoginInfo.getId());
        model.addAttribute("jobCareerResumeDtoList", jobCareerResumeDtoList);

        // 날짜 포맷터 설정
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 포맷팅된 날짜만 포함한 Map 리스트 만들기
        List<Map<String, Object>> formattedDateList = new ArrayList<>();
        for (JobCareerResumeDto resume : jobCareerResumeDtoList) {
            Map<String, Object> dateMap = new HashMap<>();

            // 포맷팅된 날짜만 추가
            if (resume.getCreatedAt() != null) {
                String formattedCreatedAt = resume.getCreatedAt().format(formatter);
                dateMap.put("formattedCreatedAt", formattedCreatedAt);  // 포맷된 createdAt 값을 설정
            }

            // updatedAt이 null이면 null을 그대로 넣고, 아니면 포맷팅된 날짜를 넣음
            if (resume.getUpdatedAt() != null) {
                String formattedUpdatedAt = resume.getUpdatedAt().format(formatter);
                dateMap.put("formattedUpdatedAt", formattedUpdatedAt);  // 포맷된 updatedAt 값을 설정
            } else {
                dateMap.put("formattedUpdatedAt", null);  // updatedAt이 null인 경우에는 null을 설정
            }

            // 포맷팅된 날짜만 포함한 맵을 리스트에 추가
            formattedDateList.add(dateMap);
        }


        // 포맷팅된 날짜 리스트를 모델에 추가
        model.addAttribute("formattedDateList", formattedDateList);


        // 여기에 해당 이력서로 지원한 내역이 있는지 확인하기...
        List<Map<String, Object>> applyCountList = new ArrayList<>();
        // 추가로 이 이력서에 대한 지원내역이 있으면 수정 삭제 버튼 막아야 함...
        if(jobCareerResumeDtoList.size() > 0){
            for(JobCareerResumeDto resume : jobCareerResumeDtoList) {
                Map<String, Object> map = new HashMap<>();
                int applyCount = jobCareerStudentService.findApplyCountByResumeId(resume.getId());
                map.put("applyCount", applyCount);
                applyCountList.add(map);
            }
        }

        model.addAttribute("applyCountList", applyCountList);

        System.out.println(jobCareerResumeDtoList);
        System.out.println(applyCountList);
        System.out.println(model);

        // System.out.println(jobCareerResumeDtoList);
        return "/job/career/student/resumeListPage";
    }

    @RequestMapping("resumeUpdatePage")
    public String resumeUpdatePage(
        @ModelAttribute("studentLoginInfo") StudentDto studentLoginInfo,
        @RequestParam("resumeId") int resumeId,
        Model model,
        HttpSession session
    ) {
        if(studentLoginInfo == null) {
            return "redirect:/portal/studentLoginPage";
        }
        // System.out.println("resumeUpdatePage studentLoginInfo " + studentLoginInfo);
        // System.out.println((StudentDto)session.getAttribute("studentLoginInfo"));

        // 해당 학생의 이력서 정보 불러오기
        JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(resumeId);
        model.addAttribute("jobCareerResumeDto", jobCareerResumeDto);
        System.out.println(jobCareerResumeDto);

        // 인적사항, 학적 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentLoginInfo.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        model.addAttribute("majorData", majorData);

        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentLoginInfo.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentLoginInfo.getId());
            model.addAttribute("gradDate", gradDate.get("date"));
        } else {
            model.addAttribute("gradDate", "");
        }

        // 성적평점
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentLoginInfo.getId());
        // System.out.println("gradeAvg " + gradeAvg);
        // System.out.println("studentLoginInfo.getId() " + studentLoginInfo.getId());
        model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));


        return "/job/career/student/resumeUpdatePage";
    }

    @RequestMapping("resumeUpdateProcess")
    public String resumeUpdateProcess(
        @ModelAttribute JobCareerResumeDto jobCareerResumeDto,
        Model model
    ) {
        jobCareerStudentService.updateResume(jobCareerResumeDto);

        // List<JobCareerResumeDto> jobCareerResumeDtoList = jobCareerStudentService.findResumeByStudentId(studentLoginInfo.getId());
        // model.addAttribute("jobCareerResumeDtoList", jobCareerResumeDtoList);
        // System.out.println(jobCareerResumeDtoList);
        return "redirect:/job/career/student/resumeListPage";
    }

    @RequestMapping("recruitmentListPage")
    public String recruitmentListPage(
        Model model
    ) {
        // 회사이름, 공고 제목, 공고 직무 대분류, 주당 근무 일수, 고용형태, 공고 등록일, 마감일... 지원하기버튼(공고 번호 필요)
        List<Map<String,Object>> recruitmentList = jobCareerStudentService.findAllRecruitment();
        System.out.println(recruitmentList);
        model.addAttribute("recruitmentList", recruitmentList);
        return "job/career/student/recruitmentListPage";
    }

    @RequestMapping("companyInfoPage")
    public String companyInfoPage(
        Model model,
        @RequestParam("companyId") int companyId
    ) {
        // 걍 회사 모든 정보 나오게 하면 됨..
        List<Map<String,Object>> recruitmentList = jobCareerStudentService.findAllRecruitment();
        // System.out.println(recruitmentList);
        model.addAttribute("recruitmentList", recruitmentList);
        return "job/career/student/companyInfoPage";
    }

    @RequestMapping("recruitmentDetailPage")
    public String recruitmentDetailPage(
        Model model,
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String,Object> recruitmentData = jobCareerStudentService.findRecruitmentDetailInfoById(recruitmentId);
        System.out.println(recruitmentData);
        model.addAttribute("recruitmentData", recruitmentData);

        int currentYear = LocalDate.now().getYear();  // 현재 연도
        model.addAttribute("currentYear", currentYear);

        Object foundedYearObj = recruitmentData.get("founded_year");
        int foundedYearInt = 0;
        int yearsInBusiness = 0;

        if (foundedYearObj != null && foundedYearObj instanceof String) {
            String foundedYearStr = (String) foundedYearObj;
            String[] dateParts = foundedYearStr.split("-");
            if (dateParts.length > 0) {
                foundedYearInt = Integer.parseInt(dateParts[0]);
            }
        } else if (foundedYearObj != null && foundedYearObj instanceof java.sql.Date) {
            java.sql.Date foundedDate = (java.sql.Date) foundedYearObj;
            LocalDate localFoundedDate = foundedDate.toLocalDate();
            foundedYearInt = localFoundedDate.getYear();
        }

        // 현재 연도에서 설립 연도를 빼서 몇 년차인지 계산
        yearsInBusiness = currentYear - foundedYearInt;
        model.addAttribute("yearsInBusiness", yearsInBusiness);

        // System.out.println(model);

        return "job/career/student/recruitmentDetailPage";
    }


    // @RequestMapping("companyApplictionDetailPage")
    // public String companyApplictionDetailPage(
    //     @RequestParam("applicationId") int applicationId,
    //     Model model
    // ) {
    //     // System.out.println(applicationId);
    //     // 지원서 정보 불러오기
    //     JobCareerApplicationDto applicationDto = jobCareerCompanyService.findApplicationById(applicationId);
    //     model.addAttribute("applicationDto", applicationDto);

    //     // createdAt 포맷팅 (yyyy-MM-dd HH:mm:ss)
    //     LocalDateTime createdAt = applicationDto.getCreatedAt();
    //     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    //     String formattedApplicationCreatedAt = createdAt.format(formatter);

    //     // 포맷팅된 createdAt을 model에 추가
    //     model.addAttribute("formattedApplicationCreatedAt", formattedApplicationCreatedAt);

    //     // 공고 요약용 정보 불러오기
    //     JobCareerRecruitmentPostingDto recruitmentDto = jobCareerCompanyService.findRecruitmentByApplicationId(applicationId);
    //     model.addAttribute("recruitmentDto", recruitmentDto);

    //     // 고용(근무)형태 불러오기
    //     JobCareerEmploymentTypeDto employmentTypeDto = jobCareerCompanyService.findEmploymentTypeById(recruitmentDto.getEmploymentTypeId());
    //     model.addAttribute("employmentTypeDto", employmentTypeDto);

    //     // 급해서 아무거나 일단 당겨옴. 잡 카테고리랑 연봉 처리 있는ㄱ ㅓㄹ로  공고 요약용 정보 불러오기
    //     Map<String,Object> recruitmentDto2 = jobCareerCompanyService.findRecruitmentPostingById(recruitmentDto.getId());
    //     model.addAttribute("recruitmentDto2", recruitmentDto2);

    //     // 지원자 이력서 불러올거
    //     JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(applicationDto.getResumeId());
    //     model.addAttribute("jobCareerResumeDto", jobCareerResumeDto);
    //     // System.out.println(jobCareerResumeDto);

    //     // 지원자 정보 불러오기
    //     StudentDto studentDto =  jobCareerStudentService.findStudentInfo(jobCareerResumeDto.getStudentId());
    //     // System.out.println(studentDto);
    //     model.addAttribute("studentDto", studentDto);

    //     // 인적사항, 학적 가져올거
    //     // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
    //     // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
    //     Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
    //     Date entranceDate = (Date) majorData.get("entrance_year");
    //     String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
    //     majorData.put("entrance_year", entranceYear);
    //     model.addAttribute("majorData", majorData);

    //     // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
    //     if(studentDto.getStatus().equals("grad")) {
    //         Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
    //         model.addAttribute("gradDate", gradDate.get("date"));
    //     } else {
    //         model.addAttribute("gradDate", "");
    //     }

    //     // 성적평점
    //     Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
    //     model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));

    //     // System.out.println(model);

    //     return "job/career/student/studentApplictionDetailPage";
    // }

    @RequestMapping("studentApplicationListPage")
    public String studentApplicationListPage(
        Model model
    ) {
        // 테이블 = 지원 번호, 지원자 성명, 공고 제목, 생년월일, 접수일자, 희망연봉, 지원직무, 열람여부, 지원상태
        // 끌어올거 지원내역, 채용공고, 이력서, 채용공고 직무 중분류, 직무 중분류, 직무 대분류
        // JobCareerExternalCompanyDto jobCareerExternalCompanyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationLoginInfo.getId());
        // List<Map<String,Object>> dataList = jobCareerCompanyService.findAllApplicationByCompanyId(jobCareerExternalCompanyDto.getId());
        // System.out.println(dataList);

        // // 현재 날짜 가져오기
        // LocalDate currentDate = LocalDate.now();
        // // model.addAttribute("currentDate", currentDate);

        // // 상태 업데이트: 지원 마감일과 현재 날짜를 비교하여 상태 변경

        // if (dataList.size() > 0) {
        //     for (Map<String, Object> data : dataList) {
        //         String applyResult = (String) data.get("apply_result");
        //         Object applyDeadlineObj = data.get("apply_deadline");
        //         String applyResultStatus = applyResult; // 기본값은 apply_result 상태 그대로

        //         // System.out.println(applyResult);
        //         String isRead = (String) data.get("is_read");
        //         System.out.println(data.get("is_read"));
        //         // System.out.println(applyDeadlineObj);
        //         // System.out.println(applyResultStatus);

        //         // "서류합격" 상태는 그대로 출력
        //         if ("서류합격".equals(applyResult)) {
        //             applyResultStatus = "서류합격";
        //         } else {
        //             // apply_deadline이 null이 아니면 날짜로 파싱
        //             if (applyDeadlineObj != null) {
        //                 // apply_deadline이 java.sql.Date 타입이라면
        //                 if (applyDeadlineObj instanceof java.sql.Date) {
        //                     java.sql.Date sqlDate = (java.sql.Date) applyDeadlineObj;
        //                     LocalDate applyDeadline = sqlDate.toLocalDate(); // LocalDate로 변환

        //                     // 지원완료 상태이고, 마감일이 현재 날짜 이후면 "불합격"
        //                     if ("지원완료".equals(applyResult) && applyDeadline.isBefore(LocalDate.now())) {
        //                         applyResultStatus = "불합격";
        //                     } else if ("지원완료".equals(applyResult)) {
        //                         // 지원완료 상태이고, 마감일이 지나지 않으면 "지원완료"
        //                         applyResultStatus = "지원완료";
        //                     }
        //                 }
        //             } else {
        //                 // apply_deadline이 없으면 불합격 처리
        //                 applyResultStatus = "불합격";
        //             }
        //         }

        //         // 결과 상태를 데이터에 추가
        //         data.put("apply_result_status", applyResultStatus);
        //         data.put("isRead", isRead);

        //          // salary_type과 salary 값 처리
        //         String salaryType = (String) data.get("salary_type");
        //         Integer salary = (Integer) data.get("salary");
        //         String salaryInfo = "";

        //         // 연봉/월급의 경우 salary와 "만원"을 붙여서 출력
        //         if ("연봉".equals(salaryType) || "월급".equals(salaryType)) {
        //             if (salary != null) {
        //                 salaryInfo = salary + "만원";
        //             }
        //         } else {
        //             // 연봉이나 월급이 아닌 경우 salary_type만 출력
        //             salaryInfo = salaryType;
        //         }

        //         // salary_info 값을 데이터에 추가
        //         data.put("salary_info", salaryInfo);
        //     }
        // }
        // System.out.println(dataList);
        // model.addAttribute("dataList", dataList);
        return "job/career/student/studentApplicationListPage";
    }


}
