package com.choongang.univ.barrierfree.linku.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;

@RestController
@RequestMapping("/api/barrierFree")
public class RestArticleController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @PostMapping("/like")
    public String like(HttpSession session, @RequestParam("articleId") int articleId) {
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto) session.getAttribute("linkuStudentInfo");
        if (linkuStudentInfo == null) {
            return "not_logged_in";
        }
        boolean isLiked = linkuService.insertArticleLikeIfNotExists(linkuStudentInfo.getDsStudentId(), articleId);
        if (isLiked) {
            return "liked";
        } else {
            return "unliked";
        }
    }

    @GetMapping("/totalLikeCount")
    public String totalLikeCount(@RequestParam("articleId") int articleId) {
        int count = linkuService.getArticleLikeCount(articleId);
        return String.valueOf(count);
    }

    @GetMapping("/isLiked")
    public String isLiked(HttpSession session, @RequestParam("articleId") int articleId) {
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto) session.getAttribute("linkuStudentInfo");
        if (linkuStudentInfo == null) {
            return "false";
        }
        int likedCount = linkuService.getIsArticleLikedByStudent(linkuStudentInfo.getDsStudentId(), articleId);
        return likedCount > 0 ? "true" : "false";
    }
}
