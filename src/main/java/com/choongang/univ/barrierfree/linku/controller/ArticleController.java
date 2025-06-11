package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree/linku")
public class ArticleController {

    @RequestMapping("linkuMainBoardPage")
    public String linkuMainBoardPage() {
        return "barrierFree/linku/linkuMainBoardPage";
    }

    @RequestMapping("linkuFreeBoarPaged")
    public String linkuFreeBoardPage() {

        return "barrierFree/linku/linkuFreeBoardPage";
    }

    @RequestMapping("linkuInformationBoardPage")
    public String linkuInformationBoardPage() {

        return "barrierFree/linku/linkuInformationBoardPage";
    }
}
