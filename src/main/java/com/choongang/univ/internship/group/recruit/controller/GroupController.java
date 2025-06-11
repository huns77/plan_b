package com.choongang.univ.internship.group.recruit.controller;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.HtmlUtils;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.recruit.service.GroupServiceImpl;

import jakarta.servlet.http.HttpSession;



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

    // 모집글 등록중...
    @RequestMapping("writeRecruitArticleProcess")
    public String writeRecruitArticleProcess(HttpSession session, @ModelAttribute GroupDto params) {
        //UserDto sessionUserDto = (UserDto)session.getAttribute("sessionUserInfo");
        //params.setUserId(sessionUserDto.getId());
        groupService.writeRecruitArticle(params);
        
        return "redirect:/internship/group/recruit/recruitArticlePage";
    }

    //모집글 열람 페이지
    @RequestMapping("readRecruitArticlePage")
    public String readRecruitArticlePage(Model model,@RequestParam("id") int id) {

        Map<String,Object> recruitArticleData = groupService.getRecruitArticle(id);
        
        GroupDto groupDto = (GroupDto)recruitArticleData.get("groupDto");
        String content = groupDto.getContent();
        content = HtmlUtils.htmlEscape(content);
        content = content.replaceAll("\n", "<br>");
        groupDto.setContent(content);

        model.addAttribute("recruitArticleData", recruitArticleData);
        return "internship/group/recruit/readRecruitArticlePage";
    }

    //모집글 삭제하자

    @RequestMapping("deleteRecruitArticleProcess")
    public String deleteRecruitArticleProcess(@RequestParam("id") int id) {
        groupService.deleteRecruitArticle(id);
        
        return "redirect:/internship/group/recruit/recruitArticlePage";
    }

    @RequestMapping("updateRecruitArticlePage")
    public String updateRecruitArticlePage(Model model, @RequestParam("id") int id) {
        
        Map<String,Object> groupData = groupService.getRecruitArticle(id);
        model.addAttribute("groupData", groupData);
        return "internship/group/recruit/recruitArticlePage";
    }

    @RequestMapping("updateRecruitArticleProcess")
    public String updateArticleProcess(@ModelAttribute GroupDto params) {
        groupService.updateRecruitArticle(params);
        return "redirect:/internship/group/recruit/readRecruitArticlePage?id=";
    }

    

}
