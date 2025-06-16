package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree/linku")
public class MyController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("myPage")
    public String myPage(HttpSession session, Model model) {
        // 학생정보Dto세션
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        // 로그인테이블에 링크유dto세션 넣으면 시작할것.
        // LinkuStudentDto linkuStudentInfo = (LinkuStudentDto)session.getAttribute("linkuStudentInfo");

        if (studentDto != null) {
            model.addAttribute("studentDto", studentDto);
        }
        System.out.println("세션: " + studentDto);        

        // 로그인테이블에 링크유dto세션 넣으면 시작할것.
        // model.addAttribute("linkuStudentInfo", linkuStudentInfo);

        return "barrierFree/linku/myPage";
    }

    @RequestMapping("myFavorites")
    public String myFavorites(HttpSession session, Model model) {

        // 세션에서 로그인한 학생 정보 꺼내기
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto) session.getAttribute("linkuStudentInfo");
        if (linkuStudentInfo == null) {
            return "redirect:/barrierFree/linku/linkuMainBoardPage";
        }

        int studentId = linkuStudentInfo.getId();
        List<Map<String, Object>> dataList = linkuService.getLikedArticlesByStudentId(studentId);

        model.addAttribute("dataList", dataList);

        return "barrierFree/linku/myFavorites";
    }

    @RequestMapping("myArticles")
public String myArticles(HttpSession session, Model model, @RequestParam(value = "sort", required = false) String sort) {
    // 로그인한 학생 정보
    StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
    int studentId = studentDto.getId();

    // 본인이 쓴 글만 가져오기 (LinkuService에 메서드 새로 만들기!)
    List<Map<String, Object>> myArticleList = linkuService.getArticleListByStudentId(studentId, sort);

    model.addAttribute("dataList", myArticleList);

    return "barrierFree/linku/myArticles";
}

    @RequestMapping("myPictures")
    public String myPictures() {

        return "barrierFree/linku/myPictures";
    }

}




