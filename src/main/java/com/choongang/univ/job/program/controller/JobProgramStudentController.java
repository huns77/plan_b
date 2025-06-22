package com.choongang.univ.job.program.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.job.program.dto.JobProgramApplicationDto;
import com.choongang.univ.job.program.dto.JobProgramApplyDto;
import com.choongang.univ.job.program.dto.JobProgramReviewDto;
import com.choongang.univ.job.program.dto.LoginStudentDto;
import com.choongang.univ.job.program.service.JobProgramStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/program/student")
public class JobProgramStudentController { 

    @Autowired
    private JobProgramStudentServiceImpl jobProgramStudentService;

    // 1. [학생] 프로그램 목록 조회 (전체 + 접수상태 필터)
    @RequestMapping("showStudentProgramListPage")
    public String showStudentProgramListPage(
            @RequestParam(value = "applyStatus", required = false) List<String> applyStatusList,
            @RequestParam(value = "category", required = false) String category,
            Model model) {

        List<Map<String, Object>> programList;

        // 접수 상태 필터링 관련
        if (applyStatusList == null || applyStatusList.isEmpty()) {
            // 접수 상태 필터 없을 경우: 전체 접수 중인 프로그램 목록
            programList = jobProgramStudentService.getAllRegisteredProgramList();
        } else {
            // 접수 상태 필터 있는 경우
            programList = jobProgramStudentService.getProgramListByApplyStatues(applyStatusList);
        }

        // 카테고리 필터링 관련
        if ((applyStatusList == null || applyStatusList.isEmpty()) && category != null && !category.isEmpty()) {
            // 카테고리 필터만 있을 경우
            programList = jobProgramStudentService.getProgramListByCategory(category);
        } else if (applyStatusList != null && !applyStatusList.isEmpty()) {
            // 접수 상태 필터 있을 경우
            programList = jobProgramStudentService.getProgramListByApplyStatues(applyStatusList);
        } else {
            // 기본 전체
            programList = jobProgramStudentService.getAllRegisteredProgramList();
        }

        model.addAttribute("programList", programList);
        model.addAttribute("applyStatusList", applyStatusList);
        model.addAttribute("selectedCategory", category);
        
        return "job/program/student/showStudentProgramListPage";
    }






    // 2. [학생] 프로그램 상세 페이지 조회
    @RequestMapping("showStudentProgramDetailPage")
    public String showStudentProgramDetailPage(@RequestParam("programId") int programId, HttpSession session, Model model) {

        // 1. 프로그램 정보 조회
        Map<String, Object> program = jobProgramStudentService.getProgramDetailByProgramId(programId); // 프로그램 정보
        List<String> detailImages = jobProgramStudentService.getProgramDetailImagesByProgramId(programId); // 상세 이미지

        if (program == null) {
            model.addAttribute("errorMessage", "해당 프로그램 정보를 찾을 수 없습니다.");
            return "job/program/student/showStudentProgramListPage"; // 또는 오류 페이지
        }

        // 학과 및 학년명 세팅
        // String departmentNames = program.get("departmentNames") != null ? program.get("departmentNames").toString() : "";
        // String gradeLevelNames = program.get("gradeLevels") != null ? program.get("gradeLevels").toString() : "";


        // 2. 시간 포맷 처리 (오전/오후 h:mm)
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("a h:mm", Locale.KOREA);

        try {
            if (program.get("beginsAt") != null) {
                LocalTime beginsAt = LocalTime.parse(program.get("beginsAt").toString());
                program.put("formattedBeginsAt", beginsAt.format(timeFormatter));
            }
            if (program.get("endsAt") != null) {
                LocalTime endsAt = LocalTime.parse(program.get("endsAt").toString());
                program.put("formattedEndsAt", endsAt.format(timeFormatter));
            }
        } catch (Exception e) {
            System.out.println("시간 포맷 오류: " + e.getMessage());
        }

        
        // 로그인 여부 체크
        StudentDto loginUser = (StudentDto)session.getAttribute("studentLoginInfo");
        model.addAttribute("loginUser", loginUser); // 로그인 안해도 페이지는 보임 단, 신청은 못함
        
        System.out.println("로그인 사용자 확인: " + loginUser);
        
        // 4. 프로그램 신청 여부 확인
        boolean isAppliedToProgram = false;
        if (loginUser != null) {
            isAppliedToProgram = jobProgramStudentService.isStudentApplied(programId, loginUser.getId());
            System.out.println("신청 여부: " + isAppliedToProgram);
        }
        
        // 뷰에 넘겨줄 것들
        model.addAttribute("program", program); // 프로그램 정보
        model.addAttribute("detailImages", detailImages); // 상세 이미지
        // model.addAttribute("departmentNames", departmentNames);
        // model.addAttribute("gradeLevelNames", gradeLevelNames);
        model.addAttribute("isAppliedToProgram", isAppliedToProgram); // 프로그램 신청여부


        return "job/program/student/showStudentProgramDetailPage";
    }






    // 3. [학생] 프로그램 신청
    @PostMapping("applyToProgramProcess")
    public String applyToProgramProcess(
        @ModelAttribute JobProgramApplyDto jobProgramApplyDto,
        RedirectAttributes redirectAttributes

    ) {

        // agreedToPrivacy 처리
        if (!"Y".equals(jobProgramApplyDto.getAgreedToPrivacy())) {
            jobProgramApplyDto.setAgreedToPrivacy("N");
        }        

        String result = jobProgramStudentService.applyToProgram(jobProgramApplyDto);
        
        if("full".equals(result)) {
            redirectAttributes.addFlashAttribute("errorMessage", "정원이 초과되어 신청할 수 없습니다.");
            return "redirect:/job/program/student/showStudentProgramDetailPage?programId=" + jobProgramApplyDto.getProgramId();
        }

        return "redirect:/job/program/student/showStudentProgramDetailPage?programId=" + jobProgramApplyDto.getProgramId();
    }







    // 4. [학생] 프로그램 신청 내역
    // 학생 프로그램 신청 내역 조회
    @RequestMapping("showStudentMyApplicationList")
    public String showStudentMyApplicationList(HttpSession session, Model model) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
        
        if (loginUser == null) {
            return "redirect:/portal/studentLoginPage";
        }

        int studentId = loginUser.getId();
        List<JobProgramApplicationDto> appliedProgramList = jobProgramStudentService.findAppliedProgramListByStudentId(studentId);

        int applyCount = 0;
        int runningCount = 0;
        int completeCount = 0;

        for (JobProgramApplicationDto program : appliedProgramList) {
            if ("Y".equals(program.getIsRunning())) {
                runningCount++;
            } else if (!"Y".equals(program.getIsEnded())) {
                applyCount++;
            }

            if ("Y".equals(program.getIsCompleted())) {
                completeCount++;
            }
        }

        model.addAttribute("appliedProgramList", appliedProgramList);
        model.addAttribute("applyCount", applyCount);
        model.addAttribute("runningCount", runningCount);
        model.addAttribute("completeCount", completeCount);

        return "job/program/student/showStudentMyApplicationList";
    }



    @PostMapping("saveReview")
    public String saveReview(@ModelAttribute JobProgramReviewDto jobProgramReviewDto, HttpSession session) {
        
        // 세션에서 studentLoginInfo 객체를 꺼냄
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");

        if (loginUser == null) {
            return "redirect:/portal/studentLoginPage";
        }

        // studentId 설정
        jobProgramReviewDto.setStudentId(loginUser.getId());
        jobProgramReviewDto.setIsVisible("Y");

        jobProgramStudentService.saveReview(jobProgramReviewDto);

        return "redirect:/job/program/student/showStudentMyApplicationList?reviewSaved=true";
    }


}
