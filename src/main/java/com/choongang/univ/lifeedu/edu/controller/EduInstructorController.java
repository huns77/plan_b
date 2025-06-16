package com.choongang.univ.lifeedu.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.service.LeEduInstructorServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("exRelation/lifeEduStudent/instructor")
public class EduInstructorController {

    @Autowired
    private LeEduInstructorServiceImpl leEduInstructorServiceImpl;

    @RequestMapping("myLecturePage")
    public String myLecturePage(
        HttpSession session,
        Model model
    ) {
        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            // 로그인 정보가 없을 경우 로그인 페이지로 리다이렉트
            return "redirect:/portal/exRelationLoginPage";
        }

        LeLecturerDto leLecturerDto = leEduInstructorServiceImpl.getLecturerByExRelationId(exRelationDto.getId());
        model.addAttribute("lecturerId", leLecturerDto.getId());
        return "lifeedu/edu/instructor/myLecturePage";
    }
}
