package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("barrierfree/linku")
public class ArticleController {

    @RequestMapping("linkuMainBoard")
    public String linkuMainBoard() {
        return "barrierfree/linku/linkuMainBoard";
    }
}
