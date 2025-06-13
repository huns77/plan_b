package com.choongang.univ.internship.isp.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspApplicationFormWrapper;
import com.choongang.univ.internship.isp.dto.IspCertificationDto;
import com.choongang.univ.internship.isp.dto.IspLanguageDto;
import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/student")
@Controller
public class IspApplicationController {
    @Autowired
    private IspApplicationServiceImpl ispApplicationService;

    // //////////////////////////////// 페이지 /////////////////////////////////////
    @RequestMapping("myInternshipStatus")
    public String myInternshipStatus(){
        return "/internship/isp/student/myInternshipStatus";
    }

    @RequestMapping("gradeCheck.html")
    public String gradeCheck(){
        return "/internship/isp/student/gradeCheck";
    }







    // //////////////////////////////// 프로세스 /////////////////////////////////////

    // 신청서 저장 프로세스
    @RequestMapping("createApplicationProcess")
    public String createApplicationProcess(
        HttpSession session,
        Model model,
        @ModelAttribute IspApplicationFormWrapper formWrapper
    ){

        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "/portal/auth/login/studentLoginPage";  // 세션에 로그인 정보 없음
        }
        
        model.addAttribute("studentDto", studentDto);

        ispApplicationService.createApplicationAllData(
            formWrapper.getIspStudentApplicationDto(), 
            formWrapper.getIspCertificationDtos(),
            formWrapper.getIspLanguageDtos());

        return "redirect:/internship/isp/student/applicationManagement";
    }

    //
    

}
