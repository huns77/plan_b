package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCommentDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree/linku")
public class ArticleController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("linkuMainBoardPage")
    public String linkuMainBoardPage(Model model, 
    @RequestParam(value = "sort", required = false) String sort,
    @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        int pageSize = 10; // 한 페이지에 보여줄 일반 게시글 수
        int totalCount = linkuService.getTotalArticleCount();
        int totalPage = (int) Math.ceil((double) totalCount / pageSize);

        List<Map<String, Object>> dataList = linkuService.getArticleListByPaging(page, pageSize);

        // 페이징
        List<Map<String, Object>> dataListP = linkuService.getArticleListBySort(sort);

        // prepare popularList with student nickname
        List<LinkuArticleDto> top3Articles = linkuService.getTop3PopularArticlesByLikes();
        List<Map<String, Object>> popularList = new ArrayList<>();
        for (LinkuArticleDto article : top3Articles) {
            Map<String, Object> map = new HashMap<>();
            map.put("linkuArticleDto", article);

            LinkuStudentDto student = linkuService.getByDsStudentId(article.getLinkuStudentId());
            map.put("linkuStudentDto", student);

            int commentCount = linkuService.getLinkuCommentListByArticleId(article.getId()).size();
            int articleCount = linkuService.getArticleLikeCount(article.getId());

            map.put("commentCount", commentCount);
            map.put("articleCount", articleCount);   

            popularList.add(map);
        }

        model.addAttribute("dataList", dataList);
        model.addAttribute("dataListP", dataListP);
        model.addAttribute("popularList", popularList);

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);


        return "barrierFree/linku/linkuMainBoardPage";
    }

    @RequestMapping("linkuReadArticlePage")
    public String linkuReadArticlePage(HttpSession session, Model model, @RequestParam("id") int id) {
        
        Map<String, Object> articleData = linkuService.getArticle(id);
        //좋아요 수 가져오기
        int likeCount = linkuService.getArticleLikeCount(id);
        model.addAttribute("articleData", articleData);
        model.addAttribute("likeCount", likeCount);

        List<Map<String, Object>> linkuCommentList =  linkuService.getLinkuCommentListByArticleId(id);
        model.addAttribute("linkuCommentList", linkuCommentList);

        //이거는 지울것임. 세션 나오는지 확인하려고 만든것.
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto)session.getAttribute("linkuStudentInfo");

            System.out.println("세션: " + linkuStudentInfo);

        return "barrierFree/linku/linkuReadArticlePage";
    }

    @RequestMapping("linkuFreeBoarPage")
    public String linkuFreeBoardPage() {

        return "barrierFree/linku/linkuFreeBoardPage";
    }

    @RequestMapping("linkuInformationBoardPage")
    public String linkuInformationBoardPage() {

        return "barrierFree/linku/linkuInformationBoardPage";
    }

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("id") int id) {

        linkuService.deleteArticle(id);

        return "redirect:/barrierFree/linku/linkuMainBoardPage";
    }

    @RequestMapping("linkuUpdateArticlePage")
    public String linkuUpdateArticlePage(Model model, @RequestParam("id") int id) {

        Map<String, Object> articleData = linkuService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "barrierFree/linku/linkuUpdateArticlePage";
    }

    @RequestMapping("updateArticleProcess")
    public String updateArticleProcess(@ModelAttribute LinkuArticleDto params) {

        linkuService.updateArticle(params);

        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + params.getId();
    }

    @RequestMapping("linkuArticleLikeProcess")
    public String linkuArticleLikeProcess(
        @RequestParam("linkuStudentId") int linkuStudentId, 
        @RequestParam("articleId") int articleId) {

        // linkuService.getInsertArticleLike(linkuStudentId, articleId);

        boolean success = linkuService.insertArticleLikeIfNotExists(linkuStudentId, articleId);

        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
    }

    @RequestMapping("writeArticleComment")
    public String writeArticleComment(HttpSession session, 
    @ModelAttribute LinkuCommentDto params,  @RequestParam("articleId") int articleId) {

        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto)session.getAttribute("linkuStudentInfo");
        if(linkuStudentInfo == null) {

            System.out.println("세션: " + linkuStudentInfo);

            return "redirect:/barrierFree/linku/linkuMainBoardPage";
        }

        params.setLinkuStudentId(linkuStudentInfo.getId());
        params.setArticleId(articleId);
        linkuService.writeComment(params);
        
        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
    }

    @RequestMapping("deleteCommentProcess")
    public String deleteCommentProcess(
        @RequestParam("articleId") int articleId,
        @RequestParam("id") int id) {

        linkuService.deleteComment(id);

        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
    }

    

}
