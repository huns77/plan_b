package com.choongang.univ.job.program.controller;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.program.dto.JobProgramApplyDto;
import com.choongang.univ.job.program.dto.LoginStudentDto;
import com.choongang.univ.job.program.service.JobProgramStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/program/student")
public class JobProgramStudentController { 

    @Autowired
    private JobProgramStudentServiceImpl jobProgramStudentService;


    // 로그인
    @RequestMapping("login")
    public String login(@RequestParam String studentNo,
                        @RequestParam String password,
                        @RequestParam(required = false) Integer programId,
                        HttpSession session,
                        Model model) {
        // 로그인 확인
        LoginStudentDto loginUser = jobProgramStudentService.login(studentNo, password);

        if (loginUser != null) {
            session.setAttribute("loginUser", loginUser); // ⭐ 세션에 저장!
            System.out.println("✅ 세션 저장 직후 loginUser: " + session.getAttribute("loginUser"));
            return "redirect:/job/program/student/showStudentProgramDetailPage?programId=" + programId;
        } else {
            model.addAttribute("loginFail", true);
            return "student/loginPage"; // 로그인 실패 시 다시 로그인 폼으로
        }
    }

    @RequestMapping("logout")
    public String logout(HttpSession session) {
        session.invalidate(); // 세션 종료
        return "redirect:/student/loginPage";
    }





    // 1. [학생] 프로그램 목록 조회 (전체 + 접수상태 필터)
    @RequestMapping("showStudentProgramListPage")
    public String showStudentProgramListPage(
            @RequestParam(value = "applyStatus", required = false) List<String> applyStatusList,
            @RequestParam(value = "category", required = false) String category,
            Model model) {

        List<Map<String, Object>> programList;

        if (applyStatusList == null || applyStatusList.isEmpty()) {
            // 접수 상태 필터 없을 경우: 전체 접수 중인 프로그램 목록
            programList = jobProgramStudentService.getAllRegisteredProgramList();
        } else {
            // 접수 상태 필터 있는 경우
            programList = jobProgramStudentService.getProgramListByApplyStatues(applyStatusList);
        }

        model.addAttribute("programList", programList);
        model.addAttribute("applyStatusList", applyStatusList);
        model.addAttribute("selectedCategory", category);
        return "job/program/student/showStudentProgramListPage";
    }

    // 2. [학생] 프로그램 상세 페이지 조회
    @RequestMapping("showStudentProgramDetailPage")
    public String showStudentProgramDetailPage(@RequestParam("programId") int programId, HttpSession session, Model model) {

        Map<String, Object> program = jobProgramStudentService.getProgramDetailByProgramId(programId);
        List<String> detailImages = jobProgramStudentService.getProgramDetailImagesByProgramId(programId);

        if (program == null) {
            model.addAttribute("errorMessage", "해당 프로그램 정보를 찾을 수 없습니다.");
            return "job/program/student/showStudentProgramListPage"; // 또는 오류 페이지
        }

        // 학과 및 학년명 세팅
        String departmentNames = program.get("departmentNames") != null ? program.get("departmentNames").toString() : "";
        String gradeLevelNames = program.get("gradeLevels") != null ? program.get("gradeLevels").toString() : "";

        // 시간 포맷 (오전/오후 h:mm)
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

        model.addAttribute("program", program);
        model.addAttribute("detailImages", detailImages);
        model.addAttribute("departmentNames", departmentNames);
        model.addAttribute("gradeLevelNames", gradeLevelNames);

        Object loginUser = session.getAttribute("loginUser");
        System.out.println("로그인 유저: " + loginUser); // 실제 null인지 확인

        // 세션 사용자 객체를 직접 model에 담아주기
        // 여기 고치자
        StudentDto loginUserDto = (StudentDto)session.getAttribute("loginUser");
        if(loginUser != null) {
            model.addAttribute("loginUser", session.getAttribute("loginUser"));
        }

        System.out.println("프로그램 상세정보: " + program);
        System.out.println("요청된 programId: " + programId);
        System.out.println("조회된 program: " + program);

        return "job/program/student/showStudentProgramDetailPage";
    }




    // 3. [학생] 프로그램 신청
    // @RequestMapping("applyToProgramProcess")
    // public String applyToProgramProcess(
    //     @RequestParam("programId") int programId,
    //     @RequestParam("studentId") int studentId,
    //     @RequestParam("phone") String phone,
    //     @RequestParam("email") String email,
    //     @RequestParam(value = "agreedToPrivacy", required = false) String agreedToPrivacy
    // ) {

    //     JobProgramApplyDto jobProgramApplyDto = new JobProgramApplyDto();
    //     jobProgramApplyDto.setProgramId(programId);
    //     jobProgramApplyDto.setStudentId(studentId);
    //     jobProgramApplyDto.setPhone(phone);
    //     jobProgramApplyDto.setEmail(email);
    //     jobProgramApplyDto.setAgreedToPrivacy("on".equals(agreedToPrivacy) ? "Y" : "N");

    //     jobProgramStudentService.applyToProgram(jobProgramApplyDto);

    //     return "redirect:/job/program/student/showStudentProgramDetailPage";
    // }
}
