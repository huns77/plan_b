package com.choongang.univ.internship.isp.exrelation.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.internship.isp.dto.IspInternshipStudentDto;
import com.choongang.univ.internship.isp.exrelation.service.ExRelationServiceImpl;
import com.choongang.univ.internship.isp.exrelation.service.InternshipServiceImpl;
import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/internship/isp/exrelation")
public class RestExRelationController {
    @Autowired 
    private ExRelationServiceImpl exRelationService;
    @Autowired
    private IspApplicationServiceImpl ispApplicationService;
    @Autowired
    private InternshipServiceImpl internshipService;

    @RequestMapping("whoAmI")
    public Map<String, Object> whoAmI(HttpSession session){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        
        Map<String, Object> map = new HashMap<>();
        map.put("exRelationLoginInfo", exRelationDto);
        return map;
    }


    // 실습신청 학생 신청서 확인
    @RequestMapping("detailStudentApplicationInfo")
    public Map<String, Object> detailStudentApplicationInfo(
        @RequestParam("recruitId") int recruitId,
        @RequestParam("studentId") int studentId){
        Map<String, Object> map = new HashMap<>();

        IspStudentApplicationDto ispStudentApplicationDto = internshipService.getStudentApplicationInfo(recruitId, studentId);
        map.put("ispStudentApplicationDto", ispStudentApplicationDto);

        Map<String, Object> applicationInfo = internshipService.getStudentApplication(recruitId, studentId);
        map.put("applicationInfo", applicationInfo);

        StudentDto studentDto = internshipService.getStudentInfo(studentId);
        map.put("studentDto", studentDto);

        String major = ispApplicationService.getStudentMajor(studentId);
        map.put("major", major);

        return map;
    }


    // 학생 점수 입력
    @RequestMapping("submitScore")
    public Map<String, Object> submitScore(
        @RequestParam("studentId") int studentId,
        @RequestParam("recruitId") int recruitId,
        @RequestParam("score") int score
    ){
        Map<String, Object> map = new HashMap<>();


        IspInternshipStudentDto intern = internshipService.internInfo(studentId, recruitId);
        internshipService.inputInternScore(intern.getId(), score);
        internshipService.updateProgressToFinish(recruitId);
        map.put("result", "success");
        return map;
    }

    // 점수 줬는지 확인
    @RequestMapping("isItScore")
    public Map<String, Object> isItScore(
        @RequestParam("recruitId") int recruitId,
        @RequestParam("studentId") int studentId
    ){
        Map<String, Object> map = new HashMap<>();

        int count = internshipService.isItScore(recruitId, studentId);
        map.put("result", count);
        return map;

    }

    // 정보 입력했는지 확인
    @RequestMapping("confirmMyInfo")
    public Map<String, Object> confirmMyInfo(
        @RequestParam("exRelationId") int exRelationId
    ){
        Map<String, Object> map = new HashMap<>();
        int count = exRelationService.confirmMyInfo(exRelationId);
        System.out.println("count는: " + count);
        map.put("result", count);
        return map;

    }


    // 실습 진행중으로 변경
    @RequestMapping("startInternship")
    public Map<String, Object> startInternship(@RequestParam("recruitId") int recruitId){
        Map<String, Object> map = new HashMap<>();
        internshipService.updateProgress(recruitId);

        map.put("result", "success");
        return map;
    }



}
