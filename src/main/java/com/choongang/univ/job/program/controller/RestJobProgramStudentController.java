package com.choongang.univ.job.program.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
    public Map<String, Object> isScrapped(HttpSession session, @RequestParam("programId") int programId) {
        StudentDto loginUser = (StudentDto) session.getAttribute("studentLoginInfo");

        boolean isScrapped = false;
        if (loginUser != null) {
            isScrapped = jobProgramStudentService.isMyScrap(programId, loginUser.getId());
        }

        Map<String, Object> map = new HashMap<>();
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




}
