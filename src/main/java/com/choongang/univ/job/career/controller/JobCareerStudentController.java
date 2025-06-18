package com.choongang.univ.job.career.controller;

import java.time.LocalDate;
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
import com.choongang.univ.job.career.service.JobCareerStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/career/student")
public class JobCareerStudentController {
    @Autowired
    private JobCareerStudentServiceImpl jobCareerStudentService;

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




}
