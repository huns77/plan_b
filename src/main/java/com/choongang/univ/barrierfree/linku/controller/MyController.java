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

        // 작성글 수, 댓글 수, 찜한 글 수 가져오기
        if (linkuStudentInfo != null) {
            int studentId = linkuStudentInfo.getDsStudentId();
            int myArticleCount = linkuService.getMyArticleCount(studentId);
            int myCommentCount = linkuService.getMyCommentCount(studentId);
            int myFavoriteCount = linkuService.getMyFavoriteCount(studentId);

            model.addAttribute("myArticleCount", myArticleCount);
            model.addAttribute("myCommentCount", myCommentCount);
            model.addAttribute("myFavoriteCount", myFavoriteCount);
        }


        System.out.println("학생세션: " + studentDto);        
        System.out.println("링크유세션: " + linkuStudentInfo);
        // 로그인테이블에 링크유dto세션 넣으면 시작할것.
        

        return "barrierFree/linku/myPage";
    }

    @RequestMapping("myFavorites")
    public String myFavorites(
            HttpSession session,
            Model model,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
            @RequestParam(value = "sort", defaultValue = "recent") String sort 
    ) {
        // 세션에서 학생 정보 가져오기
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto) session.getAttribute("linkuStudentInfo");
        if (linkuStudentInfo == null) {
            StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
            if (studentDto != null) {
                linkuStudentInfo = linkuService.getByDsStudentId(studentDto.getId());
                session.setAttribute("linkuStudentInfo", linkuStudentInfo);
            }
        }
        int studentId = (linkuStudentInfo != null) ? linkuStudentInfo.getDsStudentId() : -1;
        int totalCount = 0;
        if (studentId != -1) {
            totalCount = linkuService.getTotalMyFavoritesCount(studentId);
        }
        int totalPage = (int) Math.ceil((double) totalCount / pageSize);
        List<Map<String, Object>> dataList = linkuService.getMyFavoritesArticles(session, page, pageSize, sort);
        model.addAttribute("dataList", dataList);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("sort", sort);
        System.out.println("dataList: " + dataList);
        return "barrierFree/linku/myFavorites";
    }

    @RequestMapping("myArticles")
    public String myArticles(HttpSession session, Model model,
        @RequestParam(value = "page", defaultValue = "1") int page,
        @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
        @RequestParam(value = "sort", defaultValue = "recent") String sort) {
        // 로그인한 학생 정보
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        int studentId = studentDto.getId();

        // 전체 카운트 및 총 페이지 계산
        int totalCount = linkuService.getTotalMyArticlesCount(studentId);
        int totalPage = (int) Math.ceil((double) totalCount / pageSize);

        // 페이징된 본인 글 목록
        List<Map<String, Object>> myArticleList = linkuService.getMyArticlesByPaging(studentId, page, pageSize, sort);

        model.addAttribute("dataList", myArticleList);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("sort", sort);
        return "barrierFree/linku/myArticles";
    }

    @RequestMapping("myPictures")
    public String myPictures() {

        return "barrierFree/linku/myPictures";
    }

}




