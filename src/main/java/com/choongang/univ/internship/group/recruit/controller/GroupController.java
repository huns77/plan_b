package com.choongang.univ.internship.group.recruit.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.recruit.service.GroupServiceImpl;



@RequestMapping("internship/group/recruit")
@Controller
public class GroupController {

    @Autowired
    private GroupServiceImpl groupService;

    //단체실습 모집글 페이지
    @RequestMapping("recruitArticlePage")
    public String createRecruitArticle(Model model) {
        List<Map<String,Object>> recruitArticleList = groupService.getRecruitArticleList();
        int totalArticleCount = recruitArticleList.size();
        model.addAttribute("recruitArticleList", recruitArticleList);
        model.addAttribute("totalArticleCount", totalArticleCount);
        return "internship/group/recruit/recruitArticlePage";
    }
    
    //모집글 작성 페이지
    @RequestMapping("writeRecruitArticlePage")
    public String writeRecruitArticlePage() {
        return "internship/group/recruit/writeRecruitArticlePage";
    }

    //모집글 열람 페이지
    @RequestMapping("readRecruitArticlePage")
    public String readRecruitArticlePage() {
        return "internship/group/recruit/readRecruitArticlePage";
    }

    

}
