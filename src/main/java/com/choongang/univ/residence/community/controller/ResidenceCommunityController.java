package com.choongang.univ.residence.community.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("residence/community")
public class ResidenceCommunityController {

    @RequestMapping("mainPage")
    public String mainPage() {

        return "residence/community/residenceCommunityMainPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 메인 페이지 

    // html 뷰

    //

    @RequestMapping("registerUserPage")
    public String registerUserPage() {

        return "residence/community/residenceCommunityRegisterUserPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 회원 등록 전용 페이지 (모달 페이지로 수정될 수 있음)

    // html 뷰

    //

    @RequestMapping("boardPage")
    public String boardPage(
        @RequestParam("boardId") int boardId
    ) {

        return "residence/community/residenceCommunityBoardPage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 게시판으로 보여지는 페이지 

    // boardId 에 따라 보여지는 게시판 카테고리가 다름

    // html 뷰

    //

    @RequestMapping("writeArticlePage")
    public String writeArticlePage(
        @RequestParam("boardId") int boardId
    ) {

        return "residence/community/residenceCommunityWriteArticlePage";

    }

    // [ explanations ]

    // 기숙사 커뮤니티 게시판에 따른 글 쓰기 페이지

    // boardId 에 따라 보여지는 글 작성 게시판 카테고리가 다름

    // html 뷰

    //

    @RequestMapping("articlePage")
    public String articlePage(
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId
    ) {

        return "residence/community/residenceCommunityArticlePage";

    }

    // [ explanations ]

    // 게시글 읽기 페이지

    // boardId 와 articleId 에 따라 보여지는 게시글이 다름

    // html 뷰

    //

    @RequestMapping("userActivitiesPage")
    public String userActivitiesPage(
        @RequestParam("userId") int userId, @RequestParam("boardCategoryId") int boardCategoryId
    ) {

        return "residence/community/residenceCommunityUserActivitiesPage";

    }

    // [ explanations ]

    // userId 와 boardCategoryId 에 따라 보여지는 유저의 정보 및 항목들이 다름

    // html 뷰

    //

    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 쓰기 위한 과정

    // 글을 쓴 후, 해당 boardId 게시판으로 리다이렉트

    @RequestMapping("updateArticleProcess")
    public String updateArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 수정하기 위한 과정

    // 글을 수정한 후, 해당 boardId 게시판으로 리다이렉트

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    // [ explanations ]

    // 글을 삭제하기 위한 과정

    // 글을 삭제한 후, 해당 boardId 게시판으로 리다이렉트



    @RequestMapping("userRegisteredTest")
    public String userRegisteredTest() {

        return "residence/community/userRegisteredTest";

    }

}
