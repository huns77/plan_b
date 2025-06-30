package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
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

        return "barrierfree/linku/linkuRegistPage";
    }

    @RequestMapping("linkuRegistProcess")
    public String linkuRegistProcess(HttpSession session, @ModelAttribute LinkuStudentDto linkuStudentDto, 
        @RequestParam("dsStudentId") int dsStudentId, Model model) {
        
        // 1) 닉네임 중복 확인
        String existingNickname = linkuService.getNicknameByStudentId(linkuStudentDto.getDsStudentId());
        if (existingNickname != null && !existingNickname.isEmpty()) {
            // 중복 시 모달 트리거용 플래그 전달
            model.addAttribute("nicknameExists", true);
            model.addAttribute("dsStudentId", dsStudentId); 
            return "barrierfree/linku/linkuRegistPage"; // 다시 등록 페이지로
        }  
         
        // 2) 닉네임 저장
        linkuService.linkuRegist(linkuStudentDto);

        System.out.println("** 링쿠 : "+linkuStudentDto);

        // 3) 세션에 링크유 학생 정보 저장
        LinkuStudentDto linkuStudentInfo = linkuService.getByDsStudentId(dsStudentId);
        session.setAttribute("linkuStudentInfo", linkuStudentInfo);

        System.out.println("세션 linkuStudentInfo: " + linkuStudentInfo);

        return "redirect:/barrierFree/linku/linkuMainBoardPage"; // 등록 후 메인 페이지로 이동
    }
}
