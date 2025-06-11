package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierFree/linku")
public class ArticleController {

    @RequestMapping("linkuMainBoard")
    public String linkuMainBoard() {
        return "barrierFree/linku/linkuMainBoard";
    }

    @RequestMapping("linkuFreeBoard")
    public String linkuFreeBoard() {

        return "barrierFree/linku/linkuFreeBoard";
    }

    @RequestMapping("linkuInformationBoard")
    public String linkuInformationBoard() {

        return "barrierFree/linku/linkuInformationBoard";
    }
}
