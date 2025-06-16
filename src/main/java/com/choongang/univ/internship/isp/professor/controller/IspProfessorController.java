package com.choongang.univ.internship.isp.professor.controller;

import com.choongang.univ.internship.isp.professor.service.IspProfessorServiceImpl;
import com.choongang.univ.portal.dto.ProfessorDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@RequestMapping("internship/isp/professor")
@Controller
public class IspProfessorController {
    @Autowired
    private IspProfessorServiceImpl ispProfessorService;

    @RequestMapping("internshipManagement")
    public String internshipManagement(HttpSession session, Model model) {
        ProfessorDto professorDto = (ProfessorDto) session.getAttribute("profLoginInfo");
        if (professorDto == null) {
            return "/portal/auth/login/profLoginPage";
        }

        List<Map<String, Object>> recruitList = ispProfessorService.getMyRecruitList(professorDto.getId());
        model.addAttribute("recruitList", recruitList);

        return "internship/isp/professor/internshipManagement";
    }

    @RequestMapping("inputScorePage")
    public String inputScorePage(HttpSession session, Model model) {
        ProfessorDto professorDto = (ProfessorDto) session.getAttribute("profLoginInfo");
        if (professorDto == null) {
            return "/portal/auth/login/profLoginPage";
        }

        List<Map<String, Object>> myRecruitList = ispProfessorService.getMyRecruitList(professorDto.getId());
        model.addAttribute("myRecruitList", myRecruitList);

        return "internship/isp/professor/inputScorePage";
    }

    

}
