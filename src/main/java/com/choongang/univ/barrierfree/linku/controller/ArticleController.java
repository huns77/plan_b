package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;

@Controller
@RequestMapping("barrierFree/linku")
public class ArticleController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("linkuMainBoardPage")
    public String linkuMainBoardPage(Model model) {

        List<Map<String, Object>> dataList = linkuService.getArticleList();

        model.addAttribute("dataList", dataList);

        return "barrierFree/linku/linkuMainBoardPage";
    }

    @RequestMapping("linkuReadArticlePage")
    public String linkuReadArticlePage(Model model, @RequestParam("id") int id) {
        
        Map<String, Object> articleData = linkuService.getArticle(id);
        model.addAttribute("articleData", articleData);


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

}
