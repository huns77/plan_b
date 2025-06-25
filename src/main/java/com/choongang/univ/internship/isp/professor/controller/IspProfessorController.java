package com.choongang.univ.internship.isp.professor.controller;

import com.choongang.univ.internship.isp.dto.IspProfessorStudentScoreDto;
import com.choongang.univ.internship.isp.professor.service.IspProfessorServiceImpl;
import com.choongang.univ.portal.dto.ProfessorDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@RequestMapping("internship/isp/professor")
@Controller
public class IspProfessorController {
    @Autowired
    private IspProfessorServiceImpl ispProfessorService;


    // /////////////////////////////// 페이지 /////////////////////////////////
    // 내가 지도교수가 된 실습리스트
    @RequestMapping("internshipManagement")
    public String internshipManagement(HttpSession session, Model model) {
        ProfessorDto professorDto = (ProfessorDto) session.getAttribute("profLoginInfo");
        if (professorDto == null) {
            return "redirect:/portal/profLoginPage?redirectUrl=/internship/isp/professor/internshipManagement";
        }

        List<Map<String, Object>> recruitList = ispProfessorService.getMyRecruitList(professorDto.getId());
        model.addAttribute("recruitList", recruitList);

        return "/internship/isp/professor/internshipManagement";
    }

    // 학생성적입력 페이지
    @RequestMapping("inputScorePage")
    public String inputScorePage(HttpSession session, Model model) {
        ProfessorDto professorDto = (ProfessorDto) session.getAttribute("profLoginInfo");
        if (professorDto == null) {
            return "redirect:/portal/profLoginPage?redirectUrl=/internship/isp/professor/inputScorePage";
        }

        List<Map<String, Object>> myRecruitList = ispProfessorService.getMyRecruitList(professorDto.getId());
        model.addAttribute("myRecruitList", myRecruitList);

        return "/internship/isp/professor/inputScorePage";
    }

    // /////////////////////////////// 프로세스 /////////////////////////////////
    
    // 학생 학점 입력
    @RequestMapping("inputGradeProcess")
    public String inputGradeProcess(@ModelAttribute IspProfessorStudentScoreDto ispProfessorStudentScoreDto){
        ispProfessorService.insertGrade(ispProfessorStudentScoreDto);
        return "redirect:/internship/isp/professor/inputScorePage";
    }


    

}
