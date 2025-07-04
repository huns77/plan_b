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
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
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

// 1. [학생] 프로그램 목록 조회
@RequestMapping("showStudentProgramListPage")
public String showStudentProgramListPage(
        @RequestParam(value = "applyStatus", required = false) List<String> applyStatusList,
        @RequestParam(value = "category", required = false) String category,
        HttpSession session,
        Model model) {

    // 로그인 사용자 정보
    StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
    if (loginUser != null && session.getAttribute("studentLoginInfo") == null) {
        session.setAttribute("studentLoginInfo", loginUser);
    }

    Integer studentId = (loginUser != null) ? loginUser.getId() : null;

    // 중요글 먼저 정렬된 프로그램 목록 조회
    List<Map<String, Object>> programList =
        jobProgramStudentService.getProgramListByFilter(null, applyStatusList, category, studentId);

    model.addAttribute("programList", programList);
    model.addAttribute("applyStatusList", applyStatusList);
    model.addAttribute("selectedCategory", category);

    model.addAttribute("currentMenu", "showStudentProgramListPage");

    return "job/program/student/showStudentProgramListPage";
}


// 2. [학생] 프로그램 상세 페이지
@RequestMapping("showStudentProgramDetailPage")
public String showStudentProgramDetailPage(

    @RequestParam("programId") Integer programId, HttpSession session, Model model) {

    // 로그인 사용자 정보 동기화
    StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
    Integer studentId = loginUser != null ? loginUser.getId() : null;

    if (loginUser != null && session.getAttribute("studentLoginInfo") == null) {
        session.setAttribute("studentLoginInfo", loginUser);
    }

    // 1. 조회 로그 저장
    jobProgramStudentService.insertProgramViewLog(programId, studentId);

    System.out.println("받은 programId: " + programId); // 로그로 확인

    Map<String, Object> program = jobProgramStudentService.getProgramDetailByProgramId(programId, studentId); // 프로그램 정보
    List<String> detailImages = jobProgramStudentService.getProgramDetailImagesByProgramId(programId); // 이미지
    List<Map<String, Object>> recentReviews = jobProgramStudentService.getRecentVisibleReviewListByProgramId(programId, 3); // 후기
    
    Integer categoryId = (Integer) program.get("categoryId");
    if (categoryId != null) {
        List<Map<String, Object>> recommendedPrograms = 
            jobProgramStudentService.getRecommendedProgramListByCategoryId(programId, categoryId); // 추천 프로그램
        model.addAttribute("recommendedPrograms", recommendedPrograms);
    }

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

    model.addAttribute("loginUser", loginUser);
    boolean isAppliedToProgram = false;
    if (loginUser != null) {
        isAppliedToProgram = jobProgramStudentService.isStudentApplied(programId, loginUser.getId());
    }

    // 스크랩 여부 판단해서 전달
    boolean isScrapped = false;
    if (loginUser != null) {
        isScrapped = jobProgramStudentService.isMyScrap(programId, loginUser.getId());
    }

    // 조회수 증가
    jobProgramStudentService.increaseProgramViewCount(programId);
    
    // 세부회차 정보 확인
    List<JobProgramDailyLecturePlanDto> lectureList = jobProgramStudentService.getLecturePlanListByProgramId(programId);

    model.addAttribute("program", program);
    model.addAttribute("detailImages", detailImages);
    model.addAttribute("isAppliedToProgram", isAppliedToProgram);
    model.addAttribute("recentReviews", recentReviews);
    model.addAttribute("isScrapped", isScrapped); // 스크랩 여부
    model.addAttribute("lectureList", lectureList); // 세부회차정보

    model.addAttribute("currentMenu", "showStudentProgramDetailPage");


    System.out.println("프로그램 상세 정보: " + program);
    System.out.println(">>> 받은 programId: " + programId);

    System.out.println("중요글 여부 (로그): " + program.get("isHighlight"));


    return "job/program/student/showStudentProgramDetailPage";
}

// 3. [학생] 프로그램 신청
@PostMapping("applyToProgramProcess")
public String applyToProgramProcess(
    @ModelAttribute JobProgramApplyDto jobProgramApplyDto,
    HttpSession session, // ✅ 세션 추가
    RedirectAttributes redirectAttributes
) {
    // ✅ 로그인 사용자 정보 동기화
    StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
    if (loginUser != null && session.getAttribute("studentLoginInfo") == null) {
        session.setAttribute("studentLoginInfo", loginUser);
    }

    if (!"Y".equals(jobProgramApplyDto.getAgreedToPrivacy())) {
        jobProgramApplyDto.setAgreedToPrivacy("N");
    }

    String result = jobProgramStudentService.applyToProgram(jobProgramApplyDto);
    if ("full".equals(result)) {
        redirectAttributes.addFlashAttribute("errorMessage", "정원이 초과되어 신청할 수 없습니다.");
    }

    return "redirect:/job/program/student/showStudentProgramDetailPage?programId=" + jobProgramApplyDto.getProgramId();
}

// 4. [학생] 신청 내역
@RequestMapping("showStudentMyApplicationList")
public String showStudentMyApplicationList(HttpSession session, Model model) {
    StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");

    // 로그인 사용자 정보 동기화
    if (loginUser != null && session.getAttribute("studentLoginInfo") == null) {
        session.setAttribute("studentLoginInfo", loginUser);
    }

    if (loginUser == null) {
        return "redirect:/portal/studentLoginPage?redirectUrl=/job/program/student/showStudentMyApplicationList";
    }

    int studentId = loginUser.getId();
    List<JobProgramApplicationDto> appliedProgramList = jobProgramStudentService.findAppliedProgramListByStudentId(studentId);

    int applyCount = 0, runningCount = 0, completeCount = 0;
    for (JobProgramApplicationDto program : appliedProgramList) {
        if ("Y".equals(program.getIsRunning())) runningCount++;
        else if (!"Y".equals(program.getIsEnded())) applyCount++;
        if ("Y".equals(program.getIsCompleted())) completeCount++;
    }

    // 후기 미작성 수 구하기
    int pendingReviewCount = 0;
    for (JobProgramApplicationDto program : appliedProgramList) {
        if ("Y".equals(program.getIsCompleted()) && !"Y".equals(program.getIsReviewed())) {
            pendingReviewCount++;
        }
    }



    model.addAttribute("appliedProgramList", appliedProgramList);
    model.addAttribute("applyCount", applyCount);
    model.addAttribute("runningCount", runningCount);
    model.addAttribute("completeCount", completeCount);
    model.addAttribute("currentMenu", "showStudentMyApplicationList");
    model.addAttribute("pendingReviewCount", pendingReviewCount);

    model.addAttribute("currentMenu", "showStudentMyApplicationList");


    for (JobProgramApplicationDto program : appliedProgramList) {
    System.out.println("programTitle = " + program.getProgramTitle());
    System.out.println("isRunning = " + program.getIsRunning());
    System.out.println("isReviewed = " + program.getIsReviewed());
}


    return "job/program/student/showStudentMyApplicationList";
}

// 5. [학생] 후기 작성
@PostMapping("saveReview")
public String saveReview(@ModelAttribute JobProgramReviewDto jobProgramReviewDto, HttpSession session) {
    StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");

    // ✅ 로그인 사용자 정보 동기화
    if (loginUser != null && session.getAttribute("studentLoginInfo") == null) {
        session.setAttribute("studentLoginInfo", loginUser);
    }

    if (loginUser == null) {
        return "redirect:/portal/studentLoginPage";
    }

    jobProgramReviewDto.setStudentId(loginUser.getId());
    jobProgramReviewDto.setIsVisible("Y");
    jobProgramStudentService.saveReview(jobProgramReviewDto);
    session.setAttribute("reviewSaveContent", jobProgramReviewDto.getReviewContent());

    return "redirect:/job/program/student/showStudentMyApplicationList?reviewSaved=true";
}












}
