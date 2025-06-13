package com.choongang.univ.internship.isp.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspCertificationDto;
import com.choongang.univ.internship.isp.dto.IspLanguageDto;
import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/student")
@Controller
public class IspApplicationController {
    @Autowired
    private IspApplicationServiceImpl ispApplicationService;


    // 신청서 저장 프로세스
    @RequestMapping("createApplicationProcess")
    public String createApplicationProcess(
        HttpSession session,
        Model model,
        @ModelAttribute IspApplicationDto ispApplicationDto,
        @ModelAttribute List<IspCertificationDto> ispCertificationDtos,
        @ModelAttribute List<IspLanguageDto> ispLanguageDtos
    ){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        model.addAttribute("studentDto", studentDto);

        ispApplicationService.createApplicationAllData(ispApplicationDto, ispCertificationDtos, ispLanguageDtos);

        return "redirect:/internship/isp/student/applicationManagement";
    }
    

}
