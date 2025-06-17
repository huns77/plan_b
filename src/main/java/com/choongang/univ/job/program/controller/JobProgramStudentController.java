package com.choongang.univ.job.program.controller;

import java.util.List;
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

        // model에 결과 저장
        model.addAttribute("programList", programList);
        model.addAttribute("applyStatusList", applyStatusList); // 접수 상태 필터 유지용
        model.addAttribute("selectedCategory", category); // 버튼 색상 채움 유지용
        return "job/program/student/showStudentProgramListPage";
    }
}
