package com.choongang.univ.job.program.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.service.JobProgramStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/job/program/student")
public class RestJobProgramStudentController {

    @Autowired
    private JobProgramStudentServiceImpl jobProgramStudentService;

    // 후기 더보기 버튼 누르면 뜨는 후기 전체 목록 모달
    @RequestMapping("/getReviewListByProgramId")
    public List<Map<String, Object>> getReviewListByProgramId(@RequestParam("programId") int programId) {
        return jobProgramStudentService.getVisibleReviewList(programId);
    }





    // 스크랩 추가
    @RequestMapping("scrap")
    public Map<String, Object> scrap(HttpSession session, @RequestParam("programId") int programId) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");

        jobProgramStudentService.scrap(programId, loginUser.getId());

        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }


    // 스크랩 제거
    @RequestMapping("unscrap")
    public Map<String, Object> unscrap(HttpSession session, @RequestParam("programId") int programId) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");

        jobProgramStudentService.unscrap(programId, loginUser.getId());

        Map<String, Object> map = new HashMap<>();
        map.put("result", "success");
        return map;
    }

    // 스크랩 여부
    @RequestMapping("isScrapped")
    public Map<String, Object> isScrapped(HttpSession session,
        @RequestParam(value = "programId", required = false) String programIdStr) {

        Map<String, Object> map = new HashMap<>();

        if (programIdStr == null || programIdStr.equals("null")) {
            map.put("result", false);
            return map;
        }

        Integer programId;
        try {
            programId = Integer.parseInt(programIdStr);
        } catch (NumberFormatException e) {
            map.put("result", false);
            return map;
        }

        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
        boolean isScrapped = false;

        if (loginUser != null) {
            isScrapped = jobProgramStudentService.isMyScrap(programId, loginUser.getId());
        }

        map.put("result", isScrapped);
        return map;
    }


// 세션 확인용
    @RequestMapping("mySessionId")
    public Map<String, Object> mySessionId(HttpSession session) {
        // ✅ 세션 동기화
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
        if (loginUser != null && session.getAttribute("studentLoginInfo") == null) {
            session.setAttribute("studentLoginInfo", loginUser);
        }

        Map<String, Object> map = new HashMap<>();
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");

        map.put("result", (studentLoginInfo != null) ? studentLoginInfo.getId() : null);
        return map;
    }





    // 달력형 보기
    @RequestMapping("/showCalendarProgramList")
    public List<Map<String, Object>> showCalendarProgramList() {
        List<JobProgramDto> programList = jobProgramStudentService.getProgramListForCalendar();

        return programList.stream().map(program -> {
            Map<String, Object> map = new HashMap<>();
            map.put("title", program.getProgramTitle());
            map.put("start", program.getRunStartDate().toString());
            map.put("end", program.getRunEndDate().plusDays(1).toString()); // FullCalendar는 end exclusive
            map.put("url", "/job/program/student/showStudentProgramDetailPage?programId=" + program.getProgramId());
            return map;
        }).collect(Collectors.toList());
    }



    @GetMapping("/pagedList")
    public Map<String, Object> getPagedProgramList(
        @RequestParam(value = "page", defaultValue = "1") int page,
        @RequestParam(value = "size", defaultValue = "8") int size,
        @RequestParam(value = "applyStatus", required = false) String applyStatusList,
        @RequestParam(value = "category", required = false) String category,
        @RequestParam(value = "searchKeyword", required = false) String searchKeyword,
        
        HttpSession session
    ) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");
        Integer studentId = (loginUser != null) ? loginUser.getId() : null;

        int offset = (page - 1) * size;

        List<Map<String, Object>> pagedList = jobProgramStudentService.getProgramListPaged(
            offset, size, applyStatusList, category, studentId, searchKeyword
        );

        int totalCount = jobProgramStudentService.getTotalProgramCount(applyStatusList, category, searchKeyword);

        Map<String, Object> response = new HashMap<>();
        response.put("programs", pagedList);
        response.put("totalCount", totalCount);
        response.put("page", page);
        response.put("size", size);



        return response;
    }

}
