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
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto)session.getAttribute("linkuStudentInfo");

        if (studentDto != null) {
            model.addAttribute("studentDto", studentDto);
            // 세션에 없으면 DB에서 찾아서 새로 넣어주기
            if (linkuStudentInfo == null) {
                linkuStudentInfo = linkuService.getByDsStudentId(studentDto.getId());
                session.setAttribute("linkuStudentInfo", linkuStudentInfo);
                model.addAttribute("linkuStudentInfo", linkuStudentInfo);
            }
        }


        // ✅ 무조건 model에 넣어야 Thymeleaf에서 사용 가능!
        model.addAttribute("linkuStudentInfo", linkuStudentInfo);

        System.out.println("학생세션: " + studentDto);        
        System.out.println("링크유세션: " + linkuStudentInfo);
        // 로그인테이블에 링크유dto세션 넣으면 시작할것.
        

        return "barrierFree/linku/myPage";
    }

    @RequestMapping("myFavorites")
public String myFavorites(HttpSession session, Model model) {
    List<Map<String, Object>> dataList = linkuService.getMyFavoritesArticles(session);
    model.addAttribute("dataList", dataList);
    System.out.println("dataList: " + dataList);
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




