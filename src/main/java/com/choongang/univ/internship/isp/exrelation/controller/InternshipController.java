package com.choongang.univ.internship.isp.exrelation.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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

    // ///////////////////////////////////// 페이지 ////////////////////////////////

    // 만족도 결과 페이지
    @RequestMapping("internshipFeedback")
    public String internshipFeedback(HttpSession session, Model model){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        List<Map<String, Object>> recruitList = internshipService.getMyScoreList(exRelationDto.getId());
        model.addAttribute("recruitList", recruitList);
        
        return "internship/isp/exrelation/internshipFeedback";
    }

    // 글 수정 페이지 이동
    @RequestMapping("updateInternship")
    public String updateInternship(HttpSession session, Model model, @RequestParam("recruitId") int recruitId){
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "portal/auth/login/exRelationLoginPage";  // 세션에 로그인 정보 없음
        }

        IspRecruitDto ispRecruitDto = internshipService.getRecruitInfo(recruitId);
        model.addAttribute("ispRecruitDto", ispRecruitDto);

        List<String> departmentNameList = internshipService.departmentNameList();
        model.addAttribute("departmentNameList", departmentNameList);

        return "internship/isp/exrelation/updateInternship";
    }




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

    // 글 수정 프로세스
    @RequestMapping("internshipUpdateProcess")
    public String internshipUpdateProcess(
        HttpSession session,
        Model model,
        @ModelAttribute IspRecruitDto ispRecruitDto
    ){
        // 준형님 정보 빼오기
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        // 우리쪽 정보 삽입된 Dto
        InternshipExRelationDto internshipExRelationDto = exRelationService.getMyExRelationInfo(exRelationDto.getId());
        model.addAttribute("exRelationInfo", internshipExRelationDto);
        model.addAttribute("exRelationLoginInfo", exRelationDto);

        internshipService.updateRecruit(ispRecruitDto);

        return "redirect:/internship/isp/exrelation/internshipManagement?id=" + exRelationDto.getId();
        
        
    }


}
