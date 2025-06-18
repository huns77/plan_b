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

import com.choongang.univ.job.program.service.JobProgramStudentServiceImpl;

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
    public String showStudentProgramDetailPage(@RequestParam("programId") int programId, Model model) {
        Map<String, Object> program = jobProgramStudentService.getProgramDetailByProgramId(programId);
        List<String> detailImages = jobProgramStudentService.getProgramDetailImagesByProgramId(programId);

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

        System.out.println("프로그램 상세정보: " + program);

        return "job/program/student/showStudentProgramDetailPage";
    }
}
