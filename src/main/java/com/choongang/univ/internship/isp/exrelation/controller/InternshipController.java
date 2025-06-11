package com.choongang.univ.internship.isp.exrelation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import com.choongang.univ.internship.isp.exrelation.service.ExRelationServiceImpl;
import com.choongang.univ.internship.isp.exrelation.service.InternshipServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("internship/isp/exrelation")
@Controller
public class InternshipController {
    @Autowired
    private InternshipServiceImpl internshipService;
    @Autowired
    private ExRelationServiceImpl exRelationService;

    // ////////////////////////////// 프로세스 /////////////////////////////////

    // 글 등록 프로세스
    @RequestMapping("internshipRegisterProcess")
    public String internshipRegisterProcess(
        HttpSession session, 
        Model model, 
        @ModelAttribute IspRecruitDto ispRecruitDto){
        
            // 준형님 정보 빼오기
            ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

            // 우리쪽 정보 삽입된 Dto
            InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
            model.addAttribute("exRelationInfo", internshipExRelationDto);
            model.addAttribute("exRelationLoginInfo", exRelationDto);

            // 정보등록로직
            internshipService.createRecruit(ispRecruitDto);

            return "redirect:/internship/isp/exrelation/internshipManagement?id=" + exRelationDto.getId();
    }


}
