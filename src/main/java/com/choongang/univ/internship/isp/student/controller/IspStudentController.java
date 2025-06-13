package com.choongang.univ.internship.isp.student.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.internship.isp.student.service.IspStudentServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/student")
@Controller
public class IspStudentController {
    @Autowired
    public IspStudentServiceImpl ispStudentService;
    @Autowired
    public IspApplicationServiceImpl ispApplicationService;


    // //////////////////////////////// 페이지 /////////////////////////////////////

    @RequestMapping("internshipApplication")
    public String internshipApplication(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            return "/portal/auth/login/studentLoginPage";
        }

        List<Map<String, Object>> info = ispStudentService.getAgreeRecruitAllData();
        model.addAttribute("information", info);
        
        return "/internship/isp/student/internshipApplication";
    }

    @RequestMapping("detailInternshipInfo")
    public String detailInternshipInfo(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null){
            return "/portal/auth/login/studentLoginPage";
        }

        List<Map<String, Object>> info = ispStudentService.getAgreeRecruitAllData();
        model.addAttribute("information", info);
        
        return "/internship/isp/student/detailInternshipInfo";
    }

    @RequestMapping("applicationManagement")
    public String applicationManagement(HttpSession session, Model model){

        return "/internship/isp/student/applicationManagement";
    }

    // 신청서 등록페이지
    @RequestMapping("registerApplication")
    public String registerApplication(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "/portal/auth/login/studentLoginPage";  // 세션에 로그인 정보 없음
        }
        
        model.addAttribute("studentDto", studentDto);

        String major = ispApplicationService.getStudentMajor(studentDto.getId());
        model.addAttribute("major", major);

        return "/internship/isp/student/registerApplication";
    }

    // 테스트 페이지
    @RequestMapping("lala")
    public String lala (){
        return "/internship/isp/student/lala";
    }



}
