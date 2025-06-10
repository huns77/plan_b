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

    @RequestMapping("boardPage")
    public String boardPage(
        @RequestParam("boardId") int boardId
    ) {

        return "residence/community/residenceCommunityBoardPage";

    }

    @RequestMapping("writeArticlePage")
    public String writeArticlePage(
        @RequestParam("boardId") int boardId
    ) {

        return "residence/community/residenceCommunityWriteArticlePage";

    }

    @RequestMapping("articlePage")
    public String articlePage(
        @RequestParam("boardId") int boardId, @RequestParam("articleId") int articleId
    ) {

        return "residence/community/residenceCommunityArticlePage";

    }

    @RequestMapping("userActivitiesPage")
    public String userActivitiesPage(
        @RequestParam("userId") int userId, @RequestParam("boardCategoryId") int boardCategoryId
    ) {

        return "residence/community/residenceCommunityUserActivitiesPage";

    }

    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    @RequestMapping("updateArticleProcess")
    public String updateArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("boardId") int boardId) {

        return "redirect:/residence/community/boardPage?boardId=" + boardId;

    }

}
