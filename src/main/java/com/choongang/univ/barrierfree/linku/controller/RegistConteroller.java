package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree/linku/")
public class RegistConteroller {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("linkuRegistPage")
    public String linkuRegistPage(HttpSession session, Model model) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        
        System.out.println("session loginId: " + session.getAttribute("studentLoginInfo"));
        
        if (studentDto == null) {
            return "redirect:/barrierFree";
        }
        int findStdId = studentDto.getId();
        
        //장애학생 번호 가져오기
        session.setAttribute("findStdId", findStdId);
        int dsStudentId = linkuService.getDisabledStudentId(findStdId);

        model.addAttribute("dsStudentId", dsStudentId);
        return "barrierFree/linku/linkuRegistPage";
    }

    @RequestMapping("linkuRegistProcess")
    public String linkuRegistProcess(@ModelAttribute LinkuStudentDto linkuStudentDto) {

        linkuService.linkuRegist(linkuStudentDto);
        System.out.println("** 링쿠 : "+linkuStudentDto);
        return "redirect:/barrierFree/linku/linkuMainBoardPage"; // 등록 후 메인 페이지로 이동
    }

}
